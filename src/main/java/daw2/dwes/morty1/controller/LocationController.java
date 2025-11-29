package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.dto.CharacterDTO;
import daw2.dwes.morty1.dto.LocationDTO;
import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.EpisodeService;
import daw2.dwes.morty1.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/locations")
public class LocationController {
    private final LocationService service;
    private final CharacterService characterService;
    private final EpisodeService episodeService;


    public LocationController(LocationService service, EpisodeService episodeService,CharacterService characterService) {
        this.service = service;
        this.characterService = characterService;
        this.episodeService = episodeService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("locations", service.findAll());
        return "locations/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("location", service.findById(id));
        return "locations/detail";
    }

    @GetMapping("/update/{id}")
    public String  update(@PathVariable Long id, Model model) {
        service.updateName(id);
        model.addAttribute("locations",service.findAll());
        return "locations/list";
    }



    @GetMapping("/humano")
    public String localizacionFiltradaHumanos(Model model) {
        List<Location> locationsConHumanos = service.obtenerHumanos();
        model.addAttribute("locations", locationsConHumanos);
        return "locations/list";
    }


    //PRACTICA 3

    @GetMapping("/create")
    public String createLocation(Model model) {

        model.addAttribute("location", new LocationDTO());
        model.addAttribute("characters", characterService.findAll());
        return "locations/forms";
    }

    @PostMapping("/create")
    public String createLocation(@Valid @ModelAttribute("location") LocationDTO locationDTO, BindingResult result, Model model) {
        Location location = new Location();
        if (result.hasErrors()) {
            model.addAttribute("location", locationDTO);
            model.addAttribute("characters", characterService.findAll());
            return "locations/forms";
        }

        location.setName(locationDTO.getName());
        location.setType(locationDTO.getType());
        location.setDimension(locationDTO.getDimension());

        List<Character> characters = new ArrayList<>();
        for (Long id : locationDTO.getCharacterIds()) {
            characters.add(characterService.findById(id));
        }
        location.setCharacters(characters);
        service.save(location);

        return "redirect:/locations";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Location location = service.findById(id);
        LocationDTO locationDTO=new LocationDTO();

        locationDTO.setName(location.getName());
        locationDTO.setType(location.getType());
        locationDTO.setDimension(location.getDimension());

        List<Long> characterIds = new ArrayList<>();
        for (Character character : location.getCharacters()) {
            characterIds.add(character.getId());
        }
        locationDTO.setCharacterIds(characterIds);

        model.addAttribute("location", locationDTO);
        model.addAttribute("characters", characterService.findAll());

        return "locations/forms";

    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute("location") @Valid LocationDTO locationDTO,BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("location", locationDTO);
            model.addAttribute("characters", characterService.findAll());
            return "locations/forms";
        }

        Location location=new Location();
        location.setName(locationDTO.getName());
        location.setType(locationDTO.getType());
        location.setDimension(locationDTO.getDimension());

        List<Character> characters=new ArrayList<>();
        for(Long id : locationDTO.getCharacterIds()) {
            Character character1=characterService.findById(id);
            characters.add(character1);
        }
        location.setCharacters(characters);
        service.save(location);

        return "redirect:/locations";

    }
}
