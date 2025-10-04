package com.example.civatest.service;

import com.example.civatest.entity.Bus;
import com.example.civatest.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BusService {
    @Autowired
    BusRepository busRepository;

    public List<Bus> getBuses() {
        return busRepository.findAll();
    }

    public Optional<Bus> getBusById(Long id) {
        return busRepository.findById(id);
    }

    public void update(Bus bus) {
        busRepository.save(bus);
    }

    public void delete(Long id) {
        busRepository.deleteById(id);
    }
}
