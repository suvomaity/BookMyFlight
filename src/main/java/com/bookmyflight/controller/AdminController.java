package com.bookmyflight.controller;

import com.bookmyflight.model.Deal;
import com.bookmyflight.service.DealService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

// Admin CRUD controller for managing special deals
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final DealService dealService;

    public AdminController(DealService dealService) {
        this.dealService = dealService;
    }

    // List all deals (including expired)
    @GetMapping("/deals")
    public String listDeals(Model model) {
        model.addAttribute("deals", dealService.getAllDeals());
        return "admin-deals";
    }

    // Show form to create a new deal
    @GetMapping("/deals/new")
    public String newDealForm(Model model) {
        model.addAttribute("deal", new Deal());
        model.addAttribute("action", "Create");
        return "admin-deal-form";
    }

    // Show form to edit an existing deal
    @GetMapping("/deals/edit/{id}")
    public String editDealForm(@PathVariable Long id, Model model) {
        Deal deal = dealService.getDealById(id).orElse(null);
        if (deal == null) {
            return "redirect:/admin/deals";
        }
        model.addAttribute("deal", deal);
        model.addAttribute("action", "Update");
        return "admin-deal-form";
    }

    // Save new or updated deal
    @PostMapping("/deals/save")
    public String saveDeal(@RequestParam(required = false) Long id,
                           @RequestParam String fromCity,
                           @RequestParam String toCity,
                           @RequestParam double cost,
                           @RequestParam String expiryTime,
                           @RequestParam(defaultValue = "One Way") String tripType) {

        Deal deal = new Deal();
        if (id != null) {
            deal = dealService.getDealById(id).orElse(new Deal());
        }

        deal.setFromCity(fromCity);
        deal.setToCity(toCity);
        deal.setCost(cost);
        deal.setExpiryTime(LocalDateTime.parse(expiryTime));
        deal.setTripType(tripType);

        dealService.saveDeal(deal);
        return "redirect:/admin/deals";
    }

    // Delete a deal
    @GetMapping("/deals/delete/{id}")
    public String deleteDeal(@PathVariable Long id) {
        dealService.deleteDeal(id);
        return "redirect:/admin/deals";
    }
}
