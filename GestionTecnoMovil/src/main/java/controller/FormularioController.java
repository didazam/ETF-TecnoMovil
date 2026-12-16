package controller;

import dao.DispositivoDao;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Dispositivo;
import model.Notebook;
import model.Tablet;
import model.Telefono;
import dao.SucursalDao;
import model.Sucursal;
import java.sql.SQLException;
import java.util.List;

public class FormularioController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtPulgadas;
    @FXML private TextField txtCapacidadBateria;
    @FXML private TextField txtCantidadMpxTelefono;
    @FXML private ChoiceBox<String> cmbTipoDispositivo;
    @FXML private ChoiceBox<String> cmbAlmacenamiento;
    @FXML private ChoiceBox<String> cmbMemoriaRam;
    @FXML private ChoiceBox<String> cmbEstadoDispositivo;
    @FXML private ChoiceBox<String> cmbTipoPantallaTablet;
    @FXML private ChoiceBox<String> cmbTipoCertificacionTelefono;
    @FXML private ChoiceBox<String> cmbTipoUsoNote;
    @FXML private CheckBox chkIncluyeLapiz;
    @FXML private CheckBox chkTecladoIluminado;
    @FXML private TextField txtCodigoSucursal;
    @FXML private TextField txtTelefonoSucursal;
    @FXML private TextField txtCiudadSucursal;
    @FXML private TextField txtNombreSucursal;
    @FXML private ChoiceBox<Sucursal> cmbSucursal;
    @FXML private CheckBox chkSucursal;
    private final SucursalDao sucursalDao = new SucursalDao();
    private DispositivoDao dispositivoDao;
    private List<Dispositivo> listaActual;
    private Dispositivo dispositivoEditar;
    private boolean guardado = false;

    @FXML
    public void initialize() {
        cmbTipoDispositivo.setItems(FXCollections.observableArrayList("Tablet", "Notebook", "Telefono"));
        cmbAlmacenamiento.setItems(FXCollections.observableArrayList("64", "128", "256", "512", "1024", "2048"));
        cmbMemoriaRam.setItems(FXCollections.observableArrayList("4", "8", "12", "16", "32", "64"));
        cmbEstadoDispositivo.setItems(FXCollections.observableArrayList("En bodega", "En vitrina", "Reservado", "Vendido"));
        cmbEstadoDispositivo.setValue("En bodega");
        cmbTipoPantallaTablet.setItems(FXCollections.observableArrayList("IPS", "OLED"));
        cmbTipoCertificacionTelefono.setItems(FXCollections.observableArrayList("Sin certificacion", "IP67", "IP68"));
        cmbTipoUsoNote.setItems(FXCollections.observableArrayList("Ofimatica", "Gamer"));
        cargarSucursales();
        handleNuevaSucursal();
        txtCodigo.setDisable(true);
        cmbTipoDispositivo.setOnAction(event -> actualizarCamposTipo());
        actualizarCamposTipo();
    }
    private void cargarSucursales() {
        try {
            cmbSucursal.setItems(FXCollections.observableArrayList(sucursalDao.lista()));
        } catch (SQLException e) {
            mostrarError("No se pudieron cargar las sucursales: " + e.getMessage());
        }
    }
    @FXML
    private void handleNuevaSucursal() {
        boolean nueva = chkSucursal.isSelected();
        cmbSucursal.setDisable(nueva);
        txtCodigoSucursal.setDisable(!nueva);
        txtNombreSucursal.setDisable(!nueva);
        txtCiudadSucursal.setDisable(!nueva);
        txtTelefonoSucursal.setDisable(!nueva);
    }

    public void configurar(DispositivoDao dao, List<Dispositivo> listaActual, Dispositivo aEditar) {
        this.dispositivoDao = dao;
        this.listaActual = listaActual;
        this.dispositivoEditar = aEditar;

        if (aEditar != null) {
            cargarFormulario(aEditar);
            cmbTipoDispositivo.setDisable(true);
            cmbEstadoDispositivo.setDisable(false);
        } else {
            cmbEstadoDispositivo.setValue("En bodega");
            cmbEstadoDispositivo.setDisable(true);
        }
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void actualizarCamposTipo() {
        String tipoSeleccionado = cmbTipoDispositivo.getValue();
        if (dispositivoEditar == null && listaActual != null) {
            if (tipoSeleccionado != null) {
                txtCodigo.setText(generarCodigo(tipoSeleccionado));
            } else {
                txtCodigo.clear();
            }
        }
        chkIncluyeLapiz.setDisable(!"Tablet".equals(tipoSeleccionado));
        cmbTipoPantallaTablet.setDisable(!"Tablet".equals(tipoSeleccionado));
        chkTecladoIluminado.setDisable(!"Notebook".equals(tipoSeleccionado));
        cmbTipoUsoNote.setDisable(!"Notebook".equals(tipoSeleccionado));
        txtCantidadMpxTelefono.setDisable(!"Telefono".equals(tipoSeleccionado));
        cmbTipoCertificacionTelefono.setDisable(!"Telefono".equals(tipoSeleccionado));
    }

    private void cargarFormulario(Dispositivo dispositivo) {
        txtCodigo.setText(dispositivo.getCodigo());
        txtMarca.setText(dispositivo.getMarca());
        txtModelo.setText(dispositivo.getModelo());
        txtPulgadas.setText(String.valueOf(dispositivo.getPulgadaPantalla()));
        txtCapacidadBateria.setText(String.valueOf(dispositivo.getCapacidadBateria()));
        cmbAlmacenamiento.setValue(String.valueOf(dispositivo.getAlmacenamiento()));
        cmbMemoriaRam.setValue(String.valueOf(dispositivo.getMemoriaRam()));
        cmbEstadoDispositivo.setValue(dispositivo.getEstadoDispositivo());
        for (Sucursal s : cmbSucursal.getItems()) {
            if (s.getCodigo().equalsIgnoreCase(dispositivo.getSucursal().getCodigo())) {
                cmbSucursal.setValue(s);
                break;
            }
        }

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

    private Dispositivo crearDispositivoDesdeFormulario(Sucursal sucursal) {
        String tipoSeleccionado = cmbTipoDispositivo.getValue();
        if (tipoSeleccionado == null) {
            throw new IllegalArgumentException("Seleccione un tipo de dispositivo.");
        }
        String codigo = (dispositivoEditar != null) ? dispositivoEditar.getCodigo() : generarCodigo(tipoSeleccionado);
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        double pulgadas = Double.parseDouble(txtPulgadas.getText().trim().replace(",", "."));
        int capacidadBateria = Integer.parseInt(txtCapacidadBateria.getText().trim());
        if (cmbAlmacenamiento.getValue() == null || cmbMemoriaRam.getValue() == null) {
            throw new IllegalArgumentException("Seleccione almacenamiento y memoria RAM.");
        }
        int almacenamiento = Integer.parseInt(cmbAlmacenamiento.getValue());
        int memoriaRam = Integer.parseInt(cmbMemoriaRam.getValue());
        String estadoDispositivo = cmbEstadoDispositivo.getValue();

        switch (tipoSeleccionado) {
            case "Tablet":
                return new Tablet(codigo, marca, modelo, pulgadas, almacenamiento,
                        capacidadBateria, memoriaRam, estadoDispositivo, sucursal,
                        chkIncluyeLapiz.isSelected(), cmbTipoPantallaTablet.getValue());
            case "Notebook":
                return new Notebook(codigo, marca, modelo, pulgadas, almacenamiento,
                        capacidadBateria, memoriaRam, estadoDispositivo, sucursal,
                        cmbTipoUsoNote.getValue(), chkTecladoIluminado.isSelected());
            case "Telefono":
                int cantMpx = Integer.parseInt(txtCantidadMpxTelefono.getText().trim());
                return new Telefono(codigo, marca, modelo, pulgadas, almacenamiento,
                        capacidadBateria, memoriaRam, estadoDispositivo, sucursal,
                        cantMpx, cmbTipoCertificacionTelefono.getValue());
            default:
                throw new IllegalArgumentException("Tipo de dispositivo no valido.");
        }
    }

    private String generarCodigo(String tipo) {
        String prefijo = tipo.equals("Tablet") ? "TB" : (tipo.equals("Notebook") ? "NB" : "TL");
        int max = 1000;
        for (Dispositivo d : listaActual) {
            int num = Integer.parseInt(d.getCodigo().substring(3));
            if (num > max) {
                max = num;
            }
        }
        return String.format("%s-%04d", prefijo, max + 1);
    }
    @FXML
    private void handleGuardar() {
        try {
            Sucursal sucursal;
            if (chkSucursal.isSelected()) {
                sucursal = new Sucursal(
                        txtCodigoSucursal.getText(),
                        txtNombreSucursal.getText(),
                        txtCiudadSucursal.getText(),
                        txtTelefonoSucursal.getText()
                );
            } else {
                sucursal = cmbSucursal.getValue();
            }
            Dispositivo d = crearDispositivoDesdeFormulario(sucursal);
            if (chkSucursal.isSelected()) {
                sucursalDao.insertar(sucursal);
            }
            if (dispositivoEditar == null) {
                dispositivoDao.insertar(d);
            } else {
                dispositivoDao.actualizar(d);
            }
            guardado = true;
            cerrarVentana();
        } catch (NumberFormatException e) {
            mostrarError("Revise que pulgadas, bateria y megapixeles sean numeros validos.");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Cancelar");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que desea cancelar? Se perderan los cambios no guardados.");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            cerrarVentana();
        }
    }

    @FXML
    private void handleLimpiar() {
        if (dispositivoEditar == null) {
            txtCodigo.clear();
            cmbTipoDispositivo.setValue(null);
            cmbEstadoDispositivo.setValue("En bodega");
        }
        chkSucursal.setSelected(false);
        cmbSucursal.setValue(null);
        txtCodigoSucursal.clear();
        txtNombreSucursal.clear();
        txtCiudadSucursal.clear();
        txtTelefonoSucursal.clear();
        handleNuevaSucursal();
        txtMarca.clear();
        txtModelo.clear();
        txtPulgadas.clear();
        txtCapacidadBateria.clear();
        txtCantidadMpxTelefono.clear();
        cmbAlmacenamiento.setValue(null);
        cmbMemoriaRam.setValue(null);
        cmbTipoPantallaTablet.setValue(null);
        cmbTipoCertificacionTelefono.setValue(null);
        cmbTipoUsoNote.setValue(null);
        chkIncluyeLapiz.setSelected(false);
        chkTecladoIluminado.setSelected(false);
        actualizarCamposTipo();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText("No fue posible completar la operación");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}