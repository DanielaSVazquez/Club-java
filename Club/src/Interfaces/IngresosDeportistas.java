package Interfaces;

import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Modelo.Deportista;
import Modelo.DeportistaAmateur;
import Modelo.DeportistaProfesional;
import Modelo.PersonalTecnico;
import club.Club;

import java.awt.Font;

public class IngresosDeportistas extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaIngresos;

    public IngresosDeportistas(Club club) {
        // Configuración básica de la ventana
        setTitle("Ingresos Mensuales Deportista");
        setBounds(100, 100, 600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
        //setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Contenedor principal
        contentPane = new JPanel();
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Etiqueta del título
        JLabel lblTitulo = new JLabel("Ingresos Mensuales Deportistas ");
        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblTitulo.setBounds(150, 10, 300, 30);
        contentPane.add(lblTitulo);

        // Crear la tabla para mostrar los ingresos
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 50, 560, 250);
        contentPane.add(scrollPane);

        tablaIngresos = new JTable();
        scrollPane.setViewportView(tablaIngresos);

        // Botón para actualizar la tabla de ingresos
        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cargarTablaIngresos(club));  // Cargar los ingresos 
        btnActualizar.setBounds(250, 310, 100, 30);
        contentPane.add(btnActualizar);

        
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                cargarTablaIngresos(club);  // Al abrir la ventana, cargar los ingresos
            }
        });
    }

    // Método para cargar la tabla con los ingresos por tipo de deportista
    public void cargarTablaIngresos(Club club) {
        List<Deportista> deportistas = club.getDeportistas();

        // Definir variables para acumular los ingresos por tipo de deportista
        double ingresosProfesionales = 0.0;
        double ingresosAmateurs = 0.0;
        double ingresosPersonalTecnico = 0.0;

        // Calcular los ingresos mensuales de los deportistas
        for (Deportista deportista : deportistas) {
            double ingresoMensual = 0.0;

            // Deportista profesional tiene sueldo pactado
            if (deportista instanceof DeportistaProfesional) {
                DeportistaProfesional profesional = (DeportistaProfesional) deportista;
                ingresoMensual = profesional.getSueldoPactado(); // El sueldo pactado es el ingreso mensual
                ingresosProfesionales += ingresoMensual;
            }
            // Deportista amateur no tiene sueldo, por lo que se asigna 0
            else if (deportista instanceof DeportistaAmateur) {
                ingresosAmateurs += 0.0;  // Los amateurs no tienen sueldo pactado
            }
            // Personal técnico tiene sueldo pactado
            else if (deportista instanceof PersonalTecnico) {
                PersonalTecnico tecnico = (PersonalTecnico) deportista;
                ingresoMensual = tecnico.getSueldoPactado(); // El sueldo pactado es el ingreso mensual
                ingresosPersonalTecnico += ingresoMensual;
            }
        }

        // Crear un modelo para la tabla
        DefaultTableModel modeloIngresos = new DefaultTableModel();
        modeloIngresos.addColumn("Tipo de Deportista");
        modeloIngresos.addColumn("Ingreso Mensual Total");

        // Agregar las filas a la tabla con los ingresos por tipo de deportista
        modeloIngresos.addRow(new Object[]{"Profesionales", ingresosProfesionales});
        modeloIngresos.addRow(new Object[]{"Amateurs", ingresosAmateurs});
        modeloIngresos.addRow(new Object[]{"Personal Técnico", ingresosPersonalTecnico});

        // Establecer el modelo de la tabla
        tablaIngresos.setModel(modeloIngresos);
    }
}

