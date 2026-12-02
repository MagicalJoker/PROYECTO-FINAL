package proy.standr.api.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import proy.standr.api.entities.Mercader;

/**
 * Repositorio de los métodos derivados referentes a los Mercaderes, para comprobar la existencia en base
 * a campos únicos y encontrar mercaderes concretos
 * @author alex
 */
@Repository
public interface MercaderRepository extends JpaRepository<Mercader, Long> {

	/**
	 * Método derivado para comprobar si existe un organizador por ese Nif
	 * @param nif
	 * @return
	 */
	public boolean existsByNif(String nif);
	
	/**
	 * Método derivado para comprobar si existe un organizador por ese Nombre Comercial
	 * @param nombreComercial
	 * @return
	 */
	public boolean existsByNombreComercial(String nombreComercial);

	/**
	 * Método derivado para encontrar un usuario por un Nif
	 * @param nif
	 * @return
	 */
	public Optional<Mercader> findByNif(String nif);
	
	/**
	 * Método derivado para encontrar un usuario por un Nombre Comercial
	 * @param nombreComercial
	 * @return
	 */
	public Optional<Mercader> findByNombreComercial(String nombreComercial);

}
