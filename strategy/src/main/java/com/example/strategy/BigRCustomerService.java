package com.example.strategy;

import com.example.annotation.SupportUserType;
import com.example.enums.UserType;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@SupportUserType(UserType.BIG)
public class BigRCustomerService implements CustomerService{

    @Override
    public String findCustomer() {
        System.out.println("大R玩家客服");
        return "大R玩家客服";
    }
}
