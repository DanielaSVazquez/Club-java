package Modelo;

@SuppressWarnings("serial")
public class DeportistaProfesional extends Deportista {
	
	// Constantes para el sueldo, cláusula y fecha de vencimiento
    public static final double SUELDO_PACTADO = 100000.00;  // Sueldo fijo
    public static String CLAUSULA_VENTA = "Cláusula de venta fija";  // Cláusula fija
    public static final String FECHA_VENCIMIENTO = "31/12/2025";  // Fecha fija
	
	
	
    private String clausulaVenta;
    private double sueldoPactado;
    private String fechaVencimientoContrato;
    
    
 
    public DeportistaProfesional(String nombre, String apellido, String dni, String clausulaVenta, 
                                 double sueldoPactado, String fechaVencimientoContrato) {
        super(nombre, apellido, dni);
        this.sueldoPactado = SUELDO_PACTADO;  // Asignar sueldo fijo
        this.clausulaVenta = CLAUSULA_VENTA;  // Asignar cláusula fija
        this.fechaVencimientoContrato = FECHA_VENCIMIENTO;  // Asignar fecha fija
        
     
    }

 
	@Override
    public boolean puedeEntrar() {
        // Los deportistas profesionales siempre pueden entrar, no necesitan ser socios
        return true;
    }

    @Override
    public boolean puedeParticipar() {
        // Los deportistas profesionales siempre pueden participar
        return true;
    }

    // Getters y setters para atributos específicos de los deportistas profesionales
    public String getClausulaVenta() {
        return clausulaVenta;
    }

    public void setClausulaVenta(String clausulaVenta) {
        this.clausulaVenta = clausulaVenta;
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
}



