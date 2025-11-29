package daw2.dwes.morty1.dto;

import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.model.Gender;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Data
public class CharacterDTO {
    private Long id;

    @NotBlank(message="Debe contener algun valor")
    private String name;


    @NotBlank(message="Debe contener algun valor")
    private String status;


    @NotBlank(message="Debe contener algun valor")
    private String species;


    @NotBlank(message="Debe contener algun valor")
    private String type;


    @NotNull(message = "El género es obligatorio")
    private Gender gender;



    @DecimalMin(value = "0.01", message="El numero debe de ser mayor que 0")
    @DecimalMax(value = "100000", message = "El numero no puede ser mas alto que un millon")
    private float weight;

    @DecimalMin(value = "0.01", message="El numero debe de ser mayor que 0")
    @DecimalMax(value = "100000", message = "El numero no puede ser mas alto que un millon")
    private float height;

    @NotNull(message = "El id no puede estar vacio")
    @Positive(message = "El numero debe de ser mayor que 0")
    private long locationId;

    @NotEmpty(message = "Debe de existir almenos un episodio asociado")
    private List<Long> episodesId;

}
