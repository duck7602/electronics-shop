package com.shop.electronicshop.entity;

public enum DeletedStatus {
    NOT_DELETED(0, "Chưa xóa"),
    DELETED(1, "Đã xóa");

    private final int code;
    private final String label;

    DeletedStatus(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public int getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    // Optional: Lấy enum từ code
    public static DeletedStatus fromCode(int code) {
        for (DeletedStatus status : DeletedStatus.values()) {
            if (status.getCode() == code) return status;
        }
        throw new IllegalArgumentException("Invalid code: " + code);
    }
}
