package com.data.login.Controller;

import com.data.login.Model.Customer;
import com.data.login.Service.CustomerSerive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/customerController")
public class CustomerController {
    @Autowired
    private CustomerSerive customerSerive;
    @GetMapping("/findAll")
    public String findAllCustomers(Model model) {
        List<Customer> customerList= customerSerive.customers();
        model.addAttribute("customerList",customerList);
        return "customerList";
    }
}
