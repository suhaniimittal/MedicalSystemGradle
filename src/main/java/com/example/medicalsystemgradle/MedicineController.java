package com.example.medicalsystemgradle;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicines")
public class MedicineController {

    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService){
        this.medicineService = medicineService;
    }

    @PostMapping
    public Medicine addMed(@RequestBody Medicine medicine){
        return medicineService.addMed(medicine);
    }

    @GetMapping
    public List<Medicine> getAllMeds(){
        return medicineService.getAllMeds();
    }

    @GetMapping("{id}")
    public Medicine getMedById(@PathVariable Integer id){
        return medicineService.getMedbyId(id);
    }

    @PutMapping("{id}")
    public Medicine updateMed(@PathVariable Integer id, @RequestBody Medicine medicine){
        return medicineService.updateMed(id,medicine);
    }

    @DeleteMapping("{id}")
    public String deleteMed(@PathVariable Integer id){
        medicineService.deleteMed(id);
        return "Medicine deleted successfully";
    }

}
