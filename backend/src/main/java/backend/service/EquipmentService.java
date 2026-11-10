package backend.service;

import backend.entity.Equipment;
import backend.repository.EquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    public EquipmentService(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    // Get all equipment
    public List<Equipment> getAllEquipment() {
        return equipmentRepository.findAll();
    }

    // Get equipment by ID
    public Equipment getEquipmentById(Long id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found"));
    }

    // Add new equipment
    public Equipment addEquipment(Equipment equipment) {
        return equipmentRepository.save(equipment);
    }

    // Update equipment
    public Equipment updateEquipment(Long id, Equipment updatedEquipment) {
        Equipment existingEquipment = getEquipmentById(id);

        existingEquipment.setName(updatedEquipment.getName());
        existingEquipment.setDescription(updatedEquipment.getDescription());
        existingEquipment.setPricePerDay(updatedEquipment.getPricePerDay());
        existingEquipment.setCategory(updatedEquipment.getCategory());
        existingEquipment.setImageUrl(updatedEquipment.getImageUrl());
        existingEquipment.setAvailable(updatedEquipment.isAvailable());

        return equipmentRepository.save(existingEquipment);
    }

    // Delete equipment
    public void deleteEquipment(Long id) {
        Equipment equipment = getEquipmentById(id);
        equipmentRepository.delete(equipment);
    }
}