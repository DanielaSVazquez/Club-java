package Interfaces;



import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.border.EtchedBorder;
import javax.swing.table.DefaultTableModel;

import Modelo.Socio;
import club.Club;

import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class ConsultaSocio extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tablaSocios;
	

	 private Club aGrabar;  // Declaramos el objeto aGrabar como una instancia de Club

	
	public ConsultaSocio(Club club) {
		
		this.aGrabar = club;
		
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
				
				cargarTabla();
				
				}

		});
		
		
		 setTitle("Consulta Socios");
	     setBounds(100, 100, 620, 409);
	     setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
	     //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 540, 384);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Consulta Socios");
		lblNewLabel.setFont(new Font("Arial Black", Font.BOLD, 20));
		lblNewLabel.setBounds(142, 11, 198, 29);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(10, 51, 514, 294);
		contentPane.add(panel);
		panel.setLayout(null);
		
		
		tablaSocios = new JTable();
		tablaSocios.setBounds(10, 11, 385, 257);
		panel.add(tablaSocios);
		
		
		
		    JScrollPane scrollPane = new JScrollPane(tablaSocios);
	        scrollPane.setBounds(10, 11, 484, 212);  // Ajusta el tamaño del JScrollPane
	        panel.add(scrollPane);  // Agregar el JScrollPane al panel
	        
	        JButton btnNewButton = new JButton("Eliminar");
	        btnNewButton.setBounds(340, 229, 89, 39);
	        panel.add(btnNewButton);
	        
	        JButton btnNewButton_1 = new JButton("Modificar");
	        btnNewButton_1.setBounds(97, 229, 89, 39);
	        panel.add(btnNewButton_1);
	        btnNewButton_1.addActionListener(new ActionListener() {
	        
	        	 public void actionPerformed(ActionEvent e) {
	        	        // Obtener la fila seleccionada en la tabla
	        	        int filaSeleccionada = tablaSocios.getSelectedRow();

	        	        if (filaSeleccionada != -1) {  // Verificamos si se seleccionó una fila
	        	            // Obtener el socio a modificar
	        	            Socio socioModificado = aGrabar.getSocios().get(filaSeleccionada);

	        	            // Modificar los datos directamente en el objeto socio
	        	            String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre", socioModificado.getNombre());
	        	            if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
	        	                socioModificado.setNombre(nuevoNombre);
	        	            }

	        	            String nuevoApellido = JOptionPane.showInputDialog("Ingrese el nuevo apellido", socioModificado.getApellido());
	        	            if (nuevoApellido != null && !nuevoApellido.trim().isEmpty()) {
	        	                socioModificado.setApellido(nuevoApellido);
	        	            }

	        	            String nuevoDni = JOptionPane.showInputDialog("Ingrese el nuevo DNI", socioModificado.getDni());
	        	            if (nuevoDni != null && !nuevoDni.trim().isEmpty()) {
	        	                socioModificado.setDni(nuevoDni);
	        	            }
	        	            
	        	            
	        	            
	        	            // Modificar la cuota
	        	            String nuevaCuotaStr = JOptionPane.showInputDialog("Ingrese la nueva cuota", socioModificado.getCuotaSocial());
	        	            if (nuevaCuotaStr != null && !nuevaCuotaStr.trim().isEmpty()) {
	        	                try {
	        	                    // Intentamos convertir la cuota a un número
	        	                    double nuevaCuota = Double.parseDouble(nuevaCuotaStr);
	        	                    socioModificado.setCuotaSocial(nuevaCuota);  // Actualizamos la cuota
	        	                } catch (NumberFormatException ex) {
	        	                    // Si no se puede convertir a número, mostramos un error
	        	                    JOptionPane.showMessageDialog(null, "La cuota debe ser un número válido.");
	        	                }
	        	            }
	        	            
	        	            
	        	            
	        	            
	        	            
	        	            
	        	            
	        	            
	        	            

	        	            // Recargar la tabla para reflejar los cambios
	        	            cargarTabla();

	        	            // Mostrar un mensaje de confirmación
	        	            JOptionPane.showMessageDialog(null, "Socio modificado correctamente.");
	        	        } else {
	        	            // Si no se ha seleccionado ninguna fila
	        	            JOptionPane.showMessageDialog(null, "Por favor, selecciona un socio para modificar.");
	        	        }
	
        }
    });
	        btnNewButton.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		
	        		 int filaSeleccionada = tablaSocios.getSelectedRow();  // Obtenemos la fila seleccionada

	                    if (filaSeleccionada != -1) {  // Verificamos si se seleccionó una fila
	                        int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que deseas eliminar este socio?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

	                        if (confirmacion == JOptionPane.YES_OPTION) {
	                            // Obtener el socio de la lista utilizando la fila seleccionada
	                            aGrabar.getSocios().remove(filaSeleccionada);

	                            // Recargar la tabla para reflejar la eliminación
	                            cargarTabla();

	                            // Mostrar un mensaje de confirmación
	                            JOptionPane.showMessageDialog(null, "Socio eliminado correctamente.");
	                        }
	                    } else {
	                        // Si no se ha seleccionado ninguna fila
	                        JOptionPane.showMessageDialog(null, "Por favor, selecciona un socio para eliminar.");
	                    } }
	                });
	        
	}


   protected void actualizarDatos() {
	// Recorrer todas las filas de la tabla
       for (int i = 0; i < tablaSocios.getRowCount(); i++) {
           String nombre = (String) tablaSocios.getValueAt(i, 0);  // Obtener el nuevo nombre
           String apellido = (String) tablaSocios.getValueAt(i, 1);  // Obtener el nuevo apellido
           String dni = (String) tablaSocios.getValueAt(i, 2);  // Obtener el nuevo DNI

           // Actualizar los datos en el objeto Socio correspondiente
           Socio socio = aGrabar.getSocios().get(i);
           socio.setNombre(nombre);
           socio.setApellido(apellido);
           socio.setDni(dni);
       }
   }
		
	
     @SuppressWarnings("serial")
     public void cargarTabla() {
    	 
    // Primero obtenemos la lista de socios del club
	    List<Socio> socios = aGrabar.getSocios();
	   
	  
	   //Hacemos que la tabla no sea editable
			DefaultTableModel modeloTabla = new DefaultTableModel() {
	   
				@Override
				public boolean isCellEditable(int row, int column) {
					return true;
				}
			
			};
					
			//ponemos titulos a las columnas
			String titulos[] = {"Nombre", "Apellido", "Dni" , "Cuota"};
			modeloTabla.setColumnIdentifiers(titulos);		
			
			
			
			 // Agregamos las filas (socios) al modelo de la tabla
		    for (Socio socio : socios) {
		        String[] fila = {socio.getNombre(), socio.getApellido(), socio.getDni(),  String.valueOf(socio.getCuotaSocial())};
		        modeloTabla.addRow(fila);
		    }
	
		    // Establecemos el modelo de la tabla con los datos cargados
			  tablaSocios.setModel(modeloTabla);
			
		}
   }