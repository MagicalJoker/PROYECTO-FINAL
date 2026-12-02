package proy.standr.api.services.implementations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import proy.standr.api.dtos.DatosMercaderRegistroDto;
import proy.standr.api.dtos.DatosOrganizadorRegistroDto;
import proy.standr.api.dtos.UsuarioRegistroRequestDto;
import proy.standr.api.dtos.UsuarioRegistroResponseDto;
import proy.standr.api.entities.Mercader;
import proy.standr.api.entities.Organizador;
import proy.standr.api.entities.Usuario;
import proy.standr.api.repositories.MercaderRepository;
import proy.standr.api.repositories.OrganizadorRepository;
import proy.standr.api.repositories.UsuarioRepository;
import proy.standr.api.services.UsuarioService;

/**
 * Implementacion de la funcionalidad de Usuario para el registro
 * @author alex
 */
@Service
public class UsuarioServiceImplementation implements UsuarioService {
	
	/**
	 * MapToResponse para convertir la entidad que se monta a un formato Response 
	 * para poder devolverlo de vuelta a la vista (formato JSON)
	 * @param usuario
	 * @param roles
	 * @return
	 */
	private UsuarioRegistroResponseDto mapToResponseDto(Usuario usuario, List<String> roles) {
		return new UsuarioRegistroResponseDto(
				usuario.getIdUsuario(), 
				usuario.getNombre(), 
				usuario.getEmail(),
				usuario.getFechaAlta(), 
				roles
				);
	}
	
	/**
	 * Saneacion de campos de texto opcionales, evitando cadenas vacias o espacios innecesarios
	 * @param valor
	 * @return
	 */
	private String normalizarOpcional(String valor) {
		if (valor == null || valor.isBlank()) {
			return null;
		}
		return valor.trim();
	}
	
		// Inicializacion de los repositorios

		private UsuarioRepository usuarioRepository;
		private MercaderRepository mercaderRepository;
		private OrganizadorRepository organizadorRepository;
		
		/**
		 * La propia inyeccion de los repositorios de las entidades mediante constructores
		 * para poder utilizar sus métodos
		 * @param usuarioRepository
		 * @param mercaderRepository
		 * @param organizadorRepository
		 */
		public UsuarioServiceImplementation(UsuarioRepository usuarioRepository, MercaderRepository mercaderRepository,
				OrganizadorRepository organizadorRepository) {
			super();
			this.usuarioRepository = usuarioRepository;
			this.mercaderRepository = mercaderRepository;
			this.organizadorRepository = organizadorRepository;
		}

	@Override
	public UsuarioRegistroResponseDto registrarUsuario(UsuarioRegistroRequestDto requestDto) {
		// TODO Auto-generated method stub
		
		/*
		 * Normalizamos los datos quitandole espacios en blanco innecesarios
		 * y pásandolo todo a minúscula
		 */
		String nombreLimpio = requestDto.nombre().trim();
		String emailLimpio = requestDto.email().trim().toLowerCase();
		
		/*
		 * Si ya existe un usuario con el nombre o email introducido en el request,
		 * se devuelve un error
		 */
		if (usuarioRepository.existsByNombre(nombreLimpio) || usuarioRepository.existsByEmail(emailLimpio)) {
			throw new IllegalArgumentException("El nombre de usuario o el email ya estan registrados.");
		}
		
		DatosMercaderRegistroDto mercaderDto = requestDto.mercader(); // Obtenemos los datos de mercaderDto
		String nifMercader = null; // Este campo se inicializa como nulo ya que ser mercader es opcional
		if (mercaderDto != null) { // Si es nulo, el usuario no se está registrando como mercader y se omite todo el proceso
			nifMercader = normalizarOpcional(mercaderDto.nif());
			
			// Se comprueba que no exista ya ese nombre comercial ni el mismo nif 
			if (mercaderRepository.existsByNombreComercial(mercaderDto.nombreComercial().trim())
					|| (nifMercader != null && mercaderRepository.existsByNif(nifMercader))) {
				throw new IllegalArgumentException("El nombre comercial o el NIF de mercader ya existen.");
			}
		}
		
		DatosOrganizadorRegistroDto organizadorDto = requestDto.organizador(); // Obtenemos los datos de organizadorDto
		if (organizadorDto != null) { // Si es nulo, el usuario no se está registrando como organizador y se omite todo el proceso
			
			// Se comprueba que no exista ya un organizador con datos iguales a los introducidos
			if (organizadorRepository.existsByNombreOrganizacion(organizadorDto.nombreOrganizacion().trim())
					|| organizadorRepository.existsByNif(organizadorDto.nif().trim().toUpperCase())
					|| organizadorRepository.existsByTelefono(organizadorDto.telefono().trim())) {
				throw new IllegalArgumentException("El nombre de organizacion, NIF o telefono ya existen.");
			}
		}
		
		/*
		 * Creamos el nuevo usuario
		 */
		Usuario newUsuario = new Usuario(
				null, // El id lo genera automaticamente la base de datos, por lo que aquí lo dejamos como null
				nombreLimpio, 
				emailLimpio, 
				requestDto.password(), 
				LocalDate.now() // Creo que esto sería innecesario dado el @PrePersist de la entidad Usuario para este campo, pero de momento lo voy a dejar aquí
				);

		// Guardamos el usuario mediante el repositorio en la base de datos
		Usuario created = usuarioRepository.save(newUsuario);

		/*
		 *  Creamos una lista donde pondremos los roles del usuario, 
		 *  por ahora "Usuario" (Todos tendrán al menos este rol)
		 */
		List<String> roles = new ArrayList<>();
		roles.add("USUARIO");
		
		/*
		 * Si aplica (es decir, el usuario se registró como mercader), 
		 * se crea la nueva entidad de mercader
		 */
		if (mercaderDto != null) {
			Mercader newMercader = new Mercader(
					created, 
					mercaderDto.nombreComercial().trim(), 
					nifMercader,
					normalizarOpcional(mercaderDto.descripcion())
					);
			mercaderRepository.save(newMercader); // Lo guardamos en la base de datos
			roles.add("MERCADER"); // Y le añadimos el rol correspondiente. Recuerda que todo esto es si la condicion "if (mercadetDto != null)" se cumple!
		}
		
		/*
		 * A su vez que con mercader, 
		 * se crea la entidad de organizador si es necesario
		 */
		if (organizadorDto != null) {
			Organizador newOrganizador = new Organizador(
					created, 
					organizadorDto.nombreOrganizacion().trim(),
					organizadorDto.nif().trim().toUpperCase(), 
					organizadorDto.telefono().trim()
					);
			organizadorRepository.save(newOrganizador); // Guardamos en base de datos
			roles.add("ORGANIZADOR"); // Añadimos el rol correspondiente
		}
		
		return mapToResponseDto(created, roles); // Devolvemos la respuesta en formato de Dto para formar el JSON
		
		/*
		 * Un ejemplo de lo que podría devolver podría ser:
		 * 
		 * {
    			"id": 25,
    			"nombre": "Alex",
    			"email": "alex@gmail.com",
    			"roles": [
        			"USUARIO",
        			"MERCADER"
    			]
			}
		 */
		
	}

}
