package com.example.demo.Enum;

public enum Status {
    New (0),
    Wait (1),
    Approved (2),
    Rejected (3),
    Wait_delete (4),
    Delete (5);

    public final int value;

    // Constructor của enum
    // luôn là private và chỉ đc gọi nội bộ trong enum
    Status(int value) {
        this.value = value;
    }

    // trong enum không nhất thiết chỉ co getter, nó có nhiều method khác
    // phương thức getter -> lấy giá trị
    public int getValue() {
        return value;
    }

    // static method để chuyển từ db -> enum (Integer -> Status)
    public static Status fromValue(int value) {
        for (Status s : Status.values()) {
            if (s.value == value) {
                return s;
            }
        }
        throw new IllegalArgumentException("Unknown Status value: " + value);
    }
}
