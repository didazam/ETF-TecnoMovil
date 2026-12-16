package controller;

import dao.DispositivoDao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Dispositivo;
import model.Notebook;
import model.Tablet;
import model.Telefono;

import java.sql.SQLException;

public class DispositivoController {
    @FXML private TextField txtCodigo;
    @FXML private CheckBox chkIncluyeLapiz;
    @FXML private CheckBox chkTecladoIluminado;
    @FXML private ChoiceBox<String> cmbAlmacenamiento;
    @FXML private ChoiceBox<String> cmbEstadoDispositivo;
    @FXML private ChoiceBox<String> cmbMemoriaRam;
    @FXML private ChoiceBox<String> cmbTipoCertificacionTelefono;
    @FXML private ChoiceBox<String> cmbTipoDispositivo;
    @FXML private ChoiceBox<String> cmbTipoPantallaTablet;
    @FXML private ChoiceBox<String> cmbTipoUsoNote;
    @FXML private TableColumn<Dispositivo, String> colCodigo;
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
    private ObservableList<Dispositivo> listaDispositivos = FXCollections.observableArrayList();
    public void initialize() {
        cmbTipoDispositivo.setItems(FXCollections.observableArrayList(
                "Tablet", "Notebook", "Telefono"));
        cmbAlmacenamiento.setItems(FXCollections.observableArrayList(
                "64", "128", "256", "512", "1024", "2048"));
        cmbMemoriaRam.setItems(FXCollections.observableArrayList(
                "4", "8", "12", "16", "32", "64"));
        cmbEstadoDispositivo.setItems(FXCollections.observableArrayList(
                "En bodega", "En vitrina", "Reservado", "Vendido"));
        cmbEstadoDispositivo.setValue("En bodega");
        cmbTipoPantallaTablet.setItems(FXCollections.observableArrayList(
                "IPS", "OLED"));
        cmbTipoCertificacionTelefono.setItems(FXCollections.observableArrayList(
                "Sin certificacion", "IP67", "IP68"));
        cmbTipoUsoNote.setItems(FXCollections.observableArrayList(
                "Ofimatica", "Gamer"));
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
        cmbTipoDispositivo.setOnAction(event -> actualizarCamposTipo());
        actualizarCamposTipo();
        tblDispositivos.getSelectionModel().selectedItemProperty().addListener(
                (observable, anterior, seleccionada) -> cargarFormulario(seleccionada)
        );
    }
    private void actualizarCamposTipo() {
        String tipoSeleccionado = cmbTipoDispositivo.getValue();
        chkIncluyeLapiz.setDisable(!"Tablet".equals(tipoSeleccionado));
        cmbTipoPantallaTablet.setDisable(!"Tablet".equals(tipoSeleccionado));
        chkTecladoIluminado.setDisable(!"Notebook".equals(tipoSeleccionado));
        cmbTipoUsoNote.setDisable(!"Notebook".equals(tipoSeleccionado));
        txtCantidadMpxTelefono.setDisable(!"Telefono".equals(tipoSeleccionado));
        cmbTipoCertificacionTelefono.setDisable(!"Telefono".equals(tipoSeleccionado));
    }
    private void cargarFormulario(Dispositivo dispositivo) {
        if (dispositivo != null) {
            txtCodigo.setText(dispositivo.getCodigo());
            txtCodigo.setDisable(true);
            txtMarca.setText(dispositivo.getMarca());
            txtModelo.setText(dispositivo.getModelo());
            txtPulgadas.setText(String.valueOf(dispositivo.getPulgadaPantalla()));
            txtCapacidadBateria.setText(String.valueOf(dispositivo.getCapacidadBateria()));
            cmbAlmacenamiento.setValue(String.valueOf(dispositivo.getAlmacenamiento()));
            cmbMemoriaRam.setValue(String.valueOf(dispositivo.getMemoriaRam()));
            cmbEstadoDispositivo.setValue(dispositivo.getEstadoDispositivo());

            if (dispositivo instanceof Tablet tablet) {
                chkIncluyeLapiz.setSelected(tablet.getIncluyeLapiz());
                cmbTipoPantallaTablet.setValue(tablet.getTipoPantalla());
                cmbTipoDispositivo.setValue("Tablet");
            } else if (dispositivo instanceof Notebook notebook) {
                chkTecladoIluminado.setSelected(notebook.isTecladoIlum());
                cmbTipoUsoNote.setValue(notebook.getTipoUso());
                cmbTipoDispositivo.setValue("Notebook");
            } else if (dispositivo instanceof Telefono telefono) {
                txtCantidadMpxTelefono.setText(String.valueOf(telefono.getCantMpx()));
                cmbTipoCertificacionTelefono.setValue(telefono.getTipoCertificacion());
                cmbTipoDispositivo.setValue("Telefono");
            }
        }
    }
    private Dispositivo crearDispositivoDesdeFormulario() {
        String tipoSeleccionado = cmbTipoDispositivo.getValue();
        String codigo = "DISP-" + System.currentTimeMillis(); // Generar un código único
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        double pulgadas = Double.parseDouble(txtPulgadas.getText());
        int capacidadBateria = Integer.parseInt(txtCapacidadBateria.getText());
        int almacenamiento = Integer.parseInt(cmbAlmacenamiento.getValue());
        int memoriaRam = Integer.parseInt(cmbMemoriaRam.getValue());
        String estadoDispositivo = cmbEstadoDispositivo.getValue();

        switch (tipoSeleccionado) {
            case "Tablet":
                boolean incluyeLapiz = chkIncluyeLapiz.isSelected();
                String tipoPantalla = cmbTipoPantallaTablet.getValue();
                return new Tablet(codigo, marca, modelo, pulgadas, almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo, incluyeLapiz, tipoPantalla);
            case "Notebook":
                boolean tecladoIluminado = chkTecladoIluminado.isSelected();
                String tipoUso = cmbTipoUsoNote.getValue();
                return new Notebook(codigo, marca, modelo, pulgadas, almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo, tipoUso, tecladoIluminado);
            case "Telefono":
                int cantMpx = Integer.parseInt(txtCantidadMpxTelefono.getText());
                String tipoCertificacion = cmbTipoCertificacionTelefono.getValue();
                return new Telefono(codigo, marca, modelo, pulgadas, almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo, cantMpx, tipoCertificacion);
            default:
                throw new IllegalArgumentException("Tipo de dispositivo no válido");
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