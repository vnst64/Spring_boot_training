package com.example.demo.Enum;

public enum Status {
    New (0),
    Wait (1),
    Approved (2),
    Reject (3),
    Wait_delete(4),
    Delete(5);

    public final int value;

    Status(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }


}
