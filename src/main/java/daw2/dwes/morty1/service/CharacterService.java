package daw2.dwes.morty1.service;

import daw2.dwes.morty1.dto.CharacterDTO;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.model.Character;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Service
public class CharacterService {
    @Autowired
    private CharacterRepository characterRepository;
    private final CharacterRepository repository;

    public CharacterService(CharacterRepository repository) {
        this.repository = repository;
    }

    public List<Character> findAll() {
        return repository.findAll();
    }

    public Character findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public String deleteCharacter(Long id) {
        repository.deleteById(id);
        return "Personaje con id " + id + " eliminado correctamente.";
    }

    public void  saveCharacter(Character character) {
        characterRepository.save(character);
    }

    /*public List<Character> obtenerPersonajesMasAltosQue170() {
        return characterRepository.findCharactersTallerThan();
    }

*/
    public int numeroDeCharacters(Long id) { return repository.findCharactersTotals();
    }



}


