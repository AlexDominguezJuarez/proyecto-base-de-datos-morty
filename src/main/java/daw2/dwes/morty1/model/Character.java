package daw2.dwes.morty1.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "characters")
@Getter @Setter @AllArgsConstructor
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "character_name", nullable = false, length = 255)
    private String name;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "species", length = 100)
    private String species;

    @Column(name = "character_type", length = 100)
    private String type;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    @Column(name = "image_url", length = 255)
    private String image;

    @Column(name = "weight")
    private Float weight;

    @Column(name = "height")
    private Float height;

    @ManyToMany
    @JoinTable(
            name = "character_episode",
            joinColumns = @JoinColumn(name = "character_id"),
            inverseJoinColumns = @JoinColumn(name = "episode_id")
    )
    private List<Episode> episodes;

    public Character(Long id, String name, String status, String species, String type, Gender gender, Location location, String image) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.species = species;
        this.type = type;
        this.gender = gender;
        this.location= location;
        this.image = image;
        this.episodes=episodes;
    }

    public Character() {


    }
}

