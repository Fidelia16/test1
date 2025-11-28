package com.data.login.Service.ServiceImp;
//

import com.data.login.Model.Customer;
import com.data.login.Repository.Repository;
import com.data.login.Service.CustomerSerive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImp implements CustomerSerive {
    @Autowired
    private Repository repository;
    @Override
    public List<Customer> customers() {
        return repository.findAll();
    }
}
