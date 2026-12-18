package com.example.bankmanagementsystem.Conrtoller;

import com.example.bankmanagementsystem.Api.ApiResponse;
import com.example.bankmanagementsystem.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    ArrayList <Customer> customers = new ArrayList<>();
    int nextId = 1;

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customer customer){
        customer.setId(nextId++);
        customers.add(customer);
        return new ApiResponse("Customer added successfully.");
    }

    @GetMapping("/get")
    public ArrayList <Customer> getCustomers(){
        return customers;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateCustomer(@PathVariable int index,@RequestBody Customer customer){
        customer.setId(customers.get(index).getId());
        customers.set(index,customer);
        return new ApiResponse("Customer updated successfully");
    }

    @DeleteMapping ("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index){
        customers.remove(index);
        return new ApiResponse("Customer deleted successfully");
    }

    @PostMapping("/deposit/{index}")
    public ApiResponse depositMoney(@PathVariable int index, @RequestBody double balance) {
        if (balance > 0) {
            customers.get(index).setBalance(balance + (customers.get(index).getBalance()));
            return new ApiResponse("Deposit added successfully.");
        }
        return new ApiResponse("Invalid deposit amount.");
    }

    @PutMapping("/withdraw/{index}")
    public ApiResponse withdrawMoney(@PathVariable int index, @RequestBody double balance) {
        if (balance > 0 && balance<customers.get(index).getBalance() ) {
            customers.get(index).setBalance( (customers.get(index).getBalance()) -balance);
            return new ApiResponse("Withdraw successful.");
        }
        return new ApiResponse("Invalid amount or insufficient balance.");
    }


}
