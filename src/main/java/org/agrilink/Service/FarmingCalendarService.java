package org.agrilink.Service;

import java.util.List;

import org.agrilink.Entity.CropSchedule;
import org.agrilink.Repositories.CropScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FarmingCalendarService {

    @Autowired
    private CropScheduleRepository cropScheduleRepo;

    public CropSchedule addSchedule(CropSchedule schedule)
    {
        return cropScheduleRepo.save(schedule);
    }

    public List<CropSchedule> getFarmerSchedules(Long farmerId)
    {
        return cropScheduleRepo.findByFarmerId(farmerId);
    }

    public void deleteSchedule(Long scheduleId)
    {
        cropScheduleRepo.deleteById(scheduleId);
    }
}