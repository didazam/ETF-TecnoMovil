package controller;

import dao.DispositivoDao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.Dispositivo;

public class DispositivoController {

    @FXML private CheckBox chkIncluyeLapiz;
    @FXML private CheckBox chkTecladoIluminado;
    @FXML private ChoiceBox<String> cmbAlmacenamiento;
    @FXML private ChoiceBox<String> cmbEstadoDispositivo;
    @FXML private ChoiceBox<String> cmbMemoriaRam;
    @FXML private ChoiceBox<String> cmbTipoCertificacionTelefono;
    @FXML private ChoiceBox<String> cmbTipoDispositivo;
    @FXML private ChoiceBox<String> cmbTipoPantallaTablet;
    @FXML private ChoiceBox<String> cmbTipoUsoNote;
    @FXML private TableColumn<Dispositivo, Integer> colAlmacenamiento;
    @FXML private TableColumn<Dispositivo, Integer> colCapaBateria;
    @FXML private TableColumn<Dispositivo, String > colEstadoDispositivo;
    @FXML private TableColumn<Dispositivo, String> colMarca;
    @FXML private TableColumn<Dispositivo, Integer> colMemoriaRam;
    @FXML private TableColumn<Dispositivo, String> colModelo;
    @FXML private TableColumn<Dispositivo, Double> colPulgadas;
    @FXML private TableView<Dispositivo> tblDispositivos;
    @FXML private TextField txtCantidadMpxTelefono;
    @FXML private TextField txtCapacidadBateria;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtPulgadas;
    private final DispositivoDao dispositivoDao = new DispositivoDao();
    private ObservableList<Dispositivo> coleccion;

}
