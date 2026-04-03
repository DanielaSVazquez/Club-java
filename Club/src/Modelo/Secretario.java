package Modelo;

@SuppressWarnings("serial")
public class Secretario extends Empleado {
	
	//
	public Secretario(String nombre, String apellido, String dni, int horasTrabajadas, int diasTrabajados, double salario) {
        super(nombre, apellido, dni, horasTrabajadas, diasTrabajados, salario);
    }
    

	
	 @Override
	public String getCargo() {
	        return "Secretario"; // El cargo específico para la clase Gerente
	    }
	 
	 
    @Override
    public double calcularSalario() {
    	  return getHorasTrabajadas() * getSalario();  // Salario calculado por horas trabajadas
    	// return getHorasTrabajadas() * SALARIO_POR_HORA;
    }


	@Override
	public boolean puedeEntrar() {
		// TODO Auto-generated method stub
		return false;
	}
}
