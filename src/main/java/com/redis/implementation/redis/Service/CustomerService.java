package com.redis.implementation.redis.Service;

import com.redis.implementation.redis.Entity.Customer;
import com.redis.implementation.redis.Repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public Customer addCustomer(Customer customer){
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomer(){

        List<Customer> allCustomer = new ArrayList<>();
        customerRepo.findAll().forEach(allCustomer::add);
        return allCustomer;
    }

    public Customer getCustomerById(String id){
        return customerRepo.findById(id).get();
    }

    public Customer updateCustomerById(Customer customer){
        return customerRepo.save(customer);
    }

    public void deleteCustomerById(String id){
        customerRepo.deleteById(id);
    }

    
}
