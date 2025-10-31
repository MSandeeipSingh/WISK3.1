package com.ecom.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecom.dtos.UserDTO;
import com.ecom.service.BrandService;
import com.ecom.service.InventoryRecordService;
import com.ecom.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final BrandService brandService;
    private final InventoryRecordService inventoryService;
    
  //dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalBrands", brandService.count());
        model.addAttribute("totalUsers", userService.count());
        model.addAttribute("todayRecords", inventoryService.countTodayRecords());
        model.addAttribute("pendingRecords", inventoryService.countPendingRecords());
        return "dashboard";
    }


    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "user-list";
    }

    @GetMapping("/form")
    public String showUserForm(@RequestParam(required = false) Long id, Model model) {
        UserDTO user = (id != null) ? userService.getUserById(id) : new UserDTO();
        model.addAttribute("user", user);
        return "user-form";
    }


    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") UserDTO dto) {
        if (dto.getId() == null) {
            userService.saveUser(dto);
        } else {
            userService.updateUser(dto.getId(), dto);
        }
        return "redirect:/users";
    }

    @PutMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        userService.updateStatus(id, status);
        return "redirect:/users"; // or wherever you want to redirect
    }

    
    
}
