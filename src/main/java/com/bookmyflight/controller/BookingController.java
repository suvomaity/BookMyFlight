package com.bookmyflight.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bookmyflight.model.Booking;
import com.bookmyflight.service.BookingService;
import com.bookmyflight.service.DealService;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final DealService dealService;

    public BookingController(BookingService bookingService, DealService dealService) {
        this.bookingService = bookingService;
        this.dealService = dealService;
    }

    // Show booking form for a selected deal
    @GetMapping("/book/{dealId}")
    public String showBookingForm(@PathVariable Long dealId, Model model) {
        var deal = dealService.getDealById(dealId).orElse(null);

        if (deal == null || !deal.isActive()) {
            model.addAttribute("error", "Sorry, this deal has expired.");
            return "error";
        }

        model.addAttribute("deal", deal);
        return "book";
    }

    // Show direct booking form (no deal needed)
    @GetMapping("/book/direct")
    public String showDirectBookingForm(@RequestParam String from,
                                        @RequestParam String to,
                                        @RequestParam(defaultValue = "One Way") String trip,
                                        @RequestParam(required = false, defaultValue = "") String date,
                                        Model model) {
        double cost = "Round Trip".equals(trip) ? 6999 : 3999;
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        model.addAttribute("trip", trip);
        model.addAttribute("date", date);
        model.addAttribute("cost", cost);
        return "book-direct";
    }

    // Handle direct booking submission
    @PostMapping("/book/direct")
    public String processDirectBooking(@RequestParam String from,
                                       @RequestParam String to,
                                       @RequestParam String trip,
                                       @RequestParam String date,
                                       @RequestParam double cost,
                                       @RequestParam String customerName,
                                       @RequestParam String phoneNumber,
                                       Model model) {
        if (phoneNumber == null || phoneNumber.trim().length() < 7) {
            model.addAttribute("error", "Please enter a valid phone number.");
            model.addAttribute("from", from);
            model.addAttribute("to", to);
            model.addAttribute("trip", trip);
            model.addAttribute("date", date);
            model.addAttribute("cost", cost);
            return "book-direct";
        }

        Booking booking = bookingService.createDirectBooking(from, to, trip, cost, date, customerName, phoneNumber);
        model.addAttribute("booking", booking);
        return "confirmation";
    }

    // Handle booking form submission
    @PostMapping("/book/{dealId}")
    public String processBooking(@PathVariable Long dealId,
                                  @RequestParam String customerName,
                                  @RequestParam String phoneNumber,
                                  @RequestParam String travelDate,
                                  Model model) {

        // Simple phone validation
        if (phoneNumber == null || phoneNumber.trim().length() < 7) {
            model.addAttribute("error", "Please enter a valid phone number.");
            model.addAttribute("deal", dealService.getDealById(dealId).orElse(null));
            return "book";
        }

        Booking booking = bookingService.createBooking(dealId, customerName, phoneNumber, travelDate);

        if (booking == null) {
            model.addAttribute("error", "Sorry, this deal has just expired. Please go back and choose another deal.");
            return "error";
        }

        model.addAttribute("booking", booking);
        return "confirmation";
    }
}
