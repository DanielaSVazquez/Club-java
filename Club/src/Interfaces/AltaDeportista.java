package Interfaces;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import Modelo.Deportista;
import Modelo.DeportistaAmateur;
import Modelo.DeportistaProfesional;
import Modelo.Entrenador;
import Modelo.Socio;
import Serializador.SerializadorClub;
import club.Club;

public class AltaDeportista extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private Club club;

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtDni;
    private JTextField txtSueldo;
    private JTextField txtContrato;
    private JTextField txtFechaVencimiento;

    private JComboBox<String> cmbTipoDeportista;
    private JButton btnAgregar;

    public AltaDeportista(Club club) {
        setTitle("Alta Deportista");
        setSize(645, 408);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Etiquetas
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(86, 25, 80, 14);
        contentPane.add(lblNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(86, 59, 80, 14);
        contentPane.add(lblApellido);

        JLabel lblDni = new JLabel("DNI:");
        lblDni.setBounds(86, 91, 80, 14);
        contentPane.add(lblDni);

        JLabel lblTipoDeportista = new JLabel("Tipo de Deportista:");
        lblTipoDeportista.setBounds(86, 141, 120, 14);
        contentPane.add(lblTipoDeportista);

        JLabel lblSueldo = new JLabel("Sueldo/Cláusula:");
        lblSueldo.setBounds(86, 187, 120, 14);
        contentPane.add(lblSueldo);

        JLabel lblContrato = new JLabel("Contrato:");
        lblContrato.setBounds(86, 219, 120, 14);
        contentPane.add(lblContrato);

        JLabel lblFechaVencimiento = new JLabel("Fecha Vencimiento:");
        lblFechaVencimiento.setBounds(86, 251, 120, 14);
        contentPane.add(lblFechaVencimiento);

        // Campos de texto
        txtNombre = new JTextField();
        txtNombre.setBounds(226, 22, 200, 20);
        contentPane.add(txtNombre);
        txtNombre.setColumns(10);

        txtApellido = new JTextField();
        txtApellido.setBounds(226, 56, 200, 20);
        contentPane.add(txtApellido);
        txtApellido.setColumns(10);

        txtDni = new JTextField();
        txtDni.setBounds(226, 88, 200, 20);
        contentPane.add(txtDni);
        txtDni.setColumns(10);

        // Campo tipo de deportista
        cmbTipoDeportista = new JComboBox<>(new String[]{"Amateur", "Profesional", "Personal Técnico"});
        cmbTipoDeportista.setBounds(226, 138, 200, 20);
        contentPane.add(cmbTipoDeportista);

        // Campos para sueldo, contrato y fecha de vencimiento
        txtSueldo = new JTextField();
        txtSueldo.setBounds(226, 184, 200, 20);
        contentPane.add(txtSueldo);
        txtSueldo.setColumns(10);
        txtSueldo.setEditable(false); // No editable, ya que el sueldo de los amateurs no se debe calcular aquí

        txtContrato = new JTextField();
        txtContrato.setBounds(226, 216, 200, 20);
        contentPane.add(txtContrato);
        txtContrato.setColumns(10);
        txtContrato.setEditable(false);

        txtFechaVencimiento = new JTextField();
        txtFechaVencimiento.setBounds(226, 248, 200, 20);
        contentPane.add(txtFechaVencimiento);
        txtFechaVencimiento.setColumns(10);
        txtFechaVencimiento.setEditable(false);

        // Acción al seleccionar el tipo de deportista
        cmbTipoDeportista.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String tipoDeportista = (String) cmbTipoDeportista.getSelectedItem();
                if (tipoDeportista.equals("Amateur")) {
                    
                  	 // Hacer invisibles los JLabels asociados
                       lblSueldo.setVisible(false);
                       lblContrato.setVisible(false);
                       lblFechaVencimiento.setVisible(false);
                   	
                   	
                    // Hacer invisibles los campos de texto
                   	  txtSueldo.setVisible(false);
                         txtContrato.setVisible(false);
                         txtFechaVencimiento.setVisible(false);
                   
                   
                   
                   
                } else {
                	
                	
                	  // Hacer visibles los campos de texto
                    txtSueldo.setVisible(true);
                    txtContrato.setVisible(true);
                    txtFechaVencimiento.setVisible(true);

                    // Hacer visibles los JLabels asociados
                    lblSueldo.setVisible(true);
                    lblContrato.setVisible(true);
                    lblFechaVencimiento.setVisible(true);
                	
                	
                	
                	
                    txtSueldo.setEditable(true); // Editable para profesionales y personal técnico
                    txtContrato.setEditable(true);
                    txtFechaVencimiento.setEditable(true);
                    
                    
                    
                    
                    
                    // Si es "Profesional" o "Personal Técnico", deshabilitar el contrato
                    if (tipoDeportista.equals("Profesional") || tipoDeportista.equals("Personal Técnico")) {
                        txtContrato.setEditable(false);  // Deshabilitar la edición del contrato
                    }
                }
                
                
             // Si el tipo es "Profesional", mostrar los valores predeterminados
                if (tipoDeportista.equals("Profesional")) {
                    txtSueldo.setText(String.valueOf(DeportistaProfesional.SUELDO_PACTADO));  // Sueldo fijo
                    txtContrato.setText(DeportistaProfesional.CLAUSULA_VENTA);  // Cláusula fija
                    txtFechaVencimiento.setText(DeportistaProfesional.FECHA_VENCIMIENTO);  // Fecha fija
                } else if (tipoDeportista.equals("Personal Técnico")) {
                    // Para Personal Técnico, mostrar los valores predeterminados
                    txtSueldo.setText("50000.00");  // Sueldo fijo predeterminado
                    txtContrato.setText("Contrato Técnico"); // Cláusula predeterminada
                    txtFechaVencimiento.setText("31/12/2025"); // Fecha predeterminada
                }
    
            }
        });

        // Botón para agregar el deportista
        btnAgregar = new JButton("Agregar Deportista");
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                String dni = txtDni.getText();
                String tipoDeportista = (String) cmbTipoDeportista.getSelectedItem();
                
                
                // Validación de campos obligatorios
                if (nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor, complete todos los campos obligatorios.", "ERROR", JOptionPane.ERROR_MESSAGE);
                    return; // No continuar si faltan datos
                }
                
                
                
                
                

                // Crear el objeto empleado dependiendo del cargo seleccionado
                Deportista deportista = null;

                if (tipoDeportista.equals("Amateur")) {
                    // Buscar al socio por DNI
                    Socio socio = club.buscarSocioPorDni(dni);  // Buscar al socio por DNI
         

                    if (socio != null) {
                        // Si el socio existe, agregar al deportista amateur
                        deportista = new DeportistaAmateur(nombre, apellido, dni, socio);
                        club.agregarDeportista(deportista);

                        // Guardar los cambios en el archivo
                        try {
                            SerializadorClub.grabarClub(club);  
                            JOptionPane.showMessageDialog(null, "El deportista amateur fue agregado correctamente.");
                        } catch (FileNotFoundException ex) {
                            ex.printStackTrace();
                            JOptionPane.showMessageDialog(null, "Error al guardar el deportista", "ERROR", JOptionPane.ERROR_MESSAGE);
                        }

                    } else {
                        // Si el socio no existe
                        JOptionPane.showMessageDialog(null, "El DNI NO corresponde a un socio. No se puede agregar al deportista.", "ERROR", JOptionPane.ERROR_MESSAGE);
                    }
                }else if (tipoDeportista.equals("Profesional") || tipoDeportista.equals("Personal Técnico")) {
                    // Para Profesional o Personal Técnico, no es necesario tomar los valores de los campos
                    // ya que se están mostrando los valores predeterminados, no se deben pedir al usuario.

                    if (tipoDeportista.equals("Profesional")) {
                        // Los valores predeterminados se toman desde las constantes de DeportistaProfesional
                        deportista = new DeportistaProfesional(nombre, apellido, dni,
                                                                DeportistaProfesional.CLAUSULA_VENTA, 
                                                                DeportistaProfesional.SUELDO_PACTADO, 
                                                                DeportistaProfesional.FECHA_VENCIMIENTO);
                    } else if (tipoDeportista.equals("Personal Técnico")) {
                        // Crear instancia de Entrenador o cualquier subclase concreta de PersonalTecnico
                        deportista = new Entrenador(nombre, apellido, dni, 
                                                     50000.00, "31/12/2025");  // Sueldo y fecha predeterminados
                    }

             
            
                    

                    if (deportista != null) {
                        club.agregarDeportista(deportista);  // Agregar al club
                        JOptionPane.showMessageDialog(btnAgregar, "Deportista agregado correctamente");
                    }
                }

                // Limpiar los campos después de agregar el deportista
                txtNombre.setText("");
                txtApellido.setText("");
                txtDni.setText("");
            }
        });
        btnAgregar.setBounds(220, 300, 160, 30);
        contentPane.add(btnAgregar);
    }

    // Método para agregar el deportista amateur
    public void agregarDeportistaAmateur(DeportistaAmateur deportista) {
        this.club.agregarDeportista(deportista);
    }

    public Club getClub() {
        return club;
    }

    public void setClub(Club club) {
        this.club = club;
    }
}
