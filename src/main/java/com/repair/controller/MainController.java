package com.repair.controller;
import com.repair.entity.*;
import com.repair.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
public class MainController {
    @Autowired private UserService userService;
    @Autowired private AdminService adminService;
    @Autowired private RepairmanService repairmanService;
    @Autowired private RepairOrderService repairOrderService;
    @Autowired private BuildingService buildingService;
    @Autowired private FaultTypeService faultTypeService;

    // 首页-登录页
    @GetMapping("/")
    public String toLogin() { return "login"; }

    // 注册页面+注册接口
    @GetMapping("/register")
    public String toRegister() { return "register"; }
    @PostMapping("/register")
    public String register(User user, Model model) {
        User existUser = userService.login(user.getSno());
        if (existUser != null) {
            model.addAttribute("msg", "账号已存在！");
            return "register";
        }
        int res = userService.register(user);
        if(res>0){
            model.addAttribute("msg", "注册成功，请登录！");
            return "login";
        }else{
            model.addAttribute("msg", "注册失败！");
            return "register";
        }
    }

    // 统一登录接口-适配所有角色
    @PostMapping("/login")
    public String login(@RequestParam String account,
                        @RequestParam String password,
                        @RequestParam String role,
                        Model model) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        HttpSession session = request.getSession();

