package alumno.ipn.view;

import javax.swing.*;

public class Menu extends JFrame {

    public JButton Badd;
    public JButton Bdelete;
    public JButton Bupdate;
    public JButton Bshow;

    public Menu(){

        setTitle("Menu Hoteles");
        setSize(300,300);
        setLayout(null);

        Badd    = new JButton("Agregar Hotel");
        Bdelete = new JButton("Eliminar Hotel");
        Bupdate = new JButton("Actualizar Hotel");
        Bshow   = new JButton("Mostrar Hoteles");

        Badd.setBounds(50,30,200,30);
        Bdelete.setBounds(50,80,200,30);
        Bupdate.setBounds(50,130,200,30);
        Bshow.setBounds(50,180,200,30);

        add(Badd);
        add(Bdelete);
        add(Bupdate);
        add(Bshow);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
