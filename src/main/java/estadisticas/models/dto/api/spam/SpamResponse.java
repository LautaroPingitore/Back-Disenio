package estadisticas.models.dto.api.spam;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SpamResponse {
    private Long noSpam;
    private Long spam;
}
