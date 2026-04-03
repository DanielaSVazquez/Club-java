package Modelo;

@SuppressWarnings("serial")
public class Gerente extends Empleado {
	
	// @SuppressWarnings("unused")
	//private static final double SALARIO_POR_HORA = 500;  // Ejemplo: 500 por hora
   
	public Gerente(String nombre, String apellido, String dni, int horasTrabajadas,int diasTrabajados, double salario) {
       super(nombre, apellido, dni, horasTrabajadas, diasTrabajados, salario);
    }
	
	
	@Override
	public String getCargo() {
	        return "Gerente"; // El cargo específico para la clase Gerente
	    }
	
	 public double calcularSalario() {
		 // El salario ya está establecido en el constructor usando el salario de Club
	        return getHorasTrabajadas() * getSalario();  // Salario calculado por horas trabajadas
	       // return getHorasTrabajadas() * SALARIO_POR_HORA; // Calcular salario de Gerente por horas trabajadas
	    }

	@Override
	public boolean puedeEntrar() {
		// TODO Auto-generated method stub
		return false;
	}
}


