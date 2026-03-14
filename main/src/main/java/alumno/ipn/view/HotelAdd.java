package alumno.ipn.view;

import javax.swing.*;
import java.awt.*;

public class HotelAdd extends JFrame {

    public JTextField Tnombre;
    public JTextField Tciudad;
    public JTextField Testrellas;
    public JTextField Ttelefono;

    public JButton Bguardar;
    public JButton Bregresar;

    public HotelAdd(){

        setTitle("Registrar Hotel");
        setSize(350, 270);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(6, 2, 5, 5));

        add(new JLabel("Nombre"));
        Tnombre = new JTextField();
        add(Tnombre);

        add(new JLabel("Ciudad"));
        Tciudad = new JTextField();
        add(Tciudad);

        add(new JLabel("Estrellas"));
        Testrellas = new JTextField();
        add(Testrellas);

        add(new JLabel("Telefono"));
        Ttelefono = new JTextField();
        add(Ttelefono);

        Bguardar  = new JButton("Guardar");
        Bregresar = new JButton("Regresar al Menú");

        add(Bguardar);
        add(Bregresar);

        // NO crear HotelController aquí — lo hace MenuController
    }
}
