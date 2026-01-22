package com.example.PNRCreation.Controller;

import com.example.PNRCreation.Model.Passenger;
import com.example.PNRCreation.Service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passengers")
public class PassengerController {
    @Autowired
    private PassengerService service;
    // CREATE
    @PostMapping
    public Passenger create(@RequestBody Passenger passenger) {
        return service.create(passenger);
    }

    // READ ALL
    @GetMapping
    public List<Passenger> getAll() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Passenger getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Passenger update(@PathVariable Long id, @RequestBody Passenger passenger) {
        return service.update(id, passenger);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Passenger deleted successfully";
    }
}
