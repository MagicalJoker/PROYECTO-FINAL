package proy.standr.api.dtos;

/**
 * Se establecen los campos que se introducen a la hora del registro que forman parte
 * de los campos referentes al rol de Mercader
 * @author alex
 */
public record DatosMercaderRegistroDto(
		String nombreComercial,
		String nif,
		String descripcion) {

}
