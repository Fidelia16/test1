package com.data.login.Repository.RepositoryImp;

import com.data.login.Model.Customer;
import com.data.login.Repository.Repository;
import com.data.login.util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
@org.springframework.stereotype.Repository
public class RepositoryImp implements Repository {
    @Override
    public List<Customer> findAll() {
            List<Customer> customers = null;
            Connection conn = null;
            CallableStatement callSt= null;
            try {
                conn= ConnectionDB.openConnection();
                callSt= conn.prepareCall("{call find_all()}");
                customers= new ArrayList<Customer>();
                ResultSet rs = callSt.executeQuery();
                while (rs.next()){
                    Customer customer= new Customer();
                    customer.setId(rs.getLong("id"));
                    customer.setName(rs.getString("user_name"));
                    customer.setPhone(rs.getString("phone"));
                    customer.setAddress(rs.getString("address"));
                    customer.setGender(rs.getString("gender"));
                    customer.setEmail(rs.getString("email"));
                    customers.add(customer);
                }
            }catch (Exception e){
                e.printStackTrace();
            }finally {
                ConnectionDB.closeConnection(conn,callSt);
            }
            return customers;
        }
    }

