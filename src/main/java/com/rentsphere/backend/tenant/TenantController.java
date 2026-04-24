package com.rentsphere.backend.tenant;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tenant")
@CrossOrigin("*")
public class TenantController {

    private final TenantRepository repo;

    public TenantController(TenantRepository repo){
        this.repo = repo;
    }

    // ✅ ADD TENANT (with default status)
    @PostMapping("/add")
    public Tenant add(@RequestBody Tenant t){
        if(t.getStatus() == null){
            t.setStatus("UNPAID");
        }
        return repo.save(t);
    }

    // ✅ GET ALL TENANTS
    @GetMapping("/all")
    public List<Tenant> all(){
        return repo.findAll();
    }

    // ✅ MARK RENT AS PAID
    @PutMapping("/pay/{id}")
    public Tenant pay(@PathVariable Long id){
        Tenant t = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        t.setStatus("PAID");
        return repo.save(t);
    }

    // ✅ TOTAL PENDING RENT
    @GetMapping("/pending")
    public double pending(){
        return repo.findByStatus("UNPAID")
                .stream()
                .mapToDouble(Tenant::getRent)
                .sum();
    }

    // ✅ DELETE TENANT
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        repo.deleteById(id);
    }

    // ✅ FULL UPDATE (NAME + ROOM + RENT + DEPOSIT)
    @PutMapping("/update/{id}")
    public Tenant update(@PathVariable Long id, @RequestBody Tenant t){

        Tenant existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        existing.setName(t.getName());
        existing.setRoomNo(t.getRoomNo());
        existing.setRent(t.getRent());
        existing.setDeposit(t.getDeposit()); // 🔥 IMPORTANT LINE

        return repo.save(existing);
    }

    @PutMapping("/toggle/{id}")
    public Tenant toggle(@PathVariable Long id){

        Tenant t = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        if("PAID".equals(t.getStatus())){
            t.setStatus("UNPAID");
            t.setPaymentDate(null);
        } else {
            t.setStatus("PAID");
            t.setPaymentDate(java.time.LocalDate.now().toString());
        }

        return repo.save(t);
    }

}