package com.example.strategy;

import com.example.annotation.SupportUserType;
import com.example.enums.UserType;
import org.springframework.stereotype.Component;

@Component
@SupportUserType(UserType.PERSONAL)
public class PersonalCustomerService implements CustomerService{

    @Override
    public String findCustomer() {
        return "专属客服";
    }
}
