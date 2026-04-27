package com.rentsphere.backend.tenant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tenant")
@CrossOrigin("*")
public class TenantController {

    @Autowired
    private TenantRepository repo;

    @Autowired
    private PaymentRepository paymentRepo;

    @PostMapping("/add")
    public Tenant add(@RequestBody Tenant t){
        if(t.getStatus() == null) t.setStatus("UNPAID");
        return repo.save(t);
    }

    @GetMapping("/all")
    public List<Tenant> all(){
        return repo.findAll();
    }

    @GetMapping("/pending")
    public double pending(){
        return repo.findByStatus("UNPAID").stream().mapToDouble(Tenant::getRent).sum();
    }

    // 🔥 SEARCH API (Iske bina search button nahi chalega)
    @GetMapping("/search")
    public List<Tenant> search(@RequestParam String name) {
        return repo.findAll().stream()
                .filter(t -> t.getName().toLowerCase().contains(name.toLowerCase()) ||
                        t.getRoomNo().contains(name))
                .collect(Collectors.toList());
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        repo.deleteById(id);
    }

    @PutMapping("/toggle/{id}")
    public Tenant toggle(@PathVariable Long id){
        Tenant t = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        if("PAID".equals(t.getStatus())){
            t.setStatus("UNPAID");
            t.setPaymentDate(null);
        } else {
            t.setStatus("PAID");
            String today = java.time.LocalDate.now().toString();
            t.setPaymentDate(today);
            Payment p = new Payment();
            p.setTenantId(t.getId());
            p.setTenantName(t.getName());
            p.setAmount(t.getRent());
            p.setPaymentDate(today);
            p.setMonth(java.time.LocalDate.now().getMonth().name());
            paymentRepo.save(p);
        }
        return repo.save(t);
    }

    @GetMapping("/payments/{tenantId}")
    public List<Payment> getHistory(@PathVariable Long tenantId) {
        return paymentRepo.findByTenantId(tenantId);
    }
}