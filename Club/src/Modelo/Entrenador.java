package Modelo;

public class Entrenador extends PersonalTecnico{
	

	private static final long serialVersionUID = 1L;

     public Entrenador(String nombre, String apellido, String dni, double sueldoPactado, String fechaVencimientoContrato) {
         super(nombre, apellido, dni, sueldoPactado, fechaVencimientoContrato);
     }

     @Override
     public void entrenar() {
         // Implementación de cómo el entrenador entrena
         System.out.println("El entrenador está entrenando.");
        }

       @Override
      public boolean puedeParticipar() {
	     // TODO Auto-generated method stub
	   return false;
     }
}