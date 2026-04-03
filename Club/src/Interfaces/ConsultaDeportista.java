package Interfaces;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import Modelo.Deportista;
import Modelo.DeportistaAmateur;
import Modelo.DeportistaProfesional;
import Modelo.PersonalTecnico;
import club.Club;

import java.awt.event.*;
import java.util.List;
import java.awt.Font;

public class ConsultaDeportista extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaDeportistas;
    private Club aGrabar;  // Declaramos el objeto aGrabar como una instancia de Club

    public ConsultaDeportista(Club club) {
        this.aGrabar = club;

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                cargarTabla();
            }
        });

        setTitle("Consulta Deportistas");
        setBounds(100, 100, 600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("Consulta Deportistas");
        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblTitulo.setBounds(231, 11, 250, 29);
        contentPane.add(lblTitulo);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 51, 564, 200);
        contentPane.add(scrollPane);

        tablaDeportistas = new JTable();
        scrollPane.setViewportView(tablaDeportistas);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cargarTabla();  // Recargar la tabla para mostrar los deportistas actualizados
            }
        });
        btnActualizar.setBounds(20, 270, 120, 30);
        contentPane.add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int filaSeleccionada = tablaDeportistas.getSelectedRow();  // Obtenemos la fila seleccionada

                if (filaSeleccionada != -1) {  // Verificamos si se seleccionó una fila
                    int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que deseas eliminar este deportista?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

                    if (confirmacion == JOptionPane.YES_OPTION) {
                        @SuppressWarnings("unused")
						Deportista deportistaAEliminar = aGrabar.getDeportistas().get(filaSeleccionada);
                        aGrabar.getDeportistas().remove(filaSeleccionada);
                        cargarTabla();
                        JOptionPane.showMessageDialog(null, "Deportista eliminado correctamente.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Por favor, selecciona un deportista para eliminar.");
                }
            }
        });
        btnEliminar.setBounds(440, 270, 120, 30);
        contentPane.add(btnEliminar);

        JButton btnModificar = new JButton("Modificar");
        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int filaSeleccionada = tablaDeportistas.getSelectedRow();  // Obtenemos la fila seleccionada

                if (filaSeleccionada != -1) {  // Verificamos si se seleccionó una fila
                    Deportista deportistaModificado = aGrabar.getDeportistas().get(filaSeleccionada);

                    // Modificar los datos directamente en el objeto deportista.
                    String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre", deportistaModificado.getNombre());
                    if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
                        deportistaModificado.setNombre(nuevoNombre);
                    }

                    String nuevoApellido = JOptionPane.showInputDialog("Ingrese el nuevo apellido", deportistaModificado.getApellido());
                    if (nuevoApellido != null && !nuevoApellido.trim().isEmpty()) {
                        deportistaModificado.setApellido(nuevoApellido);
                    }

                    String nuevoDni = JOptionPane.showInputDialog("Ingrese el nuevo DNI", deportistaModificado.getDni());
                    if (nuevoDni != null && !nuevoDni.trim().isEmpty()) {
                        deportistaModificado.setDni(nuevoDni);
                    }

                    // Recargar la tabla para reflejar los cambios
                    cargarTabla();
                    JOptionPane.showMessageDialog(null, "Deportista modificado correctamente.");
                } else {
                    JOptionPane.showMessageDialog(null, "Por favor, selecciona un deportista para modificar.");
                }
            }
        });
        btnModificar.setBounds(233, 271, 120, 29);
        contentPane.add(btnModificar);
    }

    // Método para cargar los datos en la tabla
    public void cargarTabla() {
        List<Deportista> deportistas = aGrabar.getDeportistas();  // Obtener todos los deportistas del club

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("DNI");
        modelo.addColumn("Tipo");
        modelo.addColumn("Sueldo");
        modelo.addColumn("Cláusula");
        modelo.addColumn("Fecha Vencimiento");

        // Agregar deportistas a la tabla
        for (Deportista deportista : deportistas) {
            Object[] row = new Object[7];
            row[0] = deportista.getNombre();
            row[1] = deportista.getApellido();
            row[2] = deportista.getDni();

            if (deportista instanceof DeportistaProfesional) {
                DeportistaProfesional profesional = (DeportistaProfesional) deportista;
                row[3] = "Profesional";
                row[4] = profesional.getSueldoPactado();
                row[5] = profesional.getClausulaVenta();
                row[6] = profesional.getFechaVencimientoContrato();
            } else if (deportista instanceof DeportistaAmateur) {
                row[3] = "Amateur";
                row[4] = "-";
                row[5] = "-";
                row[6] = "-";
            } else if (deportista instanceof PersonalTecnico) {
                PersonalTecnico tecnico = (PersonalTecnico) deportista;
                row[3] = "Personal Técnico";
                row[4] = tecnico.getSueldoPactado();
                row[5] = "-";
                row[6] = tecnico.getFechaVencimientoContrato();
            }

            modelo.addRow(row);
        }

        tablaDeportistas.setModel(modelo);
    }

}
