package daw2.dwes.morty1.service;

import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.repository.EpisodeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EpisodeService {
    private final EpisodeRepository repository;


    public EpisodeService(EpisodeRepository repository) {
        this.repository = repository;
    }

    public List<Episode> findAll() {
        return repository.findAll();
    }

    public Episode findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void añadirEpisode() {
        Episode episode = new Episode();
        episode.setName("Nuevo episodio");
        episode.setAirDate(LocalDate.now());
        episode.setEpisodeCode("11111111");
        repository.save(episode);
    }

    public List<Episode>filtrarPorFecha(){
        return repository.findEpisodesBefore(LocalDate.of(2015, 1, 1));

    }


    public List<Episode> findAllById(List<Long> ids) {
        return repository.findAllById(ids);
    }


    public Long contarEpisodios() {
        return repository.findEpisodesTotals();
    }

    public List<Episode> obtenerEpisodiosAntes2015() {
        // Poner la fecha concreta que quieras
        LocalDate fecha = LocalDate.of(2015, 1, 1);
        return repository.findEpisodesBefore(fecha);
    }


}

