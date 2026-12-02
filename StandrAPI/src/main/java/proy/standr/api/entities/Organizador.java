package proy.standr.api.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Esta clase representa la entidad de Organizador dentro de la API, que contiene los campos:
 * - id (Long)
 * - Usuario/id_usuario (Long) <--- Esta es la misma id de la entidad de Usuario para identificar al organizador
 * - nombreOrganizacion (String) 
 * - nif (String)
 * - telefono (String)
 * @author alex
 */
@Entity
@Table(name = "organizador", schema = "StandrAPI")
public class Organizador {

	@Id
	private Long id;	// Este ID es solo para el funcionamiento de la API en Java
	
	@OneToOne
	@MapsId
	@JoinColumn(name = "id_usuario", nullable = false, unique = true)
	private Usuario usuario;	// Mapeamos la ID de la entidad "Usuario" al campo "id" propio de Organizador
	
	@Column(name = "nombre_organizacion", nullable = false, length = 64, unique = true)
	private String nombreOrganizacion;
	
	@Column(name = "nif", nullable = false, length = 9, unique = true)
	private String nif; // Identificador de la empresa/organizacion
	
	@Column(name = "telefono", nullable = false, unique = true)
	private String telefono;
	
	/*
	 * Constructores
	 */
	
	// Constructor vacío
	public Organizador() {};
	
	public Organizador(Usuario usuario, String nombreOrganizacion, String nif, String telefono) {
		super();
		this.usuario = usuario;
		this.nombreOrganizacion = nombreOrganizacion;
		this.nif = nif;
		this.telefono = telefono;
	}
	
	/*
	 * Getters & Setters
	 */
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public String getNombreOrganizacion() {
		return nombreOrganizacion;
	}

	public void setNombreOrganizacion(String nombreOrganizacion) {
		this.nombreOrganizacion = nombreOrganizacion;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
}
