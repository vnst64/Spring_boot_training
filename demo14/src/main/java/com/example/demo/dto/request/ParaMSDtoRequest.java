package com.example.demo.dto.request;

import com.example.demo.enums.Status;

public class ParaMSDtoRequest {
    private int page = 0;
    private int size = 10;
//    private Long id;
    private String msgStandard;
    private Integer webView;
    private Integer paraStatus;
    private Integer activeStatus;
    private String jsonData;


//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }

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

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
