package com.example.Task1.Services;

import com.example.Task1.Models.Customer;
import com.example.Task1.Reposatory.CustomerReposatory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServices {

    @Autowired
    CustomerReposatory customerReposatory;

    public List<Customer> getALlCustomers() {
        return customerReposatory.getAllCustomers();
    }

    public Customer addNewCustomer(Customer customer) {
        return customerReposatory.addNewCustomer(customer);
    }

    public Customer getCustomerById(int id) {
        return customerReposatory.getCustomerById(id);
    }

    public Customer updateCustomer(Customer customer) {
        return customerReposatory.updateCustomer(customer);
    }

    public void deleteCustomer(int id) {
        customerReposatory.deleteCustomer(id);
    }

    public List<Customer> getCustomersByName(String name) {
        return customerReposatory.getCustomersByName(name);
    }
}
