package daw2.dwes.morty1.service;

import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationService {

    private final LocationRepository locationRepository;
    private  CharacterRepository characterRepository;

    public LocationService(LocationRepository repository) {
        this.locationRepository = repository;
    }


    public List<Location> findAll() {
        return locationRepository .findAll();
    }

    public Location findById(Long id) {
        return locationRepository.findById(id).orElse(null);
    }


    public void updateName(Long id) {
        Location loc = locationRepository.findById(id).orElse(null);
        loc.setName("Ubicación actualizada");
        locationRepository.save(loc);
    }

    public void createLocationWithCharacter() {
        Location location = new Location();
        location.setName("onda");
        locationRepository.save(location);

        Character character = new Character();
        character.setName("Hector encinas");
        character.setLocation(location);

        characterRepository.save(character);

    }

    public List<Location> obtenerHumanos(){
        return locationRepository.findLocations();
    }

    public void save(Location location) {
        locationRepository.save(location);
    }
}

