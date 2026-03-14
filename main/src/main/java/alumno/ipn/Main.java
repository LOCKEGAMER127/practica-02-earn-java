package alumno.ipn;

import alumno.ipn.controller.MenuController;
import alumno.ipn.view.Menu;

public class Main {

    public static void main(String[] args) {

        Menu menu = new Menu();
        new MenuController(menu);   // conecta los botones del menú
        menu.setVisible(true);

    }

}