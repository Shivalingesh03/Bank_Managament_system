package com.bank.controller;



import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bank.dto.CustomerRequestDto;
import com.bank.dto.CustomerResponseDto;
import com.bank.service.AdminCustomerService;


@RestController
@RequestMapping("/api/admin/customers")
public class AdminCustomerController {

    private final AdminCustomerService adminCustomerService;
    

    public AdminCustomerController(AdminCustomerService adminCustomerService) {
        this.adminCustomerService = adminCustomerService;
    }

    /* ---------------- GET ALL CUSTOMERS ---------------- */
    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> getAllCustomers() {
        return ResponseEntity.ok(adminCustomerService.getAllCustomers());
    }

    /* ---------------- GET CUSTOMER BY ID ---------------- */
    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponseDto> getCustomerById(
            @PathVariable Integer customerId) {

        return ResponseEntity.ok(adminCustomerService.getCustomerById(customerId));
    }

    /* ---------------- UPDATE CUSTOMER ---------------- */
    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerResponseDto> updateCustomer(
            @PathVariable Integer customerId,
            @RequestBody CustomerRequestDto requestDto) {

        return ResponseEntity.ok(
                adminCustomerService.updateCustomer(customerId, requestDto));
    }

    /* ---------------- SOFT DELETE CUSTOMER ---------------- */
    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deactivateCustomer(
            @PathVariable Integer customerId) {

        adminCustomerService.deactivateCustomer(customerId);
        return ResponseEntity.noContent().build();
    }
    
    
    
}

