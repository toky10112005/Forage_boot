package com.example.Forage.controller;

import com.example.Forage.service.EmployeeService;
import com.example.Forage.model.EmployeeModel;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

     private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/login")
    public String loginProcess(@RequestParam("username") String username, Model model, HttpSession session) {
        EmployeeModel employee = employeeService.findByUsername(username);
        if (employee != null) {
            session.setAttribute("employeeId", employee.getId());
            return "redirect:/choix";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "index";
        }
    }

    // @PostMapping("/login-admin")
    // public String loginAdminProcess(@RequestParam("email") String email, @RequestParam("password") String password, Model model, HttpSession session) {
    //     EmployeeModel employee = employeeService.getEmployeeByEmail(email);
    //     if (employee != null && employee.getPassword().equals(password) && "admin".equals(employee.getRole())) {
    //         session.setAttribute("employeeId", employee.getId());
    //         return "redirect:/liste_demande";
    //     } else {
    //         model.addAttribute("error", "Invalid credentials");
    //         return "login";
    //     }
    // }

}
