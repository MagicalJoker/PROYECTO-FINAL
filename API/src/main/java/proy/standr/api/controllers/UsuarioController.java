package proy.standr.api.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import proy.standr.api.dtos.UsuarioRegistroRequestDto;
import proy.standr.api.dtos.UsuarioRegistroResponseDto;
import proy.standr.api.services.UsuarioService;
/**
 * Controlador encargado de las funcionalidades con "Usuarios".
 * Desde aquí la "vista web" se conectará con la API para hacer la request
 * @author alex
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
	
	// Inicializacion de los servicios

		private UsuarioService usuarioService;
		
		/*
		 * Inyectamos el servicio al controlador
		 * mediante un constructor
		 */
		public UsuarioController(UsuarioService usuarioService) {
			super();
			this.usuarioService = usuarioService;
		}
		
		@PostMapping("/registro") // La url mediante la que conectarse para esta funcionalidad
		public ResponseEntity<UsuarioRegistroResponseDto> registrar(
				@RequestBody UsuarioRegistroRequestDto requestDto) { // Recibe un RequestDto para usuario
			
			// Creamos un nuevo usuario en base a este requestDto llamando a la funcionalidad del servicio
			UsuarioRegistroResponseDto created = usuarioService.registrarUsuario(requestDto); 
			return ResponseEntity.status(HttpStatus.CREATED).body(created); // Lo devolvemos a la vista. Esto sería un formato JSON
		}
	
}
