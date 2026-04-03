package club;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Interfaces.AltaDeportista;
import Interfaces.AltaEmpleado;
import Interfaces.AltaSocio;
import Interfaces.ConsultaDeportista;
import Interfaces.ConsultaDni;
import Interfaces.ConsultaEmpleado;
import Interfaces.ConsultaSocio;
import Interfaces.IngresosDeportistas;
import Interfaces.IngresosEmpleados;
import Interfaces.IngresosSocio;
import Interfaces.VentanaConsultaSocio;
import Serializador.SerializadorClub;

import javax.swing.JTabbedPane;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.awt.event.ActionEvent;

public class Principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	Club unClub = new Club();  // El objeto Club 


	
	public Principal() {
		
		/*
		  try {
		        unClub = SerializadorClub.cargarClub();  // Intentamos cargar el club desde el archivo XML
		        System.out.println("Club cargado correctamente");
		    } catch (FileNotFoundException e) {
		        unClub = new Club(); // Si el archivo no existe, creamos un nuevo club vacío
		        System.out.println("No se encontró el archivo, creando un nuevo club");
		    }
		*/
		
		  
		  
		   
		   setTitle("Club Social y Deportivo");
	        setSize(400, 300);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        getContentPane().setLayout(null);  
		
		
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 563, 402);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(0, 0, 547, 352);
		contentPane.add(tabbedPane);
		
		JPanel panel = new JPanel();
		tabbedPane.addTab("Socios", null, panel, null);
		
		JButton btnNewButton = new JButton("Agregar");
		btnNewButton.setBounds(145, 61, 215, 40);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Acción para abrir la ventana AgregarSocio
		                AltaSocio agregarSocio = new AltaSocio(unClub);
		                agregarSocio.setVisible(true);  // Hacer visible la nueva ventana
		                
		                
		                
		                /*
		                // Guardar el club en el archivo XML después de agregar el socio
		                try {
		                    SerializadorClub.grabarClub(unClub);  // Guardamos el club con los cambios
		                    System.out.println("Club guardado correctamente");
		                } catch (FileNotFoundException ex) {
		                    ex.printStackTrace();
		                    System.out.println("Error al guardar el club");
		                }*/
		                
		                
		                
		                
		            }
		        });
		panel.setLayout(null);
		
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
		panel.add(btnNewButton);
		
		JLabel lblNewLabel = new JLabel("Socios");
		lblNewLabel.setBounds(203, 11, 157, 32);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
		panel.add(lblNewLabel);
		
		JButton btnNewButton_2 = new JButton("Modificar / eliminar");
		btnNewButton_2.setBounds(145, 112, 215, 40);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				            ConsultaSocio consultarSocio = new ConsultaSocio(unClub);
			                consultarSocio.setVisible(true);  // Hacer visible la nueva ventana
			            }
			        });
		
		
		btnNewButton_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		panel.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Consultar");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

		        VentanaConsultaSocio ventanaConsulta = new VentanaConsultaSocio(unClub);
		        ventanaConsulta.setVisible(true);  // Hacer visible la nueva ventana
			
			}
		});
		btnNewButton_3.setBounds(145, 163, 215, 40);
		btnNewButton_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Ingresos");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				   IngresosSocio ingresosSocio = new IngresosSocio(unClub);
	                ingresosSocio.setVisible(true);  // Hacer visible la nueva ventana
	            }

		});
				
				
		btnNewButton_4.setBounds(145, 214, 215, 38);
		btnNewButton_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		panel.add(btnNewButton_4);
		
		JButton btnNewButton_4_1 = new JButton("Consulta por Dni");
		btnNewButton_4_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				  ConsultaDni consultaDni= new ConsultaDni(unClub);
	                consultaDni.setVisible(true);  // Hacer visible la nueva ventana
	            }
			
		});
		btnNewButton_4_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton_4_1.setBounds(145, 263, 215, 38);
		panel.add(btnNewButton_4_1);
		
		JPanel panel_1 = new JPanel();
		tabbedPane.addTab("Personal", null, panel_1, null);
		panel_1.setLayout(null);
		
		JButton btnNewButton_1 = new JButton("Agregar");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				 AltaEmpleado agregarEmpleado = new AltaEmpleado(unClub);
	                agregarEmpleado.setVisible(true);  // Hacer visible la nueva ventana
				
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton_1.setBounds(146, 83, 189, 37);
		panel_1.add(btnNewButton_1);
		
		JLabel lblNewLabel_2 = new JLabel("Personal");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_2.setBounds(187, 22, 178, 37);
		panel_1.add(lblNewLabel_2);
		
		JButton btnNewButton_1_1 = new JButton("Consultar/ Modificar/eliminar");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				  ConsultaEmpleado consultaEmpleado = new ConsultaEmpleado(unClub);
			        consultaEmpleado.setVisible(true);  // Hacer visible la nueva ventana
				
			}
		});
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton_1_1.setBounds(146, 145, 203, 49);
		panel_1.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_2 = new JButton("Salarios");
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				IngresosEmpleados ventanaIngresos = new IngresosEmpleados(unClub);
                ventanaIngresos.setVisible(true);  // Hacer visible la ventana de ingresos
                
			}
		});
		btnNewButton_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton_1_2.setBounds(146, 205, 189, 37);
		panel_1.add(btnNewButton_1_2);
		
		JPanel panel_2 = new JPanel();
		tabbedPane.addTab("Deportistas", null, panel_2, null);
		panel_2.setLayout(null);
		
		JLabel lblNewLabel_3 = new JLabel("Deportistas");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_3.setBounds(182, 11, 186, 31);
		panel_2.add(lblNewLabel_3);
		
		JButton btnNewButton_6_1 = new JButton("Consultar/Modificar y Eliminar");
		btnNewButton_6_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
                ConsultaDeportista consultadeportista= new ConsultaDeportista(unClub);
                consultadeportista.setVisible(true);  // Hacer visible la nueva ventana
			}
		});
		btnNewButton_6_1.setBounds(159, 148, 177, 44);
		panel_2.add(btnNewButton_6_1);
		
		JButton btnNewButton_7_1 = new JButton("Ingresos");
		btnNewButton_7_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				IngresosDeportistas ingresosdeportistas= new IngresosDeportistas(unClub);
                ingresosdeportistas.setVisible(true);  // Hacer visible la nueva ventana
			}
		});
		btnNewButton_7_1.setBounds(159, 221, 177, 37);
		panel_2.add(btnNewButton_7_1);
		
		JButton btnNewButton_6_1_1 = new JButton("Agregar");
		btnNewButton_6_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				AltaDeportista altaDeportista = new AltaDeportista(unClub);
		        altaDeportista.setVisible(true);  // Hacer visible la nueva ventana
			
			}
		});
		btnNewButton_6_1_1.setBounds(159, 73, 177, 44);
		panel_2.add(btnNewButton_6_1_1);
		
		JPanel panel_3 = new JPanel();
		tabbedPane.addTab("Exportar/Importar", null, panel_3, null);
		panel_3.setLayout(null);
		
		JButton btnNewButton_5 = new JButton("Importar");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				try {
					 Club cargado = SerializadorClub.cargarClub();
					
				
				if(cargado != null) {
					JOptionPane.showMessageDialog(null,"Se exportaron los datos satisfactoriamente");
					unClub = cargado;
				}
				
				else
				{
					JOptionPane.showMessageDialog(null, "El archivo guardado esta vacio");
				}
				}
				catch(FileNotFoundException ex) {
					
					JOptionPane.showMessageDialog(null, "NO hay archivo guardado o no se puede acceder");
				}
				
				
			}
		});
	
		btnNewButton_5.setBounds(229, 93, 89, 23);
		panel_3.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Exportar");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 
				
				try {
					SerializadorClub.grabarClub(unClub);
					JOptionPane.showMessageDialog(null,"Se exportaron los datos satisfactoriamente");
				}
				catch(FileNotFoundException ex)
				{
					JOptionPane.showMessageDialog(null, "El archivo guardado no se pudo abrir o crear");
				}
			}
		});
		btnNewButton_6.setBounds(229, 161, 89, 23);
		panel_3.add(btnNewButton_6);
		
	
	}
}
