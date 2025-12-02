package com.example.reservation.service;

import com.example.reservation.entity.Customer;
import com.example.reservation.repository.CustomerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerMapper customerMapper;

    public List<Customer> getAllCustomers() {
        return customerMapper.selectList(null);
    }

    public Customer getCustomerByName(String custName) {
        return customerMapper.selectById(custName);
    }

    public List<Customer> searchCustomersByName(String nameKeyword) {
        return customerMapper.selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Customer>()
            .like("custName", nameKeyword));
    }

    public Customer saveCustomer(Customer customer) {
        if (customerMapper.selectById(customer.getCustName()) != null) {
            customerMapper.updateById(customer);
        } else {
            customerMapper.insert(customer);
        }
        return customer;
    }

    public void deleteCustomer(String custName) {
        customerMapper.deleteById(custName);
    }
}
