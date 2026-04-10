package com.bookmyflight.controller;

import com.bookmyflight.model.City;
import com.bookmyflight.model.Deal;
import com.bookmyflight.repository.CityRepository;
import com.bookmyflight.service.DealService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class HomeController {

    private final DealService dealService;
    private final CityRepository cityRepository;

    public HomeController(DealService dealService, CityRepository cityRepository) {
        this.dealService = dealService;
        this.cityRepository = cityRepository;
    }

    // Home page - shows all active deals + city dropdown data
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("deals", dealService.getActiveDeals());
        addCityData(model);
        return "index";
    }

    // Search deals by source and destination filtered by trip type
    @GetMapping("/search")
    public String search(@RequestParam String from,
                         @RequestParam String to,
                         @RequestParam(defaultValue = "oneway") String trip,
                         @RequestParam(required = false, defaultValue = "") String date,
                         Model model) {

        String tripTypeLabel = "round".equals(trip) ? "Round Trip" : "One Way";
        List<Deal> results = new ArrayList<>(dealService.searchDealsByType(from, to, tripTypeLabel));

        // For round trip, also include return-direction deals
        if ("round".equals(trip)) {
            results.addAll(dealService.searchDealsByType(to, from, tripTypeLabel));
        }

        // Check if deals exist for this route ignoring trip type (for helpful message)
        boolean routeExistsOtherType = results.isEmpty() && !dealService.searchDeals(from, to).isEmpty();

        // If no direct deals found, use DFS to find connecting routes via intermediate cities
        List<List<Deal>> connectingRoutes = new ArrayList<>();
        if (results.isEmpty()) {
            connectingRoutes = dealService.findConnectingRoutes(from, to);
        }

        model.addAttribute("deals", results);
        model.addAttribute("connectingRoutes", connectingRoutes);
        addCityData(model);
        model.addAttribute("selectedFrom", from);
        model.addAttribute("selectedTo", to);
        model.addAttribute("selectedTrip", trip);
        model.addAttribute("searched", true);
        model.addAttribute("tripTypeLabel", tripTypeLabel);
        model.addAttribute("routeExistsOtherType", routeExistsOtherType);
        model.addAttribute("selectedDate", date);
        return "index";
    }

    // Helper to pass city list and image map to the view
    private void addCityData(Model model) {
        List<City> cities = cityRepository.findAll();
        model.addAttribute("cities", cities);

        // Build a map of cityName -> imageUrl for deal card images
        Map<String, String> cityImages = new HashMap<>();
        for (City city : cities) {
            cityImages.put(city.getCityName(), city.getImageUrl());
        }
        model.addAttribute("cityImages", cityImages);
    }
}
