package Interfaces;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.JButton;

//import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import Modelo.Asistente;
import Modelo.Empleado;
import Modelo.Gerente;
import Modelo.Limpieza;
import Modelo.Secretario;
import club.Club;

import java.awt.Font;

public class ConsultaEmpleado extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	 private JTable tablaEmpleados;
	
     private Club aGrabar;  // Declaramos el objeto aGrabar como una instancia de Club

	
	
	  public ConsultaEmpleado(Club club) {
	        this.aGrabar = club;
	    

			addWindowListener(new WindowAdapter() {
				@Override
				public void windowOpened(WindowEvent e) {
					
					cargarTabla();
					
					}

		
			});

	        setTitle("Consulta Empleados");
	        setBounds(100, 100, 600, 400);
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
	        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	        contentPane = new JPanel();
	        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	        setContentPane(contentPane);
	        contentPane.setLayout(null);

	        JLabel lblTitulo = new JLabel("Consulta Empleados");
	        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 15));
	     
	        lblTitulo.setBounds(180, 11, 250, 29);
	        contentPane.add(lblTitulo);

	        JScrollPane scrollPane = new JScrollPane();
	        scrollPane.setBounds(10, 51, 564, 200);
	        contentPane.add(scrollPane);

	        tablaEmpleados = new JTable();
	        scrollPane.setViewportView(tablaEmpleados);

	        JButton btnActualizar = new JButton("Actualizar");
	        btnActualizar.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		
	        		 cargarTabla();  // Recargar la tabla para mostrar los empleados actualizados
	       	
	        	}
	        });
	        btnActualizar.setBounds(10, 270, 120, 30);
	        contentPane.add(btnActualizar);
	        
	        JButton btnEliminar = new JButton("Eliminar");
	        btnEliminar.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		
	        		 int filaSeleccionada = tablaEmpleados.getSelectedRow();  // Obtenemos la fila seleccionada

			            if (filaSeleccionada != -1) {  // Verificamos si se seleccionó una fila
			                int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que deseas eliminar este empleado?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

			              
			                
			                if (confirmacion == JOptionPane.YES_OPTION) {
			                	
			                	 @SuppressWarnings("unused")
								Empleado empleadoAEliminar = aGrabar.getEmpleados().get(filaSeleccionada);
			                	 
			                    // Obtener el socio de la lista utilizando la fila seleccionada
			                    aGrabar.getEmpleados().remove(filaSeleccionada);

			                    // Recargar la tabla para reflejar la eliminación
			                    cargarTabla();

			                    // Mostrar un mensaje de confirmación
			                    JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente.");
			                }
			            } else {
			                // Si no se ha seleccionado ninguna fila
			                JOptionPane.showMessageDialog(null, "Por favor, selecciona un empleado para eliminar.");
			            } }
	        		
	        		
	        	
	        });
	        btnEliminar.setBounds(440, 270, 120, 30);
	        contentPane.add(btnEliminar);
	        
	        JButton btnNewButton_1 = new JButton("Modificar");
	        btnNewButton_1.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		
	        		
	        		 int filaSeleccionada = tablaEmpleados.getSelectedRow();  // Obtenemos la fila seleccionada

	                 if (filaSeleccionada != -1) {  // Verificamos si se seleccionó una fila
	                     // Obtiene el empleado a modificar
	                     Empleado empleadoModificado = aGrabar.getEmpleados().get(filaSeleccionada);

	                     // Modificar los datos directamente en el objeto empleado.
	                     // Asegúrate de tener campos editables o una forma de modificar los datos
	                     String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre", empleadoModificado.getNombre());
	                     if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
	                         empleadoModificado.setNombre(nuevoNombre);
	                     }

	                     // También puedes modificar otros campos, como apellido, dni, etc.
	                     String nuevoApellido = JOptionPane.showInputDialog("Ingrese el nuevo apellido", empleadoModificado.getApellido());
	                     if (nuevoApellido != null && !nuevoApellido.trim().isEmpty()) {
	                         empleadoModificado.setApellido(nuevoApellido);
	                     }
	                     
	                     
	                     
	                     // Modificar el DNI
	                     String nuevoDni = JOptionPane.showInputDialog("Ingrese el nuevo DNI", empleadoModificado.getDni());
	                     if (nuevoDni != null && !nuevoDni.trim().isEmpty()) {
	                         empleadoModificado.setDni(nuevoDni);
	                     }

	                     
	                     
	                     
	                     // **Nuevo código para modificar el salario**:
	                     String nuevoSalario = JOptionPane.showInputDialog("Ingrese el nuevo salario", empleadoModificado.calcularSalario());
	                     if (nuevoSalario != null && !nuevoSalario.trim().isEmpty()) {
	                         try {
	                             double salario = Double.parseDouble(nuevoSalario);
	                             empleadoModificado.setSalarioPorHora(salario);  // Asegúrate de tener un método setSalario en tu clase Empleado
	                         } catch (NumberFormatException ex) {
	                             JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido para el salario.");
	                         }
	                     }
	                   
	                     
	                     
	                     
	                     
	                     
	                     
	                     
	                     
	                     
	             
	                     // Si es un tipo de empleado que tiene horas trabajadas (Gerente, Asistente, Secretario)
	                     if (empleadoModificado instanceof Asistente || empleadoModificado instanceof Gerente || empleadoModificado instanceof Secretario) {
	                         String nuevaHoras = JOptionPane.showInputDialog("Ingrese el número de horas trabajadas", empleadoModificado.getHorasTrabajadas());
	                         if (nuevaHoras != null && !nuevaHoras.trim().isEmpty()) {
	                             try {
	                                 empleadoModificado.setHorasTrabajadas(Integer.parseInt(nuevaHoras));
	                             } catch (NumberFormatException ex) {
	                                 JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido para las horas.");
	                             }
	                         }
	                     }

	                     // Si es un empleado de tipo Limpieza, que tiene días trabajados
	                     if (empleadoModificado instanceof Limpieza) {
	                         String nuevosDias = JOptionPane.showInputDialog("Ingrese el número de días trabajados", empleadoModificado.getDiasTrabajados());
	                         if (nuevosDias != null && !nuevosDias.trim().isEmpty()) {
	                             try {
	                                 empleadoModificado.setDiasTrabajados(Integer.parseInt(nuevosDias));
	                             } catch (NumberFormatException ex) {
	                                 JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido para los días.");
	                             }
	                         }
	                     }

	            
	                     // Recargar la tabla para reflejar los cambios
	                     cargarTabla();

	                     // Mostrar un mensaje de confirmación
	                     JOptionPane.showMessageDialog(null, "Empleado modificado correctamente.");
	                 } else {
	                     JOptionPane.showMessageDialog(null, "Por favor, selecciona un empleado para modificar.");
	                 }
	         
	        		
	        		
	        	}
	        });
	        btnNewButton_1.setBounds(231, 268, 105, 32);
	        contentPane.add(btnNewButton_1);
	  }
	    
		    
		           
		    public void cargarTabla() {
		        List<Empleado> empleados = aGrabar.getEmpleados();  // Obtener todos los empleados del club

		       	   
		       	        
		       	        DefaultTableModel modelo = new DefaultTableModel();
		       	        modelo.addColumn("Nombre");
		       	        modelo.addColumn("Apellido");
		       	        modelo.addColumn("DNI");
		       	        modelo.addColumn("Cargo");
		       	     modelo.addColumn("Horas/Días");
		       	    modelo.addColumn("Salario");

		       	        // Agrupar empleados por cargo
		       	        empleados.sort((e1, e2) -> ((String) e1.getCargo()).compareTo((String) e2.getCargo()));  // Ordenar empleados por cargo

		       	        // Agregar empleados a la tabla
		       	        for (Empleado empleado : empleados) {
		       	        	
		       	
		       	        	Object[] row = {
		       	                 empleado.getNombre(), 
		       	                 empleado.getApellido(), 
		       	                 empleado.getDni(), 
		       	                 empleado.getCargo(),
		       	                 // Mostrar las horas/días según el tipo de empleado
		       	                 empleado instanceof Limpieza ? ((Limpieza) empleado).getDiasTrabajados() : empleado.getHorasTrabajadas(),
		       	                 // Mostrar el salario calculado
		       	                  empleado.calcularSalario()
		       	        	};
		       	        	
		       	       
		       	            modelo.addRow(row);
		       	        }

		       	        tablaEmpleados.setModel(modelo);
		       	    }
		 
		}
			
	
