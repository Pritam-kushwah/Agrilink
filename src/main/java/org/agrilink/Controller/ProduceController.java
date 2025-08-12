package org.agrilink.Controller;

import org.agrilink.DTO.ProduceDTO;
import org.agrilink.Entity.Produce;
import org.agrilink.Service.ProduceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produce")
@CrossOrigin(origins = "*")
public class ProduceController {

    @Autowired
    private ProduceService produceService;

    @GetMapping
    public ResponseEntity<List<ProduceDTO>> getAllProduce() {
        List<ProduceDTO> produces = produceService.getAllProduce();
        return ResponseEntity.ok(produces);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProduceDTO> getProduceById(@PathVariable Long id) {
        Optional<ProduceDTO> produce = produceService.getProduceById(id);
        return produce.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProduceDTO> addProduce(@Valid @RequestBody ProduceDTO produceDTO) {
        try {
            ProduceDTO produce = produceService.addProduce(produceDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(produce);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/farmer/{farmerId}")
    public ResponseEntity<List<ProduceDTO>> getProduceByFarmer(@PathVariable Long farmerId) {
        List<ProduceDTO> produces = produceService.getProduceByFarmer(farmerId);
        return ResponseEntity.ok(produces);
    }

    @GetMapping("/available")
    public ResponseEntity<List<ProduceDTO>> getAvailableProduce() {
        List<ProduceDTO> produces = produceService.getAvailableProduce();
        return ResponseEntity.ok(produces);
    }

    @GetMapping("/crop/{cropType}")
    public ResponseEntity<List<ProduceDTO>> getProduceByCropType(@PathVariable String cropType) {
        List<ProduceDTO> produces = produceService.getProduceByCropType(cropType);
        return ResponseEntity.ok(produces);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ProduceDTO> updateProduceStatus(@PathVariable Long id, 
                                                         @RequestParam Produce.ProduceStatus status) {
        try {
            ProduceDTO produce = produceService.updateProduceStatus(id, status);
            return ResponseEntity.ok(produce);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
