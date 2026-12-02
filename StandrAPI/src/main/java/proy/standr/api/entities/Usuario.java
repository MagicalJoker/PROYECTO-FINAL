package proy.standr.api.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

/**
 * Esta clase representa la entidad de Usuario dentro de la API, que es la principal. Contiene los campos:
 * - idUsuario (Long)
 * - nombre (String) 
 * - email (String)
 * - password (String)
 * - fechaAlta (LocalDate)
 * @author alex
 */
@Entity
@Table(name = "usuario", schema = "StandrAPI")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	private Long idUsuario; 	// El id que identifica a un Usuario
	
	@Column(name = "nombre", unique = true, nullable = false)
	private String nombre;
	
	@Column(name = "email", unique = true, nullable = false)
	private String email;
	
	@Column(name = "password", nullable = false)
	private String password;
	
	@Column(name = "fecha_alta", nullable = false)
	private LocalDate fechaAlta;
	
	@PrePersist		// Este método le asigna la fecha de alta automatica si se inserta la entidad con un null en este campo
	public void asignarFechaAlta() {
		if (fechaAlta == null) {
			fechaAlta = LocalDate.now();
		}
	}
	
	/*
	 * Constructores
	 */
	
	// Constructor vacío
	public Usuario() {};
	
	public Usuario(Long idUsuario, String nombre, String email, String passwordHash, LocalDate fechaAlta) {
		super();
		this.idUsuario = idUsuario;
		this.nombre = nombre;
		this.email = email;
		this.password = passwordHash;
		this.fechaAlta = fechaAlta;
	}
	
	/*
	 * Getters & Setters
	 */
	
	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasswordHash() {
		return password;
	}

	public void setPasswordHash(String passwordHash) {
		this.password = passwordHash;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	
}
