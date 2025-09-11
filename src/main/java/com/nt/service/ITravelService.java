package com.nt.service;

import com.nt.entity.Travel;
import java.util.Optional;


public interface ITravelService {

    void addTravel(Travel travel);

    Iterable<Travel> getAllTravels();

    Optional<Travel> getTravelById(Long id);

    void deleteTravelById(Long id);

    boolean existsTravelById(Long id);

    Long countTravels();

    void deleteAllTravels();

    void delete(Travel travel);


}