        if ("student".equals(role) || "teacher".equals(role)) {
            User user = userService.login(account);
            if (user != null && password.equals(user.getPassword()) && user.getStatus() == 1) {
                session.setAttribute("role", role);
                session.setAttribute("account", account);
                return "redirect:/user/index";
            }
        } else if ("admin".equals(role)) {
            Admin admin = adminService.login(account);
            if (admin != null && password.equals(admin.getPassword()) && admin.getStatus() == 1) {
                session.setAttribute("role", "admin");
                session.setAttribute("account", account);
                return "redirect:/admin/index";
            }
        } else if ("repairman".equals(role)) {
            Repairman repairman = repairmanService.login(account);
            if (repairman != null && password.equals(repairman.getPassword()) && repairman.getStatus() == 1) {
                session.setAttribute("role", "repairman");
                session.setAttribute("account", account);
                return "redirect:/repairman/index";
            }
        }
        model.addAttribute("msg", "账号/密码错误或账号禁用！");
        return "login";
    }

    // 修改密码
    @GetMapping("/changePwd")
    public String toChangePwd() { return "change_pwd"; }
    @PostMapping("/changePwd")
    public String changePwd(@RequestParam String oldPwd,
                            @RequestParam String newPwd,
                            @RequestParam String rePwd,
                            Model model,HttpSession session) {
        String role = (String) session.getAttribute("role");
        String account = (String) session.getAttribute("account");
        if(!newPwd.equals(rePwd)){
            model.addAttribute("msg", "两次密码不一致！");
            return "change_pwd";
        }
        if("student".equals(role)||"teacher".equals(role)){
            User user = userService.login(account);
            if(!oldPwd.equals(user.getPassword())){
                model.addAttribute("msg", "原密码错误！");
                return "change_pwd";
            }
            user.setPassword(newPwd);
            userService.updatePwd(user);
        } else if("repairman".equals(role)){
            Repairman rm = repairmanService.login(account);
            if(!oldPwd.equals(rm.getPassword())){
                model.addAttribute("msg", "原密码错误！");
                return "change_pwd";
            }
            rm.setPassword(newPwd);
            repairmanService.resetPwd(rm);
        }
        model.addAttribute("msg", "密码修改成功，请重新登录！");
        return "login";
    }

    // 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "login";
    }

    // ========== 学生/教职工功能 ==========
    @GetMapping("/user/index")
    public String userIndex(Model model,HttpSession session) {
        String role = (String) session.getAttribute("role");
        String account = (String) session.getAttribute("account");
        if(role==null||!("student".equals(role)||"teacher".equals(role))){
            return "no_auth";
        }
        List<RepairOrder> list = repairOrderService.getMyOrder(account);
        model.addAttribute("orderList", list);
        return "user_index";
    }

    @GetMapping("/user/addOrder")
    public String toAddOrder(Model model) {
        List<Building> bList = buildingService.getAllBuilding();
        List<FaultType> ftList = faultTypeService.getAllFaultType();
        model.addAttribute("buildingList", bList);
        model.addAttribute("faultTypeList", ftList);
        return "user_add_order";
    }
    @PostMapping("/user/addOrder")
    public String addOrder(RepairOrder order,HttpSession session,Model model) {
        String account = (String) session.getAttribute("account");
        order.setSno(account);
        repairOrderService.addOrder(order);
        model.addAttribute("msg", "报修单提交成功！");
        return "success";
    }

    // ========== 维修人员功能 ==========
    @GetMapping("/repairman/index")
    public String repairmanIndex(Model model,HttpSession session) {
        String role = (String) session.getAttribute("role");
        if(role==null||!"repairman".equals(role)){
            return "no_auth";
        }
        List<RepairOrder> list = repairOrderService.getWaitHandle();
        model.addAttribute("orderList", list);
        return "repairman_index";
    }

    @GetMapping("/repairman/toUpdate")
    public String toUpdate(@RequestParam Integer id,Model model) {
        RepairOrder order = repairOrderService.getOrderById(id);
        model.addAttribute("order", order);
        return "repairman_update";
    }
    @PostMapping("/repairman/updateOrder")
    public String updateOrder(RepairOrder order,Model model) {
        repairOrderService.updateOrder(order);
        model.addAttribute("msg", "维修完成，提交成功！");
        return "success";
    }

    // ========== 管理员功能 ==========
    @GetMapping("/admin/index")
    public String adminIndex(Model model,HttpSession session) {
        String role = (String) session.getAttribute("role");
        if(role==null||!"admin".equals(role)){
            return "no_auth";
        }
        List<RepairOrder> list = repairOrderService.getAllOrder();
        model.addAttribute("orderList", list);
        return "admin_index";
    }

    @GetMapping("/admin/finishOrder")
    public String finishOrder(@RequestParam Integer id,Model model) {
        repairOrderService.finishOrder(id);
        model.addAttribute("msg", "报修流程已完成！");
        return "success";
    }

    // 用户管理
    @GetMapping("/admin/userList")
    public String userList(Model model) {
        List<User> list = userService.getAllUser();
        model.addAttribute("userList", list);
        return "admin_user_list";
    }
    @PostMapping("/admin/addUser")
    public String addUser(User user) {
        userService.addUser(user);
        return "redirect:/admin/userList";
    }
    @GetMapping("/admin/deleteUser")
    public String deleteUser(@RequestParam Integer id) {
        userService.deleteUser(id);
        return "redirect:/admin/userList";
    }
    @PostMapping("/admin/resetPwd")
    public String resetPwd(@RequestParam Integer id) {
        User user = new User();
        user.setId(id);
        user.setPassword("123456");
        userService.resetPwd(user);
        return "redirect:/admin/userList";
    }

    // 维修人员管理
    @GetMapping("/admin/repairmanList")
    public String repairmanList(Model model) {
        List<Repairman> list = repairmanService.getAllRepairman();
        model.addAttribute("rmList", list);
        return "admin_repairman_list";
    }
    @PostMapping("/admin/addRepairman")
    public String addRepairman(Repairman repairman) {
        repairmanService.addRepairman(repairman);
        return "redirect:/admin/repairmanList";
    }
    @GetMapping("/admin/deleteRepairman")
    public String deleteRepairman(@RequestParam Integer id) {
        repairmanService.deleteRepairman(id);
        return "redirect:/admin/repairmanList";
    }

    // 楼宇管理
    @GetMapping("/admin/buildingList")
    public String buildingList(Model model) {
        List<Building> list = buildingService.getAllBuilding();
        model.addAttribute("buildingList", list);
        return "admin_building_list";
    }
    @PostMapping("/admin/addBuilding")
    public String addBuilding(Building building) {
        buildingService.addBuilding(building);
        return "redirect:/admin/buildingList";
    }
    @GetMapping("/admin/deleteBuilding")
    public String deleteBuilding(@RequestParam Integer id) {
        buildingService.deleteBuilding(id);
        return "redirect:/admin/buildingList";
    }

    // 故障类型管理
    @GetMapping("/admin/faultTypeList")
    public String faultTypeList(Model model) {
        List<FaultType> list = faultTypeService.getAllFaultType();
        model.addAttribute("faultTypeList", list);
        return "admin_fault_type_list";
    }
    @PostMapping("/admin/addFaultType")
    public String addFaultType(FaultType faultType) {
        faultTypeService.addFaultType(faultType);
        return "redirect:/admin/faultTypeList";
    }
    @GetMapping("/admin/deleteFaultType")
    public String deleteFaultType(@RequestParam Integer id) {
        faultTypeService.deleteFaultType(id);
        return "redirect:/admin/faultTypeList";
    }
}