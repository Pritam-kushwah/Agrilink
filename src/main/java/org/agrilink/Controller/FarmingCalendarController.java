package org.agrilink.Controller;

import java.util.List;

import org.agrilink.Entity.CropSchedule;
import org.agrilink.Service.FarmingCalendarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/calendar")
public class FarmingCalendarController {

    @Autowired
    private FarmingCalendarService calendarService;

    @PostMapping("/add")
    public ResponseEntity<CropSchedule> addSchedule(@RequestBody CropSchedule schedule) {
        return ResponseEntity.ok(calendarService.addSchedule(schedule));
    }

    @GetMapping("/farmer/{farmerId}")
    public ResponseEntity<List<CropSchedule>> getSchedules(@PathVariable Long farmerId) {
        return ResponseEntity.ok(calendarService.getFarmerSchedules(farmerId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSchedule(@PathVariable Long id) {
        calendarService.deleteSchedule(id);
        return ResponseEntity.ok("Schedule deleted successfully");
    }
}
