package Interfaces;

//import java.awt.Font;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

//import javax.swing.JButton;

//import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
//import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.table.DefaultTableModel;

import Modelo.Socio;
import club.Club;

public class IngresosSocio extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tablaSocios;
    private Club aGrabar;  // Objeto Club

	
public IngresosSocio(Club club) {
		
		this.aGrabar = club;
		
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
				
				cargarTabla();
				
				}

		});
		
		 setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 540, 384);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Ingresos Socios");
		//lblNewLabel.setFont(new Font("Arial Black", Font.BOLD, 20));
		lblNewLabel.setBounds(142, 11, 198, 29);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(10, 51, 504, 279);
		contentPane.add(panel);
		panel.setLayout(null);
		
	
		 tablaSocios = new JTable();
		tablaSocios.setBounds(10, 11, 385, 257);
		panel.add(tablaSocios);
		JScrollPane scrollPane = new JScrollPane(tablaSocios);
	        scrollPane.setBounds(10, 11, 385, 257);  // Ajusta el tamaño del JScrollPane
	        panel.add(scrollPane);  // Agregar el JScrollPane al panel
	        
}

	        /**
	         * Método para cargar los socios en la tabla, incluyendo los ingresos mensuales esperados
	         */
	        public void cargarTabla() {
	        	
	            // Crear el modelo de la tabla
	            DefaultTableModel modeloTabla = new DefaultTableModel() {
	               
					private static final long serialVersionUID = 1L;

					@Override
	                public boolean isCellEditable(int row, int column) {
	                    return false; // Hacer que las celdas no sean editables
	                }
	            };

	            // Títulos de las columnas
	            String[] titulos = {"Nombre", "Apellido", "DNI", "Ingreso Mensual Esperado"};
	            modeloTabla.setColumnIdentifiers(titulos);

	            // Obtener la lista de socios y agregar cada uno a la tabla
	            List<Socio> socios = aGrabar.getSocios();
	            for (Socio socio : socios) {
	                String[] fila = {
	                        socio.getNombre(),
	                        socio.getApellido(),
	                        socio.getDni(),
	                        String.format("%.2f", socio.calcularIngresoEsperado()) // Formato de dos decimales
	                };
	                modeloTabla.addRow(fila);
	            }

	            // Establecer el modelo a la tabla
	            tablaSocios.setModel(modeloTabla);
	        }

  
	/**
	 * Create the frame.
	 */
	public IngresosSocio() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 651, 409);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
	}

}
