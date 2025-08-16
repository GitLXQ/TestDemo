package com.example.strategy;

import com.example.annotation.SupportUserType;
import com.example.enums.UserType;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@SupportUserType(UserType.SUPER)
public class SuperCustomerService implements CustomerService {

    @Override
    public String findCustomer() {
        System.out.println("超级玩家客服");
        return "超级玩家客服";
    }
}
