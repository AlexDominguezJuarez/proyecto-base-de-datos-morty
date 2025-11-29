package daw2.dwes.morty1.repository;

import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface CharacterRepository extends JpaRepository<Character, Long> {

    @Query("SELECT c FROM Character c WHERE c.height > :height")
    List<Character> findCharactersTallerThan(@Param("height") double height);



    @Query("SELECT e FROM Episode e WHERE e.airDate < :airDate")
    List<Episode> findEpisodesBefore(@Param("airDate") Date airDate);



    @Query("SELECT COUNT(e.id) FROM Episode e")
    Long findEpisodesTotals();

    @Query("SELECT COUNT(c) FROM Character c")
    int findCharactersTotals();



    /*
    @Query("SELECT l FROM Location l JOIN Character c ON c.ubicacion.id = l.id WHERE c.especie = 'Humano'")
    List<Location> findLocationsOfHumans();
    */
}

