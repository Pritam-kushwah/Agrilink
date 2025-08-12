package org.agrilink.Repositories;

import org.agrilink.Entity.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {
    Optional<Farmer> findByEmail(String email);
    Optional<Farmer> findByPhone(String phone);
    List<Farmer> findByLocation(String location);
    List<Farmer> findByStatus(Farmer.FarmerStatus status);
}
