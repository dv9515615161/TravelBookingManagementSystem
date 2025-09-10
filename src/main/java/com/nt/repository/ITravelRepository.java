package com.nt.repository;

import com.nt.entity.Travel;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITravelRepository extends CrudRepository<Travel, Integer> {

}
