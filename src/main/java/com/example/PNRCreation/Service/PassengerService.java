package com.example.PNRCreation.Service;

import com.example.PNRCreation.Model.Passenger;
import com.example.PNRCreation.Repository.PassengerRepository;
import com.example.PNRCreation.util.PnrGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassengerService {
    @Autowired
    private PassengerRepository repository;
    public Passenger create(Passenger passenger) {

        String pnr = PnrGenerator.generatePNR();
        passenger.setPnr(pnr);

        return repository.save(passenger);
    }

    // READ ALL
    public List<Passenger> getAll() {
        return repository.findAll();
    }

    // READ BY ID
    public Passenger getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Passenger not found with id " + id));
    }

    // UPDATE
    public Passenger update(Long id, Passenger updatedPassenger) {
        Passenger existing = getById(id);

        existing.setFirstName(updatedPassenger.getFirstName());
        existing.setLastName(updatedPassenger.getLastName());
        existing.setDob(updatedPassenger.getDob());
        existing.setPhoneNumber(updatedPassenger.getPhoneNumber());
        existing.setBagTag(updatedPassenger.getBagTag());
        existing.setEticket(updatedPassenger.getEticket());

        // PNR should NOT change on update
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
