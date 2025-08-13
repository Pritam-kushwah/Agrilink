package org.agrilink.Service;

import org.agrilink.DTO.FarmerDTO;
import org.agrilink.Entity.Farmer;
import org.agrilink.Repositories.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FarmerService {

    @Autowired
    private FarmerRepository farmerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Farmer> getAllFarmers() {
        return farmerRepository.findAll();
    }

    public Optional<Farmer> getFarmerById(Long id) {
        return farmerRepository.findById(id);
    }

    public Farmer registerFarmer(FarmerDTO farmerDTO) {
        Farmer farmer = new Farmer();
        farmer.setName(farmerDTO.getName());
        farmer.setPhone(farmerDTO.getPhone());
        farmer.setLocation(farmerDTO.getLocation());
        farmer.setEmail(farmerDTO.getEmail());
        //farmer.setPassword(passwordEncoder.encode(farmerDTO.getPassword()));
        farmer.setCropType(farmerDTO.getCropType());
        farmer.setExperience(farmerDTO.getExperience());
        farmer.setFarmSize(farmerDTO.getFarmSize());
        farmer.setStatus(Farmer.FarmerStatus.ACTIVE);
        
        return farmerRepository.save(farmer);
    }

    public Farmer updateFarmer(Long id, FarmerDTO farmerDTO) {
        Optional<Farmer> existingFarmer = farmerRepository.findById(id);
        if (existingFarmer.isPresent()) {
            Farmer farmer = existingFarmer.get();
            farmer.setName(farmerDTO.getName());
            farmer.setPhone(farmerDTO.getPhone());
            farmer.setLocation(farmerDTO.getLocation());
            farmer.setEmail(farmerDTO.getEmail());
            farmer.setFarmSize(farmerDTO.getFarmSize());    
            farmer.setExperience(farmerDTO.getExperience());
            farmer.setCropType(farmerDTO.getCropType());
            return farmerRepository.save(farmer);
        }
        throw new RuntimeException("Farmer not found with id: " + id);
    }

    public void deleteFarmer(Long id) {
        farmerRepository.deleteById(id);
    }

    public Optional<Farmer> findByEmail(String email) {
        return farmerRepository.findByEmail(email);
    }

    public List<Farmer> getFarmersByLocation(String location) {
        return farmerRepository.findByLocation(location);
    }
}

