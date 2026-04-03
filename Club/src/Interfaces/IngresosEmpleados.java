package Interfaces;


import java.util.List;


import javax.swing.JButton;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import Modelo.Asistente;
import Modelo.Empleado;
import Modelo.Gerente;
import Modelo.Limpieza;
import Modelo.Secretario;
import club.Club;

import java.awt.Font;

public class IngresosEmpleados extends JFrame {

	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private JPanel contentPane;
    private JTable tablaIngresos;
    
	    
	    public IngresosEmpleados(Club club) {
	        // Configuración básica de la ventana
	        setTitle("Ingresos por Cargo");
	        setBounds(100, 100, 600, 400);
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
	        //setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

	        // Contenedor principal
	        JPanel contentPane = new JPanel();
	        setContentPane(contentPane);
	        contentPane.setLayout(null);

	        // Etiqueta del título
	        JLabel lblTitulo = new JLabel("Salarios Mensuales Empleados");
	        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 15));
	        lblTitulo.setBounds(180, 10, 250, 30);
	        contentPane.add(lblTitulo);

	        // Crear la tabla para mostrar los ingresos
	        JScrollPane scrollPane = new JScrollPane();
	        scrollPane.setBounds(10, 50, 560, 250);
	        contentPane.add(scrollPane);

	        tablaIngresos = new JTable();
	        scrollPane.setViewportView(tablaIngresos);

	        // Botón para actualizar la tabla de ingresos
	        JButton btnActualizar = new JButton("Actualizar");
	        btnActualizar.addActionListener(e -> cargarTablaIngresos(club));  // Cargar los ingresos cuando se presiona el botón
	        btnActualizar.setBounds(250, 310, 100, 30);
	        contentPane.add(btnActualizar);

	        // Escuchar cuando se abre la ventana para cargar los datos
	        addWindowListener(new java.awt.event.WindowAdapter() {
	            @Override
	            public void windowOpened(java.awt.event.WindowEvent e) {
	                cargarTablaIngresos(club);  // Al abrir la ventana, cargar los ingresos
	            }
	        });
	    }

	    // Método para cargar la tabla con los ingresos por cargo
	    public void cargarTablaIngresos(Club club) {
	        List<Empleado> empleados = club.getEmpleados();
	        
	        // Definir un arreglo para acumular los ingresos de cada cargo
	        double totalGerentes = 0.0;
	        double totalSecretarios = 0.0;
	        double totalAsistentes = 0.0;
	        double totalLimpieza = 0.0;

	        
	        // Calcular los ingresos mensuales de los empleados según sus horas o días trabajados
	        for (Empleado empleado : empleados) {
	            double salarioMensual = 0.0;

	            if (empleado instanceof Gerente || empleado instanceof Secretario || empleado instanceof Asistente) {
	                // Estos empleados tienen salario mensual según las horas trabajadas
	                int horasTrabajadas = empleado.getHorasTrabajadas();  // Obtener las horas trabajadas del empleado
	                double salarioPorHora = empleado.getSalario();  // El salario por hora
	                salarioMensual = salarioPorHora * horasTrabajadas;  // Calcular el salario mensual
	            } else if (empleado instanceof Limpieza) {
	                // Empleados de limpieza tienen salario basado en días trabajados
	                int diasTrabajados = empleado.getDiasTrabajados();  // Obtener los días trabajados
	                double salarioPorDia = empleado.getSalario();  // El salario por día
	                salarioMensual = salarioPorDia * diasTrabajados;  // Calcular el salario mensual
	            }

	            // Acumular el salario mensual por cargo
	            if (empleado instanceof Gerente) {
	                totalGerentes += salarioMensual;
	            } else if (empleado instanceof Secretario) {
	                totalSecretarios += salarioMensual;
	            } else if (empleado instanceof Asistente) {
	                totalAsistentes += salarioMensual;
	            } else if (empleado instanceof Limpieza) {
	                totalLimpieza += salarioMensual;
	            }
	        }
	        

	        // Crear un modelo para la tabla
	        DefaultTableModel modeloIngresos = new DefaultTableModel();
	        modeloIngresos.addColumn("Cargo");
	        modeloIngresos.addColumn("Ingreso Mensual");

	        // Agregar las filas a la tabla con los ingresos totales por cargo
	        modeloIngresos.addRow(new Object[]{"Gerente", totalGerentes});
	        modeloIngresos.addRow(new Object[]{"Secretario", totalSecretarios});
	        modeloIngresos.addRow(new Object[]{"Asistente", totalAsistentes});
	        modeloIngresos.addRow(new Object[]{"Limpieza", totalLimpieza});

	        // Establecer el modelo de la tabla
	        tablaIngresos.setModel(modeloIngresos);
	    }
	}

	
