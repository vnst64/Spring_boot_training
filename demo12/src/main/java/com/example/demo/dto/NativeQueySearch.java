package com.example.demo.dto;

import com.example.demo.Enum.Status;

public class NativeQueySearch {
    private int pageNo;

    private int pageSize;


    private String msgStandard;

    private Integer webView;

    private Status paraStatus;

    private Integer activeStatus;

    private String jsonData;

    public NativeQueySearch(String msgStandard, Integer webView, Status paraStatus, Integer activeStatus, String jsonData) {
        this.msgStandard = msgStandard;
        this.webView = webView;
        this.paraStatus = paraStatus;
        this.activeStatus = activeStatus;
        this.jsonData = jsonData;
    }

    public NativeQueySearch() {

    }

    public int getPageNo() {
        return pageNo;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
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
