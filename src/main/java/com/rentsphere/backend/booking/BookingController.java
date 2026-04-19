package com.rentsphere.backend.booking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @PostMapping("/book")
    public Booking book(@RequestBody Booking booking) {
        booking.setStatus("PENDING");
        return bookingRepository.save(booking);
    }

    @GetMapping("/pg/{pgId}")
    public List<Booking> getByPg(@PathVariable Long pgId) {
        return bookingRepository.findByPgId(pgId);
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getByUser(@PathVariable Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    @PutMapping("/approve/{id}")
    public Booking approve(@PathVariable Long id) {
        Booking b = bookingRepository.findById(id).orElse(null);
        if (b != null) {
            b.setStatus("APPROVED");
            return bookingRepository.save(b);
        }
        return null;
    }

    @PutMapping("/reject/{id}")
    public Booking reject(@PathVariable Long id) {
        Booking b = bookingRepository.findById(id).orElse(null);
        if (b != null) {
            b.setStatus("REJECTED");
            return bookingRepository.save(b);
        }
        return null;
    }

    // 🔥 CANCEL BOOKING
    @DeleteMapping("/cancel/{id}")
    public void cancel(@PathVariable Long id){
        bookingRepository.deleteById(id);
    }

    @GetMapping("/all")
    public List<Booking> all() {
        return bookingRepository.findAll();
    }
}