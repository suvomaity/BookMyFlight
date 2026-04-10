package com.bookmyflight.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.bookmyflight.model.Deal;
import com.bookmyflight.repository.DealRepository;

/*
 * Service Layer Pattern (Facade) - business logic sits here, not in the controller.
 * Controllers just call these methods, keeping things clean and separated.
 *
 * Also uses Singleton Pattern - Spring creates only one instance of this service
 * (default bean scope is singleton).
 */
@Service
public class DealService {

    private final DealRepository dealRepository;

    // Constructor injection (better practice than @Autowired on field)
    public DealService(DealRepository dealRepository) {
        this.dealRepository = dealRepository;
    }

    // Get only active (non-expired) deals for the home page
    public List<Deal> getActiveDeals() {
        return dealRepository.findActiveDeals(LocalDateTime.now());
    }

    // Get all deals including expired ones (for admin view)
    public List<Deal> getAllDeals() {
        return dealRepository.findAll();
    }

    public Optional<Deal> getDealById(Long id) {
        return dealRepository.findById(id);
    }

    public void saveDeal(Deal deal) {
        dealRepository.save(deal);
    }

    public void deleteDeal(Long id) {
        dealRepository.deleteById(id);
    }

    // Search deals between two cities
    public List<Deal> searchDeals(String from, String to) {
        return dealRepository.searchDeals(from, to, LocalDateTime.now());
    }

    // Search deals between two cities filtered by trip type
    public List<Deal> searchDealsByType(String from, String to, String tripType) {
        return dealRepository.searchDealsByType(from, to, tripType, LocalDateTime.now());
    }

    /*
     * Find connecting routes between two cities using DFS (Depth-First Search).
     *
     * Treats active deals as edges in a directed graph where cities are nodes.
     * DFS explores each path from the source city, going deeper before backtracking.
     * A "visited" set prevents cycles (e.g., Delhi→Mumbai→Delhi→Mumbai... infinite loop).
     * Max depth is limited to 3 stops to keep results practical.
     *
     * Example: Kolkata → Goa (no direct deal)
     *   DFS starts at Kolkata
     *     → finds Kolkata→Mumbai deal, goes deeper from Mumbai
     *       → finds Mumbai→Goa deal, Goa == destination, PATH FOUND!
     *       → backtracks
     *     → finds Kolkata→Chennai deal, goes deeper from Chennai
     *       → no deal from Chennai to Goa, dead end, backtracks
     *
     * Returns: list of routes, where each route is a List<Deal> (the sequence of flights)
     */
    public List<List<Deal>> findConnectingRoutes(String from, String to) {
        List<Deal> allActiveDeals = dealRepository.findActiveDeals(LocalDateTime.now());
        List<List<Deal>> allRoutes = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        List<Deal> currentPath = new ArrayList<>();

        visited.add(from);  // mark source city as visited so we don't loop back to it
        dfs(from, to, allActiveDeals, visited, currentPath, allRoutes, 3);

        return allRoutes;
    }

    /*
     * DFS recursive helper.
     */
    private void dfs(String currentCity, String destination, List<Deal> allDeals,
                     Set<String> visited, List<Deal> currentPath,
                     List<List<Deal>> allRoutes, int maxStops) {

        // Base case: too deep, stop exploring
        if (currentPath.size() >= maxStops) {
            return;
        }

        // Try every deal that departs from the current city
        for (Deal deal : allDeals) {
            if (!deal.getFromCity().equals(currentCity)) {
                continue;  // this deal doesn't depart from where we are
            }

            String nextCity = deal.getToCity();

            // If next city is the destination — we found a complete route!
            if (nextCity.equals(destination)) {
                currentPath.add(deal);
                allRoutes.add(new ArrayList<>(currentPath));  // save a copy of this route
                currentPath.remove(currentPath.size() - 1);   // backtrack
                continue;
            }

            // If we haven't visited this city yet, go deeper (DFS)
            if (!visited.contains(nextCity)) {
                visited.add(nextCity);          // mark as visited
                currentPath.add(deal);          // add this flight to path
                dfs(nextCity, destination, allDeals, visited, currentPath, allRoutes, maxStops);
                currentPath.remove(currentPath.size() - 1);  // backtrack: remove flight
                visited.remove(nextCity);       // backtrack: unmark city
            }
        }
    }
}
