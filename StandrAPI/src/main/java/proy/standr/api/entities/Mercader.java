package proy.standr.api.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Esta clase representa la entidad de Mercader dentro de la API, que contiene los campos:
 * - id (Long)
 * - Usuario/id_usuario (Long) <--- Esta es la misma id de la entidad de Usuario para identificar al mercader
 * - nombreComercial (String) 
 * - nif (String)
 * - descripcion (String)
 * @author alex
 */
@Entity
@Table(name = "mercader", schema = "StandrAPI")
public class Mercader {

	@Id
	private Long id;	// Este ID es solo para el funcionamiento de la API en Java
	
	@OneToOne
	@MapsId
	@JoinColumn(name = "id_usuario", nullable = false, unique = true)
	private Usuario usuario;	// Mapeamos la ID de la entidad "Usuario" al campo "id" propio de Mercader
	
	@Column(name = "nombre_comercial", length = 64, nullable = false, unique = true)
	private String nombreComercial;		// El nombre de su mercado/artístico

	@Column(name = "nif", length = 9, unique = true)
	private String nif;		// Identificador oficial del mercader
	
	@Column(name = "descripcion", length = 256)
	private String descripcion;
	
	/*
	 * Constructores
	 */
	
	// Constructor vacío
	public Mercader() {};
	
	public Mercader(Usuario usuario, String nombreComercial, String nif, String descripcion) {
		super();
		this.usuario = usuario;
		this.nombreComercial = nombreComercial;
		this.nif = nif;
		this.descripcion = descripcion;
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

	public String getNombreComercial() {
		return nombreComercial;
	}
	
	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public void setNombreComercial(String nombreComercial) {
		this.nombreComercial = nombreComercial;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
