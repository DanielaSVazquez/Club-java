package Modelo;

import java.io.Serializable;

public abstract class Deportista extends Persona implements Serializable {
	
	
	  private static final long serialVersionUID = 1L;
	  
		private Socio socio; // Para los deportistas amateur, es necesario que sean socios.

	    public Deportista(String nombre, String apellido, String dni, Socio socio) {
	        super(nombre, apellido, dni);
	        this.socio = socio;
	    }

	    public Deportista(String nombre, String apellido, String dni) {
	        super(nombre, apellido, dni);
	        this.socio = null;
	    }

	    // Método abstracto que debe ser implementado por las clases que heredan
	    public abstract boolean puedeParticipar();

	    // Getter y Setter
	    public Socio getSocio() {
	        return socio;
	    }

	    public void setSocio(Socio socio) {
	        this.socio = socio;
	    }
	
}
