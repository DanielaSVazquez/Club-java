package Modelo;

@SuppressWarnings("serial")
public class Asistente extends Empleado {
	
	// private static final double SALARIO_POR_HORA = 300;  // Ejemplo: 300 por hora
	
	public Asistente(String nombre, String apellido, String dni, int horasTrabajadas, int diasTrabajados, double salario) {
        super(nombre, apellido, dni, horasTrabajadas, diasTrabajados, salario);
    }

	
	
    public String getCargo() {
        return "Asistente"; // El cargo específico para la clase Asistente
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

