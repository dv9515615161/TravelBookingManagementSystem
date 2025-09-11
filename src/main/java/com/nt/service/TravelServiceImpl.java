package com.nt.service;

import com.nt.entity.Travel;
import com.nt.repository.ITravelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TravelServiceImpl implements ITravelService {
    @Autowired
    private ITravelRepository repo;

    @Override
    public void addTravel(Travel travel) {
        repo.save(travel);

    }

    @Override
    public Iterable<Travel> getAllTravels() {
        return repo.findAll();
    }

    @Override
    public Optional<Travel> getTravelById(Long id) {
        return repo.findById(id);
    }

    @Override
    public void deleteTravelById(Long id) {
        repo.deleteById(id);

    }

    @Override
    public boolean existsTravelById(Long id) {
        return false;
    }

    @Override
    public Long countTravels() {
        return 0L;
    }

    @Override
    public void deleteAllTravels() {

    }

    @Override
    public void delete(Travel travel) {

    }
}
