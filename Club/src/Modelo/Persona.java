package Modelo;

import java.io.Serializable;

public abstract  class Persona implements Serializable {


	private static final long serialVersionUID = 1L;
	private String nombre;
	private String apellido;
	private String dni;
	
	
	public Persona(String nombre, String apellido, String dni) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.dni = dni;
	}


	public Persona() {
		
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellido() {
		return apellido;
	}


	public void setApellido(String apellido) {
		this.apellido = apellido;
	}


	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}
	
	 public abstract boolean puedeEntrar(); // Método abstracto para verificar si puede entrar al club
}
