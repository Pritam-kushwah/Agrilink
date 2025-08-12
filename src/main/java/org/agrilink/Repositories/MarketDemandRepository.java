package org.agrilink.Repositories;

import org.agrilink.Entity.MarketDemand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MarketDemandRepository extends JpaRepository<MarketDemand, Long> {
    List<MarketDemand> findByBuyerId(Long buyerId);
    List<MarketDemand> findByCropType(String cropType);
    List<MarketDemand> findByStatus(MarketDemand.DemandStatus status);
    List<MarketDemand> findByStatusOrderByCreatedAtDesc(MarketDemand.DemandStatus status);
}