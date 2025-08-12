package org.agrilink.Service;

import org.agrilink.DTO.ProduceDTO;
import org.agrilink.Entity.Produce;
import org.agrilink.Entity.Farmer;
import org.agrilink.Repositories.ProduceRepository;
import org.agrilink.Repositories.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProduceService {

    @Autowired
    private ProduceRepository produceRepository;

    @Autowired
    private FarmerRepository farmerRepository;

    public List<ProduceDTO> getAllProduce() {
        return produceRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<ProduceDTO> getProduceById(Long id) {
        return produceRepository.findById(id)
                .map(this::convertToDTO);
    }

    public ProduceDTO addProduce(ProduceDTO produceDTO) {
        Optional<Farmer> farmer = farmerRepository.findById(produceDTO.getFarmerId());
        if (farmer.isPresent()) {
            Produce produce = new Produce();
            produce.setFarmer(farmer.get());
            produce.setCropType(produceDTO.getCropType());
            produce.setQuantity(produceDTO.getQuantity());
            produce.setUnit(produceDTO.getUnit());
            produce.setHarvestDate(produceDTO.getHarvestDate());
            produce.setPricePerUnit(produceDTO.getPricePerUnit());
            produce.setDescription(produceDTO.getDescription());
            produce.setQualityGrade(produceDTO.getQualityGrade());
            produce.setStatus(Produce.ProduceStatus.AVAILABLE);
            produce.setFarmerName(farmer.get().getName());
            produce.setFarmerLocation(farmer.get().getLocation());
            
            Produce savedProduce = produceRepository.save(produce);
            return convertToDTO(savedProduce);
        }
        throw new RuntimeException("Farmer not found with id: " + produceDTO.getFarmerId());
    }

    public List<ProduceDTO> getProduceByFarmer(Long farmerId) {
        return produceRepository.findByFarmerId(farmerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ProduceDTO> getAvailableProduce() {
        return produceRepository.findByStatus(Produce.ProduceStatus.AVAILABLE).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ProduceDTO> getProduceByCropType(String cropType) {
        return produceRepository.findByCropType(cropType).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ProduceDTO updateProduceStatus(Long id, Produce.ProduceStatus status) {
        Optional<Produce> produce = produceRepository.findById(id);
        if (produce.isPresent()) {
            Produce p = produce.get();
            p.setStatus(status);
            return convertToDTO(produceRepository.save(p));
        }
        throw new RuntimeException("Produce not found with id: " + id);
    }

    private ProduceDTO convertToDTO(Produce produce) {
        ProduceDTO dto = new ProduceDTO();
        dto.setId(produce.getId());
        dto.setFarmerId(produce.getFarmer().getId());
        dto.setFarmerName(produce.getFarmerName());
        dto.setFarmerLocation(produce.getFarmerLocation());
        dto.setCropType(produce.getCropType());
        dto.setQuantity(produce.getQuantity());
        dto.setUnit(produce.getUnit());
        dto.setQualityGrade(produce.getQualityGrade());
        dto.setHarvestDate(produce.getHarvestDate());
        dto.setPricePerUnit(produce.getPricePerUnit());
        dto.setStatus(produce.getStatus());
        dto.setDescription(produce.getDescription());
        return dto;
    }
}
