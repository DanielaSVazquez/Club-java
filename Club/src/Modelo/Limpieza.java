package Modelo;

//Limpieza.java
  @SuppressWarnings("serial")
  public class Limpieza extends Empleado {
      
	  //private static final double SALARIO_POR_DIA = 1500;  // Ejemplo: 1500 por día
	  
  // Constructor para Limpieza
       public Limpieza(String nombre, String apellido, String dni, int horasTrabajadas, int diasTrabajados, double salario) {
           super(nombre, apellido, dni, horasTrabajadas, diasTrabajados, salario);
         
  }
       
       
       @Override
	public String getCargo() {
           return "Limpieza"; // El cargo específico para la clase Gerente
       }
 
     // Método para calcular salario
      @Override
        public double calcularSalario() {
    	  return getDiasTrabajados() * getSalario();  // Salario calculado por horas trabajadas
    	 // return getDiasTrabajados() * SALARIO_POR_DIA;
  }

 

    @Override
   public boolean puedeEntrar() {
      	// TODO Auto-generated method stub
     	return false;
  }
 }

   


