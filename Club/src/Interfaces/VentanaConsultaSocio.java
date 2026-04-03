package Interfaces;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

//import javax.swing.AbstractButton;
//import javax.swing.AbstractButton;
import javax.swing.JButton;

//import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import javax.swing.table.DefaultTableModel;

import Modelo.Socio;
import club.Club;




 @SuppressWarnings("serial")
public class VentanaConsultaSocio extends JFrame {
	 
    private Club club;  // Referencia al objeto Club
    private JTable tablaSocios;
	

    public VentanaConsultaSocio(Club club) {
        this.club = club;  // Recibir el club en el constructor

        setTitle("Consulta de Socios");
        setSize(600, 400);  // Establecer tamaño de la ventana
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
    

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);  // O usar un layout más adecuado como BorderLayout, etc.
        setContentPane(contentPane);

        // Título
        JLabel lblTitulo = new JLabel("Consulta de Socios");
        lblTitulo.setBounds(200, 20, 200, 30);
        contentPane.add(lblTitulo);

        // Crear la tabla
        tablaSocios = new JTable();
        tablaSocios.setBounds(10, 60, 560, 200);
        JScrollPane scrollPane = new JScrollPane(tablaSocios);
        scrollPane.setBounds(10, 60, 560, 200);
        contentPane.add(scrollPane);

        // Botón para ver el estado del socio
        JButton btnVerEstado = new JButton("Ver Estado");
        btnVerEstado.setBounds(106, 280, 120, 30);
        contentPane.add(btnVerEstado);
     
     // Botón para adelantar un mes
        JButton btnAdelantarMes = new JButton("Adelantar Mes");
        btnAdelantarMes.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		
        		
        	    // Llamar al método que adelanta el mes para todos los socios
                adelantarMesATodos();
        		
        		
        		
        		
        		
        		
        		
        	
        		/*int filaSeleccionada = tablaSocios.getSelectedRow();

                if (filaSeleccionada != -1) {
                    Socio socioSeleccionado = club.getSocios().get(filaSeleccionada);
                    
                    // Adelantar un mes para el socio seleccionado
                    socioSeleccionado.adelantarMes();
                    
                    // Actualizar la tabla para reflejar los cambios
                    cargarTabla();
                } else {
                    JOptionPane.showMessageDialog(null, "Por favor, selecciona un socio.");
                }*/
        	}
        });
        btnAdelantarMes.setBounds(305, 280, 120, 30);
        contentPane.add(btnAdelantarMes);

        
        
        // Cargar los datos en la tabla
        cargarTabla();

        // Acción cuando se hace clic en "Ver Estado"
        btnVerEstado.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Obtener el socio seleccionado
                int filaSeleccionada = tablaSocios.getSelectedRow();

                if (filaSeleccionada != -1) {
                    Socio socioSeleccionado = club.getSocios().get(filaSeleccionada);
                    mostrarEstadoSocio(socioSeleccionado);  // Mostrar el estado del socio
                } else {
                    JOptionPane.showMessageDialog(null, "Por favor, selecciona un socio.");
                }
            }
        
        });
    
    }
    
   

    // Método para cargar la lista de socios en la tabla
    private void cargarTabla() {
        List<Socio> socios = club.getSocios();
        DefaultTableModel modeloTabla = new DefaultTableModel();

        // Definir los títulos de las columnas
        String[] titulos = {"Nombre", "Apellido", "DNI", "Cuota Social", "Meses de Deuda", "Suspendido"};
        modeloTabla.setColumnIdentifiers(titulos);
        
        
        // Agregar los socios a la tabla
        for (Socio socio : socios) {
            String[] fila = {
                socio.getNombre(),
                socio.getApellido(),
                socio.getDni(),
                String.valueOf(socio.getCuotaSocial()), // Mostrar la cuota social
                String.valueOf(socio.getMesesDeuda()), // Mostrar los meses de deuda
                socio.isSuspendido() ? "Sí" : "No"  // Mostrar si está suspendido
            };
            modeloTabla.addRow(fila);
        
        }
        


        tablaSocios.setModel(modeloTabla);
    }

    
    
    // Método para adelantar el mes de todos los socios
    private void adelantarMesATodos() {
        // Recorre todos los socios y avanza el mes para cada uno
        for (Socio socio : club.getSocios()) {
            socio.adelantarMes();  // Llamar al método adelantarMes de cada socio
        }

        // Actualizar la tabla para reflejar los cambios
        cargarTabla();

        // Mostrar un mensaje de confirmación
        JOptionPane.showMessageDialog(null, "Mes adelantado para todos los socios.");
    }
    
    
    
    
    // Método para mostrar el estado del socio seleccionado
    private void mostrarEstadoSocio(Socio socio) {
        String estado = "Estado del socio: \n";
        estado += "Nombre: " + socio.getNombre() + " " + socio.getApellido() + "\n";
        estado += "DNI: " + socio.getDni() + "\n";
        estado += "Cuota Social: " + socio.getCuotaSocial() + "\n";  // Mostrar la cuota social

        
        
        // Si el socio está suspendido
        if (socio.isSuspendido()) {
            // Mostrar el mensaje diciendo que está suspendido y debe reincorporarse
            estado += "El socio está suspendido. Debe reincorporarse y pagar la deuda.\n";
           
            double deudaTotal = socio.calcularDeudaTotal(); // Calcular la deuda total
            estado += "Deuda total para reincorporarse: " + deudaTotal + " $.\n";  // Aquí se calcula el monto total de deuda
           // estado += "Deuda total para reincorporarse: " + socio.calcularIngresoEsperado() + " €.\n";  // Aquí se calcula el monto total de deuda

            // Preguntar al usuario si desea reincorporarse
            int opcionReincorporarse = JOptionPane.showConfirmDialog(
                null,
                estado + "¿Desea reincorporarse y pagar la deuda?",
                "Reincorporarse",
                JOptionPane.YES_NO_OPTION
            );

            if (opcionReincorporarse == JOptionPane.YES_OPTION) {
                // Si el usuario acepta reincorporarse, se llama al método reincorporarse()
                socio.reincorporarse();
                JOptionPane.showMessageDialog(null, "El socio ha sido reincorporado y la deuda saldada.");

                // Cambiar el estado de suspendido a activo
                socio.setSuspendido(false); // Actualizar el estado del socio a activo
                socio.setMesesDeuda(0);  // Actualizamos los meses de deuda a 0, ya que ha saldado la deuda

                // Actualizar la tabla
                cargarTabla();
            }
        } 
        
        
        
 else {
            // Si el socio no está suspendido, mostrar la deuda si es que la tiene
            if (socio.getMesesDeuda() > 0) {
                estado += "Deuda: " + socio.getMesesDeuda() + " mes(es) de deuda.\n";
                estado += "¿Desea pagar la cuota?";

                // Mostrar la opción de pagar la cuota
                int opcionPagar = JOptionPane.showConfirmDialog(
                    null, estado, "Estado del Socio", JOptionPane.YES_NO_OPTION
                );

                if (opcionPagar == JOptionPane.YES_OPTION) {
                    // Si el usuario elige pagar, llamar al método para pagar la cuota
                    socio.pagarCuota();
                    JOptionPane.showMessageDialog(null, "La deuda ha sido saldada.");

                    // Actualizar la tabla
                    cargarTabla();
                }
            } else {
                estado += "Este socio está al día con sus pagos.";
                JOptionPane.showMessageDialog(null, estado, "Estado del Socio", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }}
 

