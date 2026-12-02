package proy.standr.api.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import proy.standr.api.entities.Organizador;

/**
 * Repositorio de los métodos derivados referentes a los Organizadores, para comprobar la existencia en base
 * a campos únicos y encontrar organizadores concretos
 * @author alex
 */
@Repository
public interface OrganizadorRepository extends JpaRepository<Organizador, Long> {
	
	/**
	 * Método derivado para comprobar si existe un organizador por ese Nif
	 * @param nif
	 * @return
	 */
	public boolean existsByNif(String nif);
	
	/**
	 * Método derivado para comprobar si existe un organizador por ese Telefono
	 * @param telefono
	 * @return
	 */
	public boolean existsByTelefono(String telefono);
	
	/**
	 * Método derivado para comprobar si existe un organizador por ese Nombre de Organizacion
	 * @param nombreOrganizacion
	 * @return
	 */
	public boolean existsByNombreOrganizacion(String nombreOrganizacion);

	/**
	 * Método derivado para encontrar un organizador por un Nif
	 * @param nif
	 * @return
	 */
	public Optional<Organizador> findByNif(String nif);
	
	/**
	 * Método derivado para encontrar un organizador por un Telefono
	 * @param telefono
	 * @return
	 */
	public Optional<Organizador> findByTelefono(String telefono);
	
	/**
	 * Método derivado para encontrar un organizador por un Nombre de Organizacion
	 * @param nombreOrganizacion
	 * @return
	 */
	public Optional<Organizador> findByNombreOrganizacion(String nombreOrganizacion);
	
}
