package club;

import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import Modelo.Deportista;
import Modelo.Empleado;
import Modelo.Socio;



    public class Club  {
			
    	
    	
		private double cuotaSocial; // Atributo para cuota social
    	
		  private List<Socio> socios; // Lista de socios 
		  private List<Empleado> empleados; // Lista de empleados
		  private List<Deportista> deportistas; // Lista de deportistas

		
		  
		// Atributos para los salarios de cada tipo de empleado
		    private double salarioGerente;
	        
		    public Club(double cuotaSocial) {
		    	socios = new ArrayList<>();
		    	empleados = new ArrayList<>();
		    	deportistas = new ArrayList<>();
		    	
		    	 this.cuotaSocial = cuotaSocial; // Establece la cuota social al crear el club
		    	
         }
	   
     
		    // Constructor vacío
		    public Club() {
		        socios = new ArrayList<>();
		        empleados = new ArrayList<>();
		        deportistas = new ArrayList<>();
		        this.cuotaSocial = 1000.00; // Valor predeterminado
		    }
		    
		    
		    
		    
		    
		 // Métodos para establecer los salarios para cada tipo de empleado
		    public void establecerSalarioGerente(double salario) {
		        this.salarioGerente = salario;
		    }
		    
		    
		    
		    
		 // Métodos para obtener el salario para cada tipo de empleado
		    public double obtenerSalarioGerente() {
		        return salarioGerente;
		    }
		    
		    
		    
		    
		    
		    

	public static void main(String[] args) {
		//llamamos y hacemos visible la IGU
		Principal princ = new Principal();
		princ.setVisible(true);
		princ.setLocationRelativeTo(null);
		
         }
	

	public List<Socio> getSocios() {
		// TODO Auto-generated method stub
		return socios;
	}
	

	public List<Empleado> getEmpleados() {
		// TODO Auto-generated method stub
		return empleados;
	}
	
	
	public List<Deportista> getDeportistas() {
		// TODO Auto-generated method stub
		return deportistas;
	}
    
	
    
	public void agregarSocio(Socio socio) {
	    this.socios.add(socio);
	}

 
	public void agregarEmpleado(Empleado empleado) {
		 this.empleados.add(empleado);
		
	}
	
   
	public void agregarDeportista(Deportista deportista) {
		this.deportistas.add(deportista);
		// TODO Auto-generated method stub
		
	}
	
	

	
	// Getter y Setter para cuotaSocial
    public  double getCuotaSocial() {
        return cuotaSocial;
    }

    public void setCuotaSocial(double cuotaSocial) {
        this.cuotaSocial = cuotaSocial;
    }
	
	
	
	
	
	
	

	  // Método para buscar socio por DNI
    public Socio buscarSocioPorDni(String dni) {
        for (Socio socio : socios) {
            if (socio.getDni().equals(dni)) {
                return socio;
            }
        }
        return null;  // Si no se encuentra, devuelve null
    }

    
    public double calcularIngresosTotales() {
        double ingresosTotales = 0;

        // Iteramos sobre cada socio y sumamos su ingreso esperado
        for (Socio socio : socios) {
            ingresosTotales += socio.calcularIngresoEsperado();
        }

        return ingresosTotales;
    }
    
    
    
    
    
    
    
    // Guardar el club a XML
    public static void guardarClub(Club club) throws IOException {
        try (XMLEncoder encoder = new XMLEncoder(new FileOutputStream("club.xml"))) {
            encoder.writeObject(club);
        }
    }

    // Cargar el club desde XML
    public static Club cargarClub() throws IOException {
        try (XMLDecoder decoder = new XMLDecoder(new FileInputStream("club.xml"))) {
            return (Club) decoder.readObject();
        }
    }
  
	    
}
