package org.agrilink.Repositories;

import java.util.List;

import org.agrilink.Entity.CropSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CropScheduleRepository extends JpaRepository<CropSchedule, Long>{

	List<CropSchedule> findByFarmerId(Long farmerId);

}
