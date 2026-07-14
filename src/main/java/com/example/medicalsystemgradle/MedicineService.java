package com.example.medicalsystemgradle;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository){
        this.medicineRepository = medicineRepository;
    }

    public Medicine addMed(Medicine med){
        return medicineRepository.save(med);
    }

    public List<Medicine> getAllMeds(){
        return medicineRepository.findAll();
    }

    public Medicine getMedbyId(Integer id){
        return medicineRepository.findById(id).orElseThrow(() -> new RuntimeException("Med not found"));
    }

    public Medicine updateMed(Integer id,Medicine medicine){

        Medicine existingMed = getMedbyId(id);

        existingMed.setName(medicine.getName());
        existingMed.setPrice(medicine.getPrice());
        existingMed.setQuantity(medicine.getQuantity());

        return medicineRepository.save(existingMed);
    }

    public void deleteMed(Integer id){
        Medicine med = getMedbyId(id);
        medicineRepository.delete(med);
    }


}
