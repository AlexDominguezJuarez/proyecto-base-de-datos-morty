package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.dto.CharacterDTO;
import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.model.Gender;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.EpisodeService;
import daw2.dwes.morty1.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import daw2.dwes.morty1.model.Character;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/characters")
public class CharacterController {
    private final CharacterService service;
    private final LocationService locationService;
    private final EpisodeService episodeService;

    public CharacterController(CharacterService service,EpisodeService episodeService,LocationService locationService) {
        this.service = service;
        this.episodeService = episodeService;
        this.locationService = locationService;

    }


//DEL OTRO DIA

    @GetMapping
    public String list(Model model) {
        model.addAttribute("characters", service.findAll());
        return "characters/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("character", service.findById(id));
        return "characters/detail";
    }

    /*

    @GetMapping("/altura")
    public String altura(Model model) {
        model.addAttribute("characters",service.obtenerPersonajesMasAltosQue170());
        return  "characters/list";
    }*/



    //PRACTICA 3


    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("character", new CharacterDTO());
        model.addAttribute("episodes", episodeService.findAll());
        model.addAttribute("locations", locationService.findAll());
        model.addAttribute("genders", Gender.values());
        return "characters/forms";
    }

    @PostMapping("/create")
    public String save(@ModelAttribute("character") @Valid CharacterDTO characterDTO,
                       BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("episodes", episodeService.findAll());
            model.addAttribute("locations", locationService.findAll());
            model.addAttribute("genders", Gender.values());
            return "characters/forms";
        }

        Character character = new Character();
        character.setName(characterDTO.getName());
        character.setStatus(characterDTO.getStatus());
        character.setSpecies(characterDTO.getSpecies());
        character.setType(characterDTO.getType());
        character.setGender(characterDTO.getGender());
        character.setHeight(characterDTO.getHeight());
        character.setWeight(characterDTO.getWeight());
        character.setLocation(locationService.findById(characterDTO.getLocationId()));

        List<Episode> episodes = new ArrayList<>();
        for (Long id : characterDTO.getEpisodesId()) {
            episodes.add(episodeService.findById(id));
        }
        character.setEpisodes(episodes);

        service.saveCharacter(character);

        return "redirect:/characters";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Character character = service.findById(id);

        CharacterDTO characterDTO = new CharacterDTO();
        characterDTO.setId(character.getId());
        characterDTO.setName(character.getName());
        characterDTO.setSpecies(character.getSpecies());
        characterDTO.setType(character.getType());
        characterDTO.setHeight(character.getHeight());
        characterDTO.setWeight(character.getWeight());
        characterDTO.setGender(character.getGender());
        characterDTO.setLocationId(character.getLocation().getId());

        // Convertimos List<Episode> a List<Long>
        List<Long> episIds = new ArrayList<>();
        for (Episode epi : character.getEpisodes()) {
            episIds.add(epi.getId());
        }
        characterDTO.setEpisodesId(episIds);

        model.addAttribute("character", characterDTO);
        model.addAttribute("episodes", episodeService.findAll());
        model.addAttribute("locations", locationService.findAll());
        model.addAttribute("genders", Gender.values());
        return "characters/forms";
    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute("character") @Valid CharacterDTO characterDTO,
                       BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("episodes", episodeService.findAll());
            model.addAttribute("locations", locationService.findAll());
            model.addAttribute("genders", Gender.values());
            return "characters/forms";
        }

        Character character = service.findById(characterDTO.getId());
        character.setName(characterDTO.getName());
        character.setStatus(characterDTO.getStatus());
        character.setSpecies(characterDTO.getSpecies());
        character.setType(characterDTO.getType());
        character.setGender(characterDTO.getGender());
        character.setHeight(characterDTO.getHeight());
        character.setWeight(characterDTO.getWeight());
        character.setLocation(locationService.findById(characterDTO.getLocationId()));

        List<Episode> episodes = new ArrayList<>();
        for (Long id : characterDTO.getEpisodesId()) {
            episodes.add(episodeService.findById(id));
        }
        character.setEpisodes(episodes);

        service.saveCharacter(character);

        return "redirect:/characters";
    }

   /* @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        for (Character personaje:characters){
           if (personaje.getId().equals(id)) {
               characters.remove(personaje);
           }
        }
        return "redirect:/characters/list";
*/
}

