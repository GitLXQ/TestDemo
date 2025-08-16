package com.example.strategy;

import com.example.enums.UserType;
import org.springframework.stereotype.Component;

@Component
public class DefaultCustomService implements CustomerService{

    @Override
    public String findCustomer() {
        return "找不到客服";
    }
}
