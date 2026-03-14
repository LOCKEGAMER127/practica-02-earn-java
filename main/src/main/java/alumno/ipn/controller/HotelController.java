package alumno.ipn.controller;

import alumno.ipn.model.Hotel;
import alumno.ipn.view.*;

import javax.swing.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class HotelController {

    private HotelAdd    viewAdd;
    private HotelDelete viewDelete;
    private HotelUpdate viewUpdate;
    private HotelShow   viewShow;

    private final String API_URL = "http://localhost:3000/hoteles";

    // CONSTRUCTORES
    public HotelController(HotelAdd view, Menu menu){
        this.viewAdd = view;
        view.Bguardar.addActionListener(e  -> guardarHotel());
        view.Bregresar.addActionListener(e -> regresar(view, menu));
    }

    public HotelController(HotelDelete view, Menu menu){
        this.viewDelete = view;
        view.Beliminar.addActionListener(e -> eliminarHotel());
        view.Bregresar.addActionListener(e -> regresar(view, menu));
    }

    public HotelController(HotelUpdate view, Menu menu){
        this.viewUpdate = view;
        view.Bactualizar.addActionListener(e -> actualizarHotel());
        view.Bregresar.addActionListener(e   -> regresar(view, menu));
    }

    public HotelController(HotelShow view, Menu menu){
        this.viewShow = view;
        view.Bmostrar.addActionListener(e  -> mostrarHoteles());
        view.Bregresar.addActionListener(e -> regresar(view, menu));
    }

    // REGRESAR AL MENÚ
    private void regresar(JFrame vistaActual, Menu menu){
        vistaActual.dispose();
        menu.setVisible(true);
    }

    // GUARDAR
    private void guardarHotel(){
        try {
            String nombre   = viewAdd.Tnombre.getText().trim();
            String ciudad   = viewAdd.Tciudad.getText().trim();
            int estrellas   = Integer.parseInt(viewAdd.Testrellas.getText().trim());
            String telefono = viewAdd.Ttelefono.getText().trim();

            Hotel hotel = new Hotel(nombre, ciudad, estrellas, telefono);

            URL url = URI.create(API_URL).toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String json = "{"
                    + "\"nombre\":\""   + hotel.getNombre()   + "\","
                    + "\"ciudad\":\""   + hotel.getCiudad()   + "\","
                    + "\"estrellas\":"  + hotel.getEstrellas() + ","
                    + "\"telefono\":\"" + hotel.getTelefono() + "\""
                    + "}";

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
            }

            int response = conn.getResponseCode();
            conn.disconnect();

            if (response == 200 || response == 201) {
                JOptionPane.showMessageDialog(null, "Hotel guardado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar hotel. Código: " + response);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Las estrellas deben ser un número");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // MOSTRAR
    private void mostrarHoteles(){
        try {
            URL url = URI.create(API_URL).toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            StringBuilder sb = new StringBuilder();
            String linea;
            while ((linea = br.readLine()) != null) sb.append(linea);
            br.close();
            conn.disconnect();

            // Limpiar filas anteriores
            viewShow.modelo.setRowCount(0);

            String json = sb.toString().trim();
            if (json.equals("[]") || json.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay hoteles registrados");
                return;
            }

            json = json.substring(1, json.length() - 1);

            // Separar objetos: split por },{
            String[] objetos = json.split("\\},\\{");

            for (String obj : objetos) {
                obj = obj.replace("{", "").replace("}", "");
                String[] campos = obj.split(",");

                String id = "", nombre = "", ciudad = "", estrellas = "", telefono = "";
                for (String campo : campos) {
                    String[] kv = campo.split(":", 2);
                    if (kv.length < 2) continue;
                    String key = kv[0].replace("\"", "").trim();
                    String val = kv[1].replace("\"", "").trim();
                    switch (key) {
                        case "id"        -> id        = val;
                        case "nombre"    -> nombre    = val;
                        case "ciudad"    -> ciudad    = val;
                        case "estrellas" -> estrellas = val;
                        case "telefono"  -> telefono  = val;
                    }
                }
                viewShow.modelo.addRow(new Object[]{id, nombre, ciudad, estrellas, telefono});
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ELIMINAR
    private void eliminarHotel(){
        try {
            int id = Integer.parseInt(viewDelete.Tid.getText().trim());

            URL url = URI.create(API_URL + "/" + id).toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("DELETE");

            int response = conn.getResponseCode();
            conn.disconnect();

            if (response == 200) {
                JOptionPane.showMessageDialog(null, "Hotel eliminado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar. Código: " + response);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser un número");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ACTUALIZAR
    private void actualizarHotel(){
        try {
            int id          = Integer.parseInt(viewUpdate.Tid.getText().trim());
            String nombre   = viewUpdate.Tnombre.getText().trim();
            String ciudad   = viewUpdate.Tciudad.getText().trim();
            int estrellas   = Integer.parseInt(viewUpdate.Testrellas.getText().trim());
            String telefono = viewUpdate.Ttelefono.getText().trim();

            URL url = URI.create(API_URL + "/" + id).toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String json = "{"
                    + "\"nombre\":\""   + nombre   + "\","
                    + "\"ciudad\":\""   + ciudad   + "\","
                    + "\"estrellas\":"  + estrellas + ","
                    + "\"telefono\":\"" + telefono + "\""
                    + "}";

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
            }

            int response = conn.getResponseCode();
            conn.disconnect();

            if (response == 200) {
                JOptionPane.showMessageDialog(null, "Hotel actualizado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "Error al actualizar. Código: " + response);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID y Estrellas deben ser números");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
