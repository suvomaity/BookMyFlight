package com.bookmyflight.repository;

import com.bookmyflight.model.Deal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

// Repository Pattern - handles all DB operations for Deal
// Spring Data JPA generates the implementation automatically
public interface DealRepository extends JpaRepository<Deal, Long> {

    // Only fetch deals that haven't expired yet
    @Query("SELECT d FROM Deal d WHERE d.expiryTime > :now")
    List<Deal> findActiveDeals(LocalDateTime now);

    // Search deals by from and to city
    @Query("SELECT d FROM Deal d WHERE d.fromCity = :from AND d.toCity = :to AND d.expiryTime > :now")
    List<Deal> searchDeals(String from, String to, LocalDateTime now);

    // Search deals filtered by trip type
    @Query("SELECT d FROM Deal d WHERE d.fromCity = :from AND d.toCity = :to AND d.tripType = :tripType AND d.expiryTime > :now")
    List<Deal> searchDealsByType(String from, String to, String tripType, LocalDateTime now);

    // Note: findActiveDeals() is reused by DFS in DealService for connecting route search.
    // DFS loads all active deals once and traverses them as a graph (cities = nodes, deals = edges).
}
