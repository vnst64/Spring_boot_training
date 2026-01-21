package com.example.demo.dto;


import com.example.demo.Enum.Status;

public class ParaMSDto {
    private String msgStandard;

    private Integer webView;

    private Status paraStatus;

    private Integer activeStatus;

    private String jsonData;

    public ParaMSDto(long l, String s, Integer integer) {
    }


    public String getMsgStandard() {
        return msgStandard;
    }

    public void setMsgStandard(String msgStandard) {
        this.msgStandard = msgStandard;
    }

    public Integer getWebView() {
        return webView;
    }

    public void setWebView(Integer webView) {
        this.webView = webView;
    }

    public Status getParaStatus() {
        return paraStatus;
    }

    public void setParaStatus(Status paraStatus) {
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
