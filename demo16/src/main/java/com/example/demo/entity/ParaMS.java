package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PARA_MESSAGE_STANDARD")
public class ParaMS {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "paraMSSeq")
    @SequenceGenerator(name = "paraMSSeq",sequenceName = "PARA_MESSAGE_STANDARD_SEQ",allocationSize=1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "MSG_STANDARD",unique = true)
    private String msgStandard;
    @Column(name = "WEB_VIEW")
    private Integer webView;
    @Column(name = "PARA_STATUS")
    private Integer paraStatus;
    @Column(name = "ACTIVE_STATUS")
    private Integer activeStatus;
    @Column(name = "JSON_DATA")
    private String jsonData;
    @Transient
    private long total; // du lieu tam thoi, khong duoc luu vao db nhung van ton tai khi chay ctrinh

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
