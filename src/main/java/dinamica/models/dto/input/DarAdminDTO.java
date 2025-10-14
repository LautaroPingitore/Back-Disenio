package dinamica.models.dto.input;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DarAdminDTO {
    @NotNull
    private Long idAdmin;
    @NotNull
    private Long idUsuario;
}
