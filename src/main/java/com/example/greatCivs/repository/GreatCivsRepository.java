package com.example.greatCivs.repository;


import com.example.greatCivs.model.entity.GreatCivs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GreatCivsRepository extends JpaRepository<GreatCivs, Long> {

}
