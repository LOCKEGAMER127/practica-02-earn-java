package alumno.ipn.view;

import javax.swing.*;
import java.awt.*;

public class HotelUpdate extends JFrame {

    public JTextField Tid;
    public JTextField Tnombre;
    public JTextField Tciudad;
    public JTextField Testrellas;
    public JTextField Ttelefono;

    public JButton Bactualizar;
    public JButton Bregresar;

    public HotelUpdate(){

        setTitle("Actualizar Hotel");
        setSize(350, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(7, 2, 5, 5));

        add(new JLabel("ID"));
        Tid = new JTextField();
        add(Tid);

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

        Bactualizar = new JButton("Actualizar");
        Bregresar   = new JButton("Regresar al Menú");

        add(Bactualizar);
        add(Bregresar);
    }
}
