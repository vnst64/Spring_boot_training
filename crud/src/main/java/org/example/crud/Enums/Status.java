package org.example.crud.Enums;

public enum Status {
    New (0),
    Wait (1),
    Approved (2),
    Reject (3),
    Wait_delete(4),
    delete (5);

    private int value;

    Status(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

}
