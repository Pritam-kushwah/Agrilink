package org.agrilink.Repositories;

import org.agrilink.Entity.Produce;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProduceRepository extends JpaRepository<Produce, Long> {
    List<Produce> findByFarmerId(Long farmerId);
    List<Produce> findByCropType(String cropType);
    List<Produce> findByStatus(Produce.ProduceStatus status);
    List<Produce> findByQualityGrade(Produce.QualityGrade grade);
    
    @Query("SELECT p FROM Produce p WHERE p.harvestDate BETWEEN :startDate AND :endDate")
    List<Produce> findByHarvestDateBetween(@Param("startDate") LocalDate startDate, 
                                          @Param("endDate") LocalDate endDate);
    
    @Query("SELECT p FROM Produce p JOIN p.farmer f WHERE f.location = :location")
    List<Produce> findByFarmerLocation(@Param("location") String location);
}
