package com.example.controller;

import com.example.annotation.SupportUserType;
import com.example.enums.UserType;
import com.example.strategy.DefaultCustomService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.example.strategy.CustomerService;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
public class CustomerController {

    private Map<UserType, CustomerService> customerServiceMap;

    @Autowired
    private DefaultCustomService defaultCustomService;

    @GetMapping("customer/{recharge}")
    public String recharge(@PathVariable(value = "recharge") double recharge) {
        UserType usertype = UserType.typeof(recharge);
//        for (CustomerService customerService : customerServices) {
//            if (customerService.support().equals(type)) {
//                return customerService.findCustomer();
//            }
////            if(customerService.support(recharge)){
////                return customerService.findCustomer();
////            }
//        }
        CustomerService customerService = customerServiceMap.getOrDefault(usertype, defaultCustomService);
        return customerService.findCustomer();
    }

    @Autowired
    // 注入一个map集合
    public void setCustomerServiceMap(List<CustomerService> customerServices){
//        // 给map集合复制 第一种方式
//        for (CustomerService customerService : customerServices) {
//            if(customerService.support()!= null ) {
//                customerServiceMap.put(customerService.support(), customerService);
//            }
//        }
//        // 给map集合赋值 第二种方式
//        this.customerServiceMap = customerServices.stream()
//                .filter(customerService -> customerService.support() != null)
//                .collect(Collectors.toMap(CustomerService::support, customerService -> customerService));
        // 给map集合赋值 第三种方式
        this.customerServiceMap = customerServices.stream()
                .filter(customerService -> customerService.getClass().isAnnotationPresent(SupportUserType.class))
                .collect(Collectors.toMap(this::findUserTypeByCustomerService, Function.identity()));
        if(customerServiceMap.size() != UserType.values().length){
            throw new IllegalArgumentException("有用户没有对应的客服实现");
        }
    }

    private UserType findUserTypeByCustomerService(CustomerService customerService){
        return customerService.getClass().getAnnotation(SupportUserType.class).value();
    }


}
