package com.example.javafxbd;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private Label lblMsg;

    @FXML private TableView<Producto> tblProductos;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;

    private ObservableList<Producto> listaProductos;

    @FXML
    public void initialize() {
        // Enlazar columnas del TableView con atributos de Producto
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        listaProductos = FXCollections.observableArrayList();
        tblProductos.setItems(listaProductos);

        mostrar();
    }

    @FXML
    private void guardar() {
        if (txtNombre.getText().trim().isEmpty() ||
                txtPrecio.getText().trim().isEmpty() ||
                txtStock.getText().trim().isEmpty()) {
            lblMsg.setText("Complete todos los campos.");
            return;
        }

        String sql = "INSERT INTO productos(nombre, precio, stock) VALUES(?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, txtNombre.getText());
            ps.setDouble(2, Double.parseDouble(txtPrecio.getText()));
            ps.setInt(3, Integer.parseInt(txtStock.getText()));

            ps.executeUpdate();

            lblMsg.setText("Producto guardado con exito.");
            limpiar();
            mostrar();

        } catch (NumberFormatException e) {
            lblMsg.setText("Error: Precio o Stock deben ser numeros.");
        } catch (SQLException e) {
            lblMsg.setText("Error en Base de Datos: " + e.getMessage());
        }
    }

    @FXML
    private void mostrar() {
        listaProductos.clear();
        String sql = "SELECT id, nombre, precio, stock FROM productos ORDER BY id ASC";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );
                listaProductos.add(p);
            }
            lblMsg.setText("Tabla actualizada.");

        } catch (SQLException e) {
            lblMsg.setText("Error al cargar datos: " + e.getMessage());
        }
    }

    @FXML
    private void limpiar() {
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
        txtNombre.requestFocus();
    }

    @FXML
    private void salir() {
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }
}