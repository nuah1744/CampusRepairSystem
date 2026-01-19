package com.repair.entity;
public class RepairOrder {
    private Integer id;
    private String sno;
    private String buildingName;
    private String faultType;
    private String faultDesc;
    private String faultPosition;
    private String repairResult;
    private String repairContent;
    private String createTime;
    private String updateTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getSno() { return sno; }
    public void setSno(String sno) { this.sno = sno; }
    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
    public String getFaultType() { return faultType; }
    public void setFaultType(String faultType) { this.faultType = faultType; }
    public String getFaultDesc() { return faultDesc; }
    public void setFaultDesc(String faultDesc) { this.faultDesc = faultDesc; }
    public String getFaultPosition() { return faultPosition; }
    public void setFaultPosition(String faultPosition) { this.faultPosition = faultPosition; }
    public String getRepairResult() { return repairResult; }
    public void setRepairResult(String repairResult) { this.repairResult = repairResult; }
    public String getRepairContent() { return repairContent; }
    public void setRepairContent(String repairContent) { this.repairContent = repairContent; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }
    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }
}