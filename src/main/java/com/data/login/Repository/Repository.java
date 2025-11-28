package com.data.login.Repository;

import com.data.login.Model.Customer;

import java.util.List;

public interface Repository {
    List<Customer> findAll();
}
