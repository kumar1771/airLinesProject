package com.example.PNRCreation.Repository;

import com.example.PNRCreation.Model.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger,Long> {
}
