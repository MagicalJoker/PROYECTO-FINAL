package proy.standr.api.dtos;

/**
 * Se establecen los campos que se introducen a la hora del registro que forman parte
 * de los campos básicos de cualquier usuario
 * @author alex
 */
public record UsuarioRegistroRequestDto(
		String nombre,
		String email,
		String password,
		DatosMercaderRegistroDto mercader,
		DatosOrganizadorRegistroDto organizador) {

}
