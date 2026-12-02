package proy.standr.api.services;

import proy.standr.api.dtos.UsuarioRegistroRequestDto;
import proy.standr.api.dtos.UsuarioRegistroResponseDto;

/**
 * Métodos de la funcionalidades referentes a los usuarios
 * @author alex
 */
public interface UsuarioService {
	
	/**
	 * Método para registrar un usuario en la base de datos, puede ser un usuario normal,
	 * mercader, organizador, o varios
	 * @param request
	 * @return
	 */
	UsuarioRegistroResponseDto registrarUsuario(UsuarioRegistroRequestDto request);
	
}
