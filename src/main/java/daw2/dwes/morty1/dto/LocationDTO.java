package daw2.dwes.morty1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class LocationDTO {

    private Long id;

    @NotBlank(message="Debe contener algun valor")
    private String name;

    @NotBlank(message="Debe contener algun valor")
    private String type;

    @NotBlank(message="Debe contener algun valor")
    private String dimension;

    @NotEmpty(message = "Debe de haber minimo un personaje asociado")
    private List<Long> characterIds;
}
