package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;
import java.util.List;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {
    
    @Autowired
    private MembershipTypeRepository membershipTypeRepository;
    
    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType saved = membershipTypeRepository.save(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        membershipType.setTypeId(id);
        MembershipType updated = membershipTypeRepository.save(membershipType);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping
    public ResponseEntity<List<MembershipType>> getAllMembershipTypes() {
        List<MembershipType> types = membershipTypeRepository.findAll();
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
        MembershipType type = membershipTypeRepository.findById(id).orElse(null);
        return ResponseEntity.ok(type);
    }
    
    @GetMapping("/name/{typeName}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String typeName) {
        List<MembershipType> types = membershipTypeRepository.findByTypeName(typeName);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price")
    public ResponseEntity<List<MembershipType>> getMembershipTypesByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<MembershipType> types = membershipTypeRepository.findByPriceRange(min, max);
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer duration) {
        List<MembershipType> types = membershipTypeRepository.findByDurationGreaterThan(duration);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        List<MembershipType> types = membershipTypeRepository.findByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
}
