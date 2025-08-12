package org.agrilink.Controller;

import org.agrilink.DTO.ProduceDTO;
import org.agrilink.Service.ProduceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/market")
@CrossOrigin(origins = "*")
public class MarketController {

    @Autowired
    private ProduceService produceService;

    @GetMapping("/marketplace")
    public ResponseEntity<List<ProduceDTO>> getMarketplace() {
        List<ProduceDTO> availableProduce = produceService.getAvailableProduce();
        return ResponseEntity.ok(availableProduce);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getMarketStats() {
        List<ProduceDTO> allProduce = produceService.getAllProduce();
        
        Map<String, Long> cropTypeStats = allProduce.stream()
            .collect(Collectors.groupingBy(ProduceDTO::getCropType, Collectors.counting()));
        
        long totalFarmers = allProduce.stream()
            .mapToLong(ProduceDTO::getFarmerId)
            .distinct()
            .count();
            
        long availableItems = produceService.getAvailableProduce().size();
        
        Map<String, Object> stats = Map.of(
            "totalProduce", allProduce.size(),
            "availableItems", availableItems,
            "totalFarmers", totalFarmers,
            "cropTypeDistribution", cropTypeStats
        );
        
        return ResponseEntity.ok(stats);
    }
}
