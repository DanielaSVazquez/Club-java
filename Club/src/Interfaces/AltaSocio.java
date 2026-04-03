package Interfaces;


import javax.swing.JFrame;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Modelo.Socio;
import Serializador.SerializadorClub;
import club.Club;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
//import java.awt.event.WindowAdapter;
//import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
//import java.io.FileNotFoundException;
import java.awt.event.ActionEvent;


public class AltaSocio extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtDni;
	
	
	 private Club club; 
    
	public AltaSocio(Club club) {
		

		   this.club = club;
		   
		   

	
		
		   
		   setTitle("Agregar Socio");
	        setSize(400, 300);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        getContentPane().setLayout(null);  
		   
		   
	     setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
	    setBounds(100, 100, 597, 402);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Agregar Socio");
		lblNewLabel.setFont(new Font("Lucida Sans", Font.BOLD, 18));
		lblNewLabel.setBounds(210, 11, 139, 35);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(102, 94, 68, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Apellido:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(102, 132, 68, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Dni:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(102, 169, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(167, 93, 241, 20);
		contentPane.add(txtNombre);
		txtNombre.setColumns(10);
		
		txtApellido = new JTextField();
		txtApellido.setBounds(167, 131, 241, 20);
		contentPane.add(txtApellido);
		txtApellido.setColumns(10);
		
		txtDni = new JTextField();
		txtDni.setBounds(167, 168, 241, 20);
		contentPane.add(txtDni);
		txtDni.setColumns(10);
		
		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			 @Override
			public void actionPerformed(ActionEvent e) {
				 String nombre = txtNombre.getText();
				 String apellido = txtApellido.getText();
				 String dni = txtDni.getText();
				
			
//	         // Verificar si algún campo está vacío
	    				if ((nombre).isEmpty() || (apellido).isEmpty() || (dni).isEmpty() ) {
	    			          JOptionPane.showMessageDialog(btnAgregar, "Falta completar todos los campos", "ERROR", JOptionPane.ERROR_MESSAGE);
	    			           return; // Salimos del método si hay campos vacíos
	    			        }
	    				
			   // Crear un nuevo socio
			   Socio nuevoSocio = new Socio(nombre, apellido, dni, getOpacity(), rootPaneCheckingEnabled, rootPaneCheckingEnabled); 

	                
					// Agregar el socio al club
	                club.agregarSocio(nuevoSocio);
				 
			 
	    				
			 // Guardar el club con los nuevos socios en el archivo XML
             try {
                SerializadorClub.grabarClub(club); // Serializa el objeto Club con el socio agregado
                 JOptionPane.showMessageDialog(null, "El socio fue agregado correctamente");
             } catch (FileNotFoundException ex) {
                 ex.printStackTrace();
                 JOptionPane.showMessageDialog(null, "Error al guardar el socio", "ERROR", JOptionPane.ERROR_MESSAGE);
             }

             // Limpiar los campos
             txtNombre.setText("");
             txtApellido.setText("");
             txtDni.setText("");
         
			 
             
             // Aquí es donde debes actualizar la tabla
             // Esto se puede hacer mediante el paso del objeto Club a la ventana de consulta
             ConsultaSocio consulta = new ConsultaSocio(club);
             consulta.cargarTabla();  // Actualizar la tabla
             
             
		}
			 
	
			});
		
		btnAgregar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAgregar.setBounds(284, 296, 89, 35);
		contentPane.add(btnAgregar);
		
		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtNombre.setText("");
				txtApellido.setText("");
				txtDni.setText("");
				
		
			}
		});
		btnLimpiar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnLimpiar.setBounds(101, 296, 89, 35);
		contentPane.add(btnLimpiar);
	}

	public Club getClub() {
		return club;
	}

	public void setClub(Club club) {
		this.club = club;
	}


}
