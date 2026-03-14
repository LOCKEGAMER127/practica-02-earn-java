package alumno.ipn.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HotelShow extends JFrame {

    public JTable tabla;
    public DefaultTableModel modelo;
    public JButton Bmostrar;
    public JButton Bregresar;

    public HotelShow(){

        setTitle("Lista de Hoteles");
        setSize(620, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Ciudad");
        modelo.addColumn("Estrellas");
        modelo.addColumn("Telefono");

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        Bmostrar  = new JButton("Cargar Hoteles");
        Bregresar = new JButton("Regresar al Menú");

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(Bmostrar);
        panelBotones.add(Bregresar);

        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
