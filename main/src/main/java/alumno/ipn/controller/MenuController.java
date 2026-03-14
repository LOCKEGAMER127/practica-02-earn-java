package alumno.ipn.controller;

import alumno.ipn.view.*;

public class MenuController {

    private Menu view;

    public MenuController(Menu view){
        this.view = view;

        view.Badd.addActionListener(e    -> abrirAdd());
        view.Bdelete.addActionListener(e -> abrirDelete());
        view.Bupdate.addActionListener(e -> abrirUpdate());
        view.Bshow.addActionListener(e   -> abrirShow());
    }

    private void abrirAdd(){
        HotelAdd v = new HotelAdd();
        new HotelController(v, view);   // pasa el menú para poder regresar
        v.setVisible(true);
        view.setVisible(false);
    }

    private void abrirDelete(){
        HotelDelete v = new HotelDelete();
        new HotelController(v, view);
        v.setVisible(true);
        view.setVisible(false);
    }

    private void abrirUpdate(){
        HotelUpdate v = new HotelUpdate();
        new HotelController(v, view);
        v.setVisible(true);
        view.setVisible(false);
    }

    private void abrirShow(){
        HotelShow v = new HotelShow();
        new HotelController(v, view);
        v.setVisible(true);
        view.setVisible(false);
    }
}
