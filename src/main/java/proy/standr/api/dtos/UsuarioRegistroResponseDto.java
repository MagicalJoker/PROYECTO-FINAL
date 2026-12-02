package proy.standr.api.dtos;

import java.time.LocalDate;
import java.util.List;

/**
 * La respuesta de la API con la informacion de un usuario, a la vez de que roles posee
 * @author alex
 */
public record UsuarioRegistroResponseDto(
		Long idUsuario,
        String nombre,
        String email,
        LocalDate fechaAlta,
        List<String> roles) {

}
