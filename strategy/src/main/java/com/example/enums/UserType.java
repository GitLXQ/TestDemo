package com.example.enums;

import java.util.function.IntPredicate;

public enum UserType {
    NORMAL(recharge -> recharge >= 0 && recharge < 100),
    SMALL(recharge -> recharge >= 100 && recharge < 1000),
    BIG(recharge -> recharge >= 1000 && recharge < 10000),
    SUPER(recharge -> recharge >= 10000 && recharge < 100000),
    PERSONAL(recharge -> recharge >= 100000);

    private IntPredicate support;

    UserType(IntPredicate support) {
        this.support = support;
    }

    public static UserType typeof(double recharge) {
        for (UserType value : values()) {
            if (value.support.test((int) recharge)) {
                return value;
            }
        }
        return null;
    }
}