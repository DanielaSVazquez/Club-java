package Interfaces;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import Modelo.Socio;
import club.Club;

import java.awt.Font;

public class ConsultaDni extends JFrame {

    private static final long serialVersionUID = 1L;
    //private JPanel contentPane;
    private JTextField txtDNI;
    private JButton btnComprobar;
    private JLabel lblResultado;
    
	@SuppressWarnings("unused")
	private Club club;  // objeto Club para acceder a los socios

    public ConsultaDni(Club club) {
        this.club = club;  // Recibimos el club para poder acceder a sus socios

        setTitle("Comprobar Entrada de Socio");
        setSize(619, 391);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);// cierra solo la ventana actual
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);  // Centra la ventana

        // Crear los componentes
        txtDNI = new JTextField();
        btnComprobar = new JButton("Comprobar");
        lblResultado = new JLabel("Resultado:");

        // Establecer el layout del JFrame
        getContentPane().setLayout(null);

        // Posicionar los componentes
        txtDNI.setBounds(174, 126, 150, 25);
        btnComprobar.setBounds(188, 162, 120, 30);
        lblResultado.setBounds(120, 203, 339, 80);

        // Añadir los componentes al JFrame
        getContentPane().add(txtDNI);
        getContentPane().add(btnComprobar);
        getContentPane().add(lblResultado);

        JLabel lblNewLabel = new JLabel("DNI");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel.setBounds(227, 101, 58, 14);
        getContentPane().add(lblNewLabel);

        // Acción del botón para comprobar si el socio puede entrar
        btnComprobar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dni = txtDNI.getText();  // Obtener el DNI ingresado

                // Buscar el socio en la lista del club
                Socio socio = club.buscarSocioPorDni(dni);
                
                
                
                // Comprobar si el socio existe
                if (socio != null) {
                    // Si el socio existe, mostrar nombre y apellido
                    String nombreApellido = socio.getNombre() + " " + socio.getApellido();
                    
                    // Comprobar si el socio está suspendido
                    if (socio.isSuspendido()) {
                        lblResultado.setText("Socio: " + nombreApellido + " - Está suspendido.");
                    } else if (socio.puedeEntrar()) {
                        lblResultado.setText("Socio: " + nombreApellido + " - Puede entrar al club.");
                    } else {
                        lblResultado.setText("Socio: " + nombreApellido + " - No puede entrar al club.");
                    }
                } else {
                    lblResultado.setText("El socio con el DNI ingresado no existe..");
                }
            }
                
                
                
                

          
        });
    }
}
