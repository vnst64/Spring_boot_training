package org.example.demo9.dto;

public class ParaMSDto {
    private String msgStandard;
    private Integer webData;
    private Integer paraStatus;
    private Integer activeStatus;
    private String jsonData;

    public String getMsgStandard() {
        return msgStandard;
    }

    public void setMsgStandard(String msgStandard) {
        this.msgStandard = msgStandard;
    }

    public Integer getWebData() {
        return webData;
    }

    public void setWebData(Integer webData) {
        this.webData = webData;
    }

    public Integer getParaStatus() {
        return paraStatus;
    }

    public void setParaStatus(Integer paraStatus) {
        this.paraStatus = paraStatus;
    }

    public Integer getActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(Integer activeStatus) {
        this.activeStatus = activeStatus;
    }

    public String getJsonData() {
        return jsonData;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }
}
