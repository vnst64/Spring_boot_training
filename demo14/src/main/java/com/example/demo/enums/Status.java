package com.example.demo.enums;

public enum Status {
    New(0),
    Wait(1),
    Approved(2),
    Reject(3),
    Wait_delete(4),
    Delete(5);

    public final int value;

    private Status(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
