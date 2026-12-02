package proy.standr.api.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import proy.standr.api.entities.Usuario;

/**
 * Repositorio de los métodos derivados referentes a todos los Usuarios, para comprobar la existencia en base
 * a campos únicos y encontrar usuarios concretos
 * @author alex
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	
	/**
	 * Método derivado para comprobar si existe un usuario por ese Email 
	 * @param email
	 * @return
	 */
	public boolean existsByEmail(String email);
	
	/**
	 * Método derivado para comprobar si existe un usuario por ese Nombre
	 * @param nombre
	 * @return
	 */
	public boolean existsByNombre(String nombre);

	/**
	 * Método derivado para encontrar un usuario por una direccion email específica
	 * @param email
	 * @return
	 */
	public Optional<Usuario> findByEmail(String email);
	
	/**
	 * Método derivado para encontrar un usuario por un nombre específico
	 * @param nombre
	 * @return
	 */
	public Optional<Usuario> findByNombre(String nombre);
	
}
