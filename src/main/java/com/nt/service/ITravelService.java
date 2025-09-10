package com.nt.service;

import com.nt.entity.Travel;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface ITravelService {

    void addTravel(Travel travel);
    Iterable<Travel>getAllTravels();
    Optional<Travel> getTravelById(Long id);
    void deleteTravelById(Long id);
    boolean existsTravelById(Long id);
    Long countTravels();
    void deleteAllTravels();
    void delete(Travel travel);


}
