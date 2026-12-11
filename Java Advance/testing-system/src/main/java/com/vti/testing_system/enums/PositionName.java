package com.vti.testing_system.enums;

public enum PositionName {
    DEV("D"), TEST("T"), SCRUM_MASTER("SM"), PM("P");

    private String value;

     PositionName(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    // tìm enum theo giá trị ở sql
    public static PositionName toEnum(String sqlValue) {
        for (PositionName name :PositionName.values()) {
            if (name.getValue().equals(sqlValue)) {
                return name;
            }
        }
        return null;
    }
}
