package Modelo;

//@SuppressWarnings("serial")
public abstract class PersonalTecnico extends Deportista {
	
	
	private static final long serialVersionUID = 1L;

	// Constantes para el sueldo, cláusula y fecha de vencimiento
    private static final double SUELDO_PACTADO = 50000.00;  // Sueldo fijo
     private static final String FECHA_VENCIMIENTO = "31/12/2025";  // Fecha fija
	
	
	
    private double sueldoPactado;
    private String fechaVencimientoContrato;
    

    public PersonalTecnico(String nombre, String apellido, String dni, double sueldoPactado, String fechaVencimientoContrato) {
        super(nombre, apellido, dni);
        
        this.sueldoPactado = SUELDO_PACTADO;  // Asignar sueldo fijo
        
        this.fechaVencimientoContrato = FECHA_VENCIMIENTO;  // Asignar fecha fija
        
      
    }

    public double getSueldoPactado() {
        return sueldoPactado;
    }

    public void setSueldoPactado(double sueldoPactado) {
        this.sueldoPactado = sueldoPactado;
    }

    public String getFechaVencimientoContrato() {
        return fechaVencimientoContrato;
    }

    public void setFechaVencimientoContrato(String fechaVencimientoContrato) {
        this.fechaVencimientoContrato = fechaVencimientoContrato;
    }

    @Override
    public boolean puedeEntrar() {
        // El personal técnico siempre puede entrar al club
        return true;
    }

    // Método abstracto que puede ser implementado según el tipo de personal técnico
    public abstract void entrenar();
}

         
	
	
     





