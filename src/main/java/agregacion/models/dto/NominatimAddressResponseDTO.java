package agregacion.models.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class NominatimAddressResponseDTO {
    // Mapea a "localidad"
    @JsonProperty("suburb")
    private String suburb;

    // Mapea a "ciudad"
    @JsonProperty("city")
    private String city;

    // A veces la ciudad viene como "town" o "village"
    @JsonProperty("town")
    private String town;

    @JsonProperty("village")
    private String village;

    // Mapea a "provincia"
    @JsonProperty("state")
    private String state;

    public String getCity() {
        if (city != null) return city;
        if (town != null) return town;
        return village;
    }
}
