package com.example.civatest.controller;

import com.example.civatest.entity.Bus;
import com.example.civatest.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/v1/bus")
public class BusController {
    @Autowired
    private BusService busService;

    @GetMapping
    public List<Bus> GetAll() {
        return busService.getBuses();
    }

    @PostMapping
    public void UpdateBus(@RequestBody Bus bus) {
        busService.update(bus);
    }

    @DeleteMapping("/{id}")
    public void DeleteBus(@PathVariable("id") Long id) {
        busService.delete(id);
    }

    @GetMapping("/{id}")
    public Optional<Bus> GetBusById(@PathVariable("id") Long id) {
        return busService.getBusById(id);
    }
}
