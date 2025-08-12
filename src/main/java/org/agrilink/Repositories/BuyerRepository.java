package org.agrilink.Repositories;

import org.agrilink.Entity.Buyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface BuyerRepository extends JpaRepository<Buyer, Long> {
    Optional<Buyer> findByEmail(String email);
    List<Buyer> findByBuyerType(Buyer.BuyerType buyerType);
    List<Buyer> findByLocation(String location);
}