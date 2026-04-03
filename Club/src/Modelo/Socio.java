package Modelo;

import java.io.Serializable;

import club.Club;

public class Socio extends Persona implements Serializable {
     
	private static final long serialVersionUID = 1L;
	

	    private double cuotaSocial;  // La cuota social que el socio debe pagar.
	    private int mesesDeuda;  // 0 = no tiene deuda, 1 = un mes de deuda, 2 = dos meses de deuda.
	    private boolean suspendido;  // Si el socio está suspendido por falta de pago.
	    private final double interes = 0.15;  // 15% de interés por mes atrasado.
	    private int mesesDeDeudaVencida; // Meses que tiene la deuda vencida.
	    
	 
	    private boolean tieneContrato;  //  atributo para saber si tiene contrato
	 
	    private boolean esSocio;
      
      
      public Socio(String nombre, String apellido, String dni, Club club,  boolean esSocio, boolean tieneContrato) {
		super(nombre, apellido, dni);
		
		    this.cuotaSocial = club.getCuotaSocial(); // Obtenemos la cuota social del club
		 //  this.setCuotaSocial(1000.00); // Cuota inicial 
	        this.setMesesDeuda(0);
	        this.setSuspendido(false);
	        this.setMesesDeDeudaVencida(0);
	        this.setEsSocio(esSocio);
	    
	}

      
   // Constructor con cuota personalizada
      public Socio(String nombre, String apellido, String dni, double cuotaSocial, boolean esSocio, boolean tieneContrato) {
          super(nombre, apellido, dni);
          this.cuotaSocial = cuotaSocial; 
          this.esSocio = esSocio;
          this.tieneContrato = tieneContrato;
          this.suspendido = false;  // No suspendido al inicio
          this.mesesDeDeudaVencida = 0;  // No hay deuda vencida
          this.mesesDeuda = 0;
             
      }

      public static void agregarSocio(String nombre, String apellido, String dni) {
		
	}


	
    // Método para pagar la cuota
    public void pagarCuota() {
        // Reseteamos la deuda y suspendemos la suspensión
        this.mesesDeuda = 0;
        this.suspendido = false;
        this.mesesDeDeudaVencida = 0;
    }

    
    
 // Método para adelantar un mes
    public void adelantarMes() {
        if (this.mesesDeuda < 2) {
            // Si el socio no está suspendido, se incrementa la deuda
            this.mesesDeuda++;
        }
        // Si el socio alcanza 2 meses de deuda, se suspende automáticamente
        if (this.mesesDeuda == 2) {
            this.suspendido = true;
        }
    }
    
    
    
    
 // Método para reincorporarse (pagar la deuda y reiniciar los meses de deuda)
    public void reincorporarse1() {
        if (this.suspendido) {
            @SuppressWarnings("unused")
			double deudaTotal = calcularDeudaTotal();
            // Pagar la deuda y reiniciar los meses de deuda
            this.mesesDeuda = 0;
            this.suspendido = false;

        }
    }

    // Método para pagar la cuota
    public void pagarCuota1() {
        if (!this.suspendido && this.mesesDeuda > 0) {
            this.mesesDeuda--;
        }
    }
    
    
    
    public double calcularIngresoEsperado() {
        double ingresos = cuotaSocial;
        
        
        // Si el socio tiene deuda, agregamos los intereses correspondientes
        if (mesesDeuda > 0) {
            double deudaAcumulada = mesesDeuda * cuotaSocial;  // Total de la deuda acumulada
            double intereses = deudaAcumulada * interes;  // Intereses por la deuda acumulada
            ingresos += intereses;  // Sumamos los intereses al ingreso esperado
        }
        
        // Si el socio está suspendido, se agrega una penalización adicional
        if (suspendido) {
            // Penalización del 10% 
            ingresos += cuotaSocial * 0.10;  
        }

        return ingresos;  // Retornamos el ingreso esperado (cuota social + intereses + penalización)
    }



    // Método que calcula la deuda total
    public double calcularDeudaTotal() {
        double deudaTotal = 0;

        
        // Si el socio tiene 2 meses de deuda y está suspendido
        if (this.mesesDeuda == 2) {
            // Deuda por los 2 meses de deuda + el 15% de interés
            deudaTotal = (2 * this.cuotaSocial) * 1.15;
            // Añadir la cuota del mes de reincorporación (tercer mes)
            deudaTotal += this.cuotaSocial;
        } else if (this.mesesDeuda > 2) {
            // Si tuviera más de 2 meses de deuda (en este caso debería estar suspendido)
            deudaTotal = (2 * this.cuotaSocial) * 1.15;
            deudaTotal += this.cuotaSocial;  // Añadir la cuota del mes de reincorporación
        } else if (this.mesesDeuda > 0) {
            // Si tiene deuda pero no más de 2 meses, simplemente sumamos la cuota de los meses vencidos
            deudaTotal = this.mesesDeuda * this.cuotaSocial;
        }
		return deudaTotal;
        
    }
        
        
	@Override
	public boolean puedeEntrar() {
		  // Si tiene contrato o no está suspendido, puede entrar
           return tieneContrato || !suspendido;
	}


	public double getCuotaSocial() {
		return cuotaSocial;
	}


	public void setCuotaSocial(double cuotaSocial) {
		this.cuotaSocial = cuotaSocial;
	}


	public int getMesesDeuda() {
		return mesesDeuda;
	}


	public void setMesesDeuda(int mesesDeuda) {
		this.mesesDeuda = mesesDeuda;
	}


	public boolean isSuspendido() {
		return suspendido;
	}


	public void setSuspendido(boolean suspendido) {
		this.suspendido = suspendido;
	}


	public double getInteres() {
		return interes;
	}


	public int getMesesDeDeudaVencida() {
		return mesesDeDeudaVencida;
	}



	public void setMesesDeDeudaVencida(int mesesDeDeudaVencida) {
		this.mesesDeDeudaVencida = mesesDeDeudaVencida;
	}


	public boolean getSuspendido() {
		// TODO Auto-generated method stub
		return false;
	}

	
	public double reincorporarse() {
		return cuotaSocial;
	   
	}


	public boolean isEsSocio() {
		return esSocio;
	}


	public void setEsSocio(boolean esSocio) {
		this.esSocio = esSocio;
	}

	
	 public boolean tieneContrato() {
	        return tieneContrato;
	    }

	 public void setTieneContrato(boolean tieneContrato) {
	        this.tieneContrato = tieneContrato;
	    }
	
}
 