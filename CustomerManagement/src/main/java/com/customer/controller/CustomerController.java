
package com.customer.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.customer.dao.CustomerDAO;
import com.customer.model.Customer;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerDAO customerDAO;

    public CustomerController(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }

    // HOME / REGISTRATION PAGE
    @GetMapping({"", "/register"})
    public String showRegistrationForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "register";
    }

    // CREATE
    @PostMapping("/save")
    public String saveCustomer(
            @ModelAttribute("customer") Customer customer,
            Model model) {

        int id = customerDAO.saveCustomer(customer);
        customer.setId(id);

        model.addAttribute("customer", customer);
        return "result";
    }

    // READ ALL
    @GetMapping("/list")
    public String listCustomers(Model model) {

        List<Customer> customers = customerDAO.getAllCustomers();

        model.addAttribute("customers", customers);
        return "customer-list";
    }

    // READ ONE / OPEN EDIT FORM
    @GetMapping("/edit/{id}")
    public String editCustomer(
            @PathVariable("id") int id,
            Model model) {

        Customer customer = customerDAO.getCustomerById(id);

        if (customer == null) {
            return "redirect:/customers/list";
        }

        model.addAttribute("customer", customer);
        return "edit-customer";
    }

    // UPDATE
    @PostMapping("/update")
    public String updateCustomer(
            @ModelAttribute("customer") Customer customer) {

        customerDAO.updateCustomer(customer);

        return "redirect:/customers/list";
    }

    // DELETE
    @PostMapping("/delete/{id}")
    public String deleteCustomer(
            @PathVariable("id") int id) {

        customerDAO.deleteCustomer(id);

        return "redirect:/customers/list";
    }
}
