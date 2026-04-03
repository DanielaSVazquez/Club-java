package Modelo;

@SuppressWarnings("serial")
public class DeportistaAmateur extends Deportista {

	public DeportistaAmateur(String nombre, String apellido, String dni, Socio socio) {
        super(nombre, apellido, dni, socio);
    }

  
	@Override
    public boolean puedeEntrar() {
        // Los deportistas amateurs solo pueden entrar si son socios
        return getSocio() != null && getSocio().isEsSocio(); 
    }

    @Override
    public boolean puedeParticipar() {
        // Solo pueden participar si son socios
        return puedeEntrar();
    }
}

