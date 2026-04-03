package Modelo;

import java.io.Serializable;

public abstract  class Empleado extends Persona implements Serializable {
           
            private int horasTrabajadas; // Para Gerente, Asistente, Secretario
            private int diasTrabajados;  // Para Limpieza
            private double salario;
         
	       private static final long serialVersionUID = 1L;
	  
	
	
    public Empleado(String nombre, String apellido, String dni, int horasTrabajadas, int diasTrabajados, double salario) {
        super(nombre, apellido, dni);
        this.horasTrabajadas = horasTrabajadas;
        this.diasTrabajados = diasTrabajados;
        this.salario = salario;
    }


	

	public abstract double calcularSalario();

    
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

   
	public int getDiasTrabajados() {
		return diasTrabajados;
	}

    public void setDiasTrabajados(int diasTrabajados) {
		this.diasTrabajados = diasTrabajados;
	}

	
	public double getSalario() {
        return salario;
    }
	
	public void setSalarioPorHora(double salario) {
        this.salario = salario;
    }


	public abstract Object getCargo();


} 

   
