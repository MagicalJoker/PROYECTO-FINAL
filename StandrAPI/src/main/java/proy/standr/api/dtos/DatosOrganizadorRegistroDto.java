package proy.standr.api.dtos;

/**
 * Se establecen los campos que se introducen a la hora del registro que forman parte
 * de los campos referentes al rol de Organizador
 * @author alex
 */
public record DatosOrganizadorRegistroDto(
		String nombreOrganizacion,
		String nif,
		String telefono) {

}
