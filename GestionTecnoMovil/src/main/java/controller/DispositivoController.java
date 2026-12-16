package controller;

import dao.DispositivoDao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.Dispositivo;


import java.io.IOException;
import java.sql.SQLException;

public class DispositivoController {
    @FXML private TableColumn<Dispositivo, String> colSucursal;
    @FXML private TableColumn<Dispositivo, String> colCodigo;
    @FXML private TableColumn<Dispositivo, Integer> colAlmacenamiento;
    @FXML private TableColumn<Dispositivo, Integer> colCapaBateria;
    @FXML private TableColumn<Dispositivo, String > colEstadoDispositivo;
    @FXML private TableColumn<Dispositivo, String> colMarca;
    @FXML private TableColumn<Dispositivo, Integer> colMemoriaRam;
    @FXML private TableColumn<Dispositivo, String> colModelo;
    @FXML private TableColumn<Dispositivo, Double> colPulgadas;
    @FXML private TableView<Dispositivo> tblDispositivos;

    private final DispositivoDao dispositivoDao = new DispositivoDao();
    private ObservableList<Dispositivo> listaDispositivos = FXCollections.observableArrayList();
    public void initialize() {
        colSucursal.setCellValueFactory(new PropertyValueFactory<>("codigoSucursal"));
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colPulgadas.setCellValueFactory(new PropertyValueFactory<>("pulgadaPantalla"));
        colCapaBateria.setCellValueFactory(new PropertyValueFactory<>("capacidadBateria"));
        colAlmacenamiento.setCellValueFactory(new PropertyValueFactory<>("almacenamiento"));
        colMemoriaRam.setCellValueFactory(new PropertyValueFactory<>("memoriaRam"));
        colEstadoDispositivo.setCellValueFactory(new PropertyValueFactory<>("estadoDispositivo"));
        tblDispositivos.setItems(listaDispositivos);
        listarDispositivos();


    }

    @FXML
    private void handleAnadir() {
        abrirFormulario(null);
    }
    @FXML
    private void handleModificar() {
        Dispositivo seleccionado = tblDispositivos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un dispositivo de la tabla.");
            return;
        }
        abrirFormulario(seleccionado);
    }
    private void abrirFormulario(Dispositivo dispositivo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/formulario-view.fxml"));
            Scene scene = new Scene(loader.load());
            FormularioController formController = loader.getController();
            formController.configurar(dispositivoDao, listaDispositivos, dispositivo);
            Stage stage = new Stage();
            stage.setTitle(dispositivo == null ? "Registrar Dispositivo" : "Modificar Dispositivo");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            if (formController.isGuardado()) {
                listarDispositivos();
            }
        } catch (IOException e) {
            mostrarError("No se pudo abrir el formulario: " + e.getMessage());
        }
    }
    @FXML
    private void handleEliminar() {
        Dispositivo seleccionado = tblDispositivos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un dispositivo de la tabla.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminacion");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Eliminar " + seleccionado.getCodigo() + "?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                dispositivoDao.eliminar(seleccionado.getCodigo());
                listarDispositivos();

            } catch (SQLException e) {
                mostrarError(e.getMessage());
            }
        }
    }


    private void listarDispositivos() {
        try {
            listaDispositivos.setAll(dispositivoDao.listarTodos());
        } catch (SQLException e) {
            mostrarError("Dispositivos no se puede listar: "+e.getMessage());
        }
    }
    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText("No fue posible completar la operación");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}