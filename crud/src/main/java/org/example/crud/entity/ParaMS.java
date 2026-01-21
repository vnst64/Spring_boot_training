package org.example.crud.entity;

import jakarta.persistence.*;
import org.example.crud.Enums.Status;

@Entity
@Table(name = "PARA_MESSAGE_STANDARD")
public class ParaMS {
    @Id

    // kết hợp 2 annotation để sinh ra khóa chính, g.trị generator phải khớp với name ở dưới
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_para_payment_channel")
    @SequenceGenerator(name = "seq_para_payment_channel", sequenceName = "PARA_PAYMENT_CHANEL_V2_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "MSG_STANDARD",unique = true)
    private String msgStandard;

    @Column(name = "WEB_VIEW")
    private Integer webView;

    @Column(name = "PARA_STATUS")
    private Status paraStatus;

    @Column(name = "ACTIVE_STATUS")
    private Integer activeStatus;

    @Column(name = "JSON_DATA")
    private String jsonData;

    public ParaMS() {}

    public ParaMS(Long id, String msgStandard, Integer webView, Status paraStatus, Integer activeStatus, String jsonData) {
        this.id = id;
        this.msgStandard = msgStandard;
        this.webView = webView;
        this.paraStatus = paraStatus;
        this.activeStatus = activeStatus;
        this.jsonData = jsonData;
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
