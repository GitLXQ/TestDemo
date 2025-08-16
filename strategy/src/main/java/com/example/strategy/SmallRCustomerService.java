package com.example.strategy;

import com.example.annotation.SupportUserType;
import com.example.enums.UserType;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@SupportUserType(UserType.SMALL)
public class SmallRCustomerService implements CustomerService{

    @Override
    public String findCustomer() {
        System.out.println("小R玩家客服");
        return "小R玩家客服";
    }
}
