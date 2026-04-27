package com.rentsphere.backend.config;

import com.rentsphere.backend.tenant.Tenant;
import com.rentsphere.backend.tenant.TenantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class RentScheduler {

    @Autowired
    private TenantRepository tenantRepo;

//    @Scheduled(cron = "0 0 0 1 * ?")
    @Scheduled(cron = "0 */1 * * * *")//
    public void resetRentStatus() {
        List<Tenant> tenants = tenantRepo.findAll();
        for (Tenant t : tenants) {
            t.setStatus("UNPAID");
            t.setPaymentDate(null);
            tenantRepo.save(t);
        }
        System.out.println("Scheduler Run: Sabhi tenants ka status UNPAID kar diya gaya hai.");
    }
}