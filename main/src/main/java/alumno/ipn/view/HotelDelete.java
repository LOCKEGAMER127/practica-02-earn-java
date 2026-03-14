package alumno.ipn.view;

import javax.swing.*;
import java.awt.*;

public class HotelDelete extends JFrame {

    public JTextField Tid;
    public JButton Beliminar;
    public JButton Bregresar;

    public HotelDelete(){

        setTitle("Eliminar Hotel");
        setSize(300, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("ID del Hotel"));
        Tid = new JTextField();
        add(Tid);

        Beliminar = new JButton("Eliminar");
        Bregresar = new JButton("Regresar al Menú");

        add(Beliminar);
        add(Bregresar);
    }
}
