package Interfaces;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

import javax.swing.JButton;
import javax.swing.JComboBox;

//import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import Modelo.Asistente;
import Modelo.Empleado;
import Modelo.Gerente;
import Modelo.Limpieza;
import Modelo.Secretario;
import Serializador.SerializadorClub;
import club.Club;


public class AltaEmpleado extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	 private Club club; 
	    
	
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtDni;
    private JTextField txtHoras;
    private JTextField txtDias;
    private JComboBox<String> cmbCargo;
    private JButton btnCalcular;
    private JLabel lblResultado;
    private JLabel lblNewLabel_5;
    private JTextField txtSalario;
    
  
  
	public AltaEmpleado(Club club) {
		
		
		 setTitle("Agregar Empleado");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

	
	
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 633, 436);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nombre:");
		lblNewLabel.setBounds(86, 25, 68, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Apellido:");
		lblNewLabel_1.setBounds(86, 59, 68, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Dni:");
		lblNewLabel_2.setBounds(86, 91, 68, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Horas trabajados:");
		lblNewLabel_3.setBounds(86, 165, 125, 14);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Salario :");
		lblNewLabel_4.setBounds(86, 239, 110, 14);
		contentPane.add(lblNewLabel_4);
		
		
		
		
		
		lblNewLabel_5 = new JLabel("Dias");
		lblNewLabel_5.setBounds(86, 201, 46, 14);
		contentPane.add(lblNewLabel_5);
		
		
		
		  // Campo de horas
        txtHoras = new JTextField();
        txtHoras.setBounds(188, 162, 249, 20);
        contentPane.add(txtHoras);
        txtHoras.setColumns(10);
        
        
        
        // Campo de días (solo para "Limpieza")
        txtDias = new JTextField();
        txtDias.setBounds(188, 198, 249, 20);  // Usar el mismo campo para horas o días, dependiendo del cargo
        contentPane.add(txtDias);
        txtDias.setColumns(10);
        txtDias.setVisible(false);  // Inicia como invisible
        
        
		 // Crear combo box para seleccionar el cargo
        JLabel lblCargo = new JLabel("Cargo:");
        lblCargo.setBounds(86, 117, 74, 25);
        getContentPane().add(lblCargo);
        cmbCargo = new JComboBox<>(new String[]{"Gerente", "Asistente", "Secretario", "Limpieza"});
        cmbCargo.setBounds(174, 117, 200, 25);
        getContentPane().add(cmbCargo);
        
        
        
        // Mostrar el campo correcto dependiendo del cargo
        cmbCargo.addActionListener(new ActionListener() {
          
            public void actionPerformed(ActionEvent e) {
                String cargo = (String) cmbCargo.getSelectedItem();
                if (cargo.equals("Limpieza")) {
                    txtHoras.setVisible(false);  // Oculta el campo de horas
                    txtDias.setVisible(true);// Muestra el campo de días
                    txtSalario.setEditable(true);  // Esto permite que el usuario ingrese el salario manualmente
                    // Establecer salario fijo para Limpieza
                   // txtSalario.setText("1500");
                 

                } else {
                    txtHoras.setVisible(true);   // Muestra el campo de horas
                    txtDias.setVisible(false);   // Oculta el campo de días
                    txtSalario.setEditable(true);  // Esto permite que el usuario ingrese el salario manualmente
                }
                
           
                
                /* Establecer salario fijo según el cargo
                switch (cargo) {
                    case "Gerente":
                        txtSalario.setText("500");
                        break;
                    case "Asistente":
                        txtSalario.setText("300");
                        break;
                    case "Secretario":
                        txtSalario.setText("250");
                        break;
                }*/
            }
        });
       
        
        txtNombre = new JTextField();
        txtNombre.setBounds(174, 22, 263, 20);
        contentPane.add(txtNombre);
        txtNombre.setColumns(10);
        
        txtApellido = new JTextField();
        txtApellido.setBounds(174, 56, 264, 20);
        contentPane.add(txtApellido);
        txtApellido.setColumns(10);
        
        txtDni = new JTextField();
        txtDni.setBounds(174, 88, 263, 20);
        contentPane.add(txtDni);
        txtDni.setColumns(10);
        
        
     // Botón para calcular el salario
        btnCalcular = new JButton("Calcular Salario");
        btnCalcular.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        	  // Obtener los valores ingresados
                     String nombre = txtNombre.getText();
                     String apellido = txtApellido.getText();
                     String dni = txtDni.getText();
                    // double salario = Double.parseDouble(txtSalario.getText());
                     double salario = 0;
                     
                     
                     try {
                         salario = Double.parseDouble(txtSalario.getText());  // Obtener el salario ingresado por el usuario
                     } catch (NumberFormatException ex) {
                         JOptionPane.showMessageDialog(btnCalcular, "El salario debe ser un número válido", "ERROR", JOptionPane.ERROR_MESSAGE);
                         return;
                     }
                     
                     
                     
                     int horas = 0; // Por defecto es 0
                     int diasTrabajados = 0; // Por defecto es 0

                     
        
                     // Crear el objeto empleado dependiendo del cargo seleccionado
                     Empleado empleado = null;
                     String cargo = (String) cmbCargo.getSelectedItem();
                     
    
                     switch (cargo) {
                     case "Gerente":
                         horas = Integer.parseInt(txtHoras.getText());
                         empleado = new Gerente(nombre, apellido, dni, horas, 0, salario);
                         break;
                     case "Asistente":
                         horas = Integer.parseInt(txtHoras.getText());
                         empleado = new Asistente(nombre, apellido, dni, horas, 0, salario);
                         break;
                     case "Secretario":
                         horas = Integer.parseInt(txtHoras.getText());
                         empleado = new Secretario(nombre, apellido, dni, horas, 0, salario);
                         break;
                     case "Limpieza":
                         diasTrabajados = Integer.parseInt(txtDias.getText());
                         empleado = new Limpieza(nombre, apellido, dni, 0, diasTrabajados, salario);  // 0 horas para Limpieza
                         break;
                 }

                 // Calcular el salario y mostrarlo
                 if (empleado != null) {
                     lblResultado.setText("Salario: " + empleado.calcularSalario());
                 }
             }
             	
        }); 
                    
        btnCalcular.setBounds(196, 277, 200, 30);
        getContentPane().add(btnCalcular);

        // Etiqueta para mostrar el resultado
        lblResultado = new JLabel("Salario: ");
        lblResultado.setBounds(86, 318, 350, 25);
        getContentPane().add(lblResultado);
        
        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		  // Obtener los datos ingresados por el usuario
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                String dni = txtDni.getText();
             
                int horasTrabajadas = 0;  // Por defecto es 0
                int diasTrabajados = 0;   // Por defecto es 0
                double salario = Double.parseDouble(txtSalario.getText());

                
              
             // Verificar si algún campo está vacío
				if ((nombre).isEmpty() || (apellido).isEmpty() || (dni).isEmpty() ) {
			          JOptionPane.showMessageDialog(btnAgregar, "Falta completar todos los campos", "ERROR", JOptionPane.ERROR_MESSAGE);
			           return; // Salimos del método si hay campos vacíos
			        }
                
                
                
                
                
                // Validar que todos los campos estén completos
                if (nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty()) {
                    JOptionPane.showMessageDialog(btnAgregar, "Falta completar los campos 'Nombre', 'Apellido' o 'DNI'", "ERROR", JOptionPane.ERROR_MESSAGE);
                    return; // Detener la ejecución si faltan datos
                }
                
                // Verificar que el salario tenga un valor
                try {
                    salario = Double.parseDouble(txtSalario.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(btnAgregar, "El salario debe ser un número válido", "ERROR", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                
                
                
                
                
           
                
                
                
                
                
                
                
                // Crear el objeto empleado dependiendo del cargo seleccionado
                Empleado empleado = null;
                String cargo = (String) cmbCargo.getSelectedItem();  // Suponiendo que cmbCargo es el JComboBox de cargos

                switch (cargo) {
                case "Gerente":
                    horasTrabajadas = Integer.parseInt(txtHoras.getText());  // Solo si es Gerente, Asistente o Secretario
                    empleado = new Gerente(nombre, apellido, dni, horasTrabajadas, 0, salario);  // 0 días trabajados para Gerente
                    break;
                case "Asistente":
                    horasTrabajadas = Integer.parseInt(txtHoras.getText());  // Solo si es Gerente, Asistente o Secretario
                    empleado = new Asistente(nombre, apellido, dni, horasTrabajadas, 0, salario);  // 0 días trabajados para Asistente
                    break;
                case "Secretario":
                    horasTrabajadas = Integer.parseInt(txtHoras.getText());  // Solo si es Gerente, Asistente o Secretario
                    empleado = new Secretario(nombre, apellido, dni, horasTrabajadas, 0, salario);  // 0 días trabajados para Secretario
                    break;
                case "Limpieza":
                    diasTrabajados = Integer.parseInt(txtDias.getText());  // Para Limpieza se usan días trabajados
                    empleado = new Limpieza(nombre, apellido, dni, 0 , diasTrabajados, salario);  // 0 horas trabajadas para Limpieza
                    break;
                
                
                }

                // Verificar que se ha creado un empleado
                if (empleado != null) {
                    // Agregar el empleado al club
                    club.agregarEmpleado(empleado);  // Asegúrate de tener un método en el club para agregar empleados

                
                    // Verificar si los campos de nombre, apellido, y dni están vacíos
                    if (nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty()) {
                        JOptionPane.showMessageDialog(btnAgregar, "Falta completar todos los campos obligatorios", "ERROR", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                 // Validar los campos según el cargo seleccionado
                    if (cargo.equals("Limpieza") && txtDias.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(btnAgregar, "Falta completar el campo 'Días trabajados' para el cargo de Limpieza", "ERROR", JOptionPane.ERROR_MESSAGE);
                        return;
                    } else if (!cargo.equals("Limpieza") && txtHoras.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(btnAgregar, "Falta completar el campo 'Horas trabajadas' para el cargo seleccionado", "ERROR", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Si es un cargo distinto a "Limpieza", obtener las horas trabajadas
                    if (!cargo.equals("Limpieza")) {
                        horasTrabajadas = Integer.parseInt(txtHoras.getText());
                    } else {
                        diasTrabajados = Integer.parseInt(txtDias.getText());
                    }

     

                    // Guardar el club con los nuevos empleados en el archivo XML
                    try {
                        SerializadorClub.grabarClub(club);  // Serializa el objeto Club con los empleados agregados
                        JOptionPane.showMessageDialog(null, "El empleado fue agregado correctamente");
                    } catch (FileNotFoundException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Error al guardar el empleado", "ERROR", JOptionPane.ERROR_MESSAGE);
                    }

                // Limpiar los campos de texto después de agregar el empleado
                    txtNombre.setText("");
                    txtApellido.setText("");
                    txtDni.setText("");
                    txtHoras.setText("");
                    txtDias.setText("");
                    txtSalario.setText("");
                    
             
                }
            }
        });
      
   
        btnAgregar.setBounds(307, 355, 89, 31);
        contentPane.add(btnAgregar);
	   
        JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtNombre.setText("");
				txtApellido.setText("");
				txtDni.setText("");
			    txtHoras.setText("");
			    txtDias.setText("");
                txtSalario.setText("");
                   
		
			}
		});
		
		btnLimpiar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnLimpiar.setBounds(158, 359, 89, 31);
		contentPane.add(btnLimpiar);
		
		txtSalario = new JTextField();
		txtSalario.setBounds(186, 236, 251, 20);
		txtSalario.setEditable(false);
		contentPane.add(txtSalario);
		txtSalario.setColumns(10);
		
		
	}
        
   
    public Club getClub() {
		return club;
	}

	public void setClub(Club club) {
		this.club = club;
	}
}
