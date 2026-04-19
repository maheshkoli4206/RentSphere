package com.rentsphere.backend.pg;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pg")
@CrossOrigin
public class PGController {

    @Autowired
    private PGRepository pgRepository;

    @PostMapping("/add")
    public PG addPG(@RequestBody PG pg) {
        return pgRepository.save(pg);
    }

    @GetMapping("/all")
    public List<PG> getAllPG() {
        return pgRepository.findAll();
    }

    @GetMapping("/search")
    public List<PG> search(@RequestParam String location) {
        return pgRepository.findByLocationIgnoreCase(location);
    }

    // 🔥 OWNER SPECIFIC PG
    @GetMapping("/owner/{ownerId}")
    public List<PG> getByOwner(@PathVariable Long ownerId){
        return pgRepository.findByOwnerId(ownerId);
    }
}