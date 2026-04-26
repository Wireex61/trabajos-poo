package pe.edu.upeu.controller;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import pe.edu.upeu.enums.EstadoCaso;
import pe.edu.upeu.model.Vehiculo;
import pe.edu.upeu.service.VehiculoService;
import pe.edu.upeu.service.VehiculoServiceImp;

public class VehiculoController {

    @FXML
    Button btnGuardar, btnActualizar, btnLimpiar, btnEliminar;
    @FXML
    TextField txtPlaca, txtMarca, txtModelo, txtDenuncia, txtBuscar;
    @FXML
    ComboBox<EstadoCaso> cbEstado;
    @FXML
    TableView<Vehiculo> tablaVehiculos;

    // Columnas declaradas por código (igual que en tu muestra)
    private TableColumn<Vehiculo, String> colPlaca, colMarca, colModelo, colDenuncia;
    private TableColumn<Vehiculo, EstadoCaso> colEstado;

    ObservableList<Vehiculo> vehiculos;
    FilteredList<Vehiculo> vehiculosFiltrados; // Para la barra de búsqueda
    int index = -1;

    // Llamamos al servicio con el Singleton
    VehiculoService vs = VehiculoServiceImp.getInstance();

    @FXML
    public void initialize() {
        // 1. Llenamos el ComboBox con los valores del Enum (En Investigación, Recuperado, etc.)
        cbEstado.setItems(FXCollections.observableArrayList(EstadoCaso.values()));

        // 2. Configuraciones iniciales
        definirColumnas();
        listar();
        agregarEventoSeleccion();
        configurarBuscador();
        desacActBotton(true);

        // 3. Eventos de los botones usando lambdas
        btnEliminar.setOnAction((ActionEvent e) -> {
            if (index != -1) {
                vs.delete(index);
                listar();
                limpiarForm();
                desacActBotton(true);
            }
        });

        btnLimpiar.setOnAction((ActionEvent e) -> {
            limpiarForm();
        });

        btnGuardar.setOnAction((ActionEvent e) -> {
            guardarVehiculo();
        });

        btnActualizar.setOnAction((ActionEvent e) -> {
            if (index != -1) {
                guardarVehiculo();
                desacActBotton(true);
            }
        });
    }

    void desacActBotton(boolean valor) {
        btnActualizar.setDisable(valor);
        btnEliminar.setDisable(valor);
    }

    void guardarVehiculo() {
        // Construimos el objeto con los datos de las cajitas de texto
        Vehiculo v = new Vehiculo(
                txtPlaca.getText(),
                txtMarca.getText(),
                txtModelo.getText(),
                txtDenuncia.getText(),
                cbEstado.getValue()
        );

        if (index == -1) {
            vs.save(v);
            limpiarForm();
            index = -1;
        } else {
            vs.update(v, index);
            limpiarForm();
        }
        listar();
    }

    void limpiarForm() {
        txtPlaca.setText("");
        txtMarca.setText("");
        txtModelo.setText("");
        txtDenuncia.setText("");
        txtBuscar.setText("");
        cbEstado.getSelectionModel().clearSelection();
        index = -1;
        tablaVehiculos.getSelectionModel().clearSelection();
        desacActBotton(true);
        btnGuardar.setDisable(false);
    }

    public void definirColumnas() {
        colPlaca = new TableColumn<>("Placa");
        colMarca = new TableColumn<>("Marca");
        colModelo = new TableColumn<>("Modelo");
        colDenuncia = new TableColumn<>("Denuncia");
        colEstado = new TableColumn<>("Estado");

        // Agregamos las columnas a la tabla
        tablaVehiculos.getColumns().addAll(colPlaca, colMarca, colModelo, colDenuncia, colEstado);
    }

    private void listar() {
        // Enlazamos las propiedades del modelo (POJO clásico con getters) con las columnas
        colPlaca.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getPlaca()));
        colMarca.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getMarca()));
        colModelo.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getModelo()));
        colDenuncia.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getDenuncia()));
        colEstado.setCellValueFactory(
                cellData -> new SimpleObjectProperty<>(cellData.getValue().getEstado()));

        // Obtenemos los datos del Service
        vehiculos = FXCollections.observableArrayList(vs.finAll());

        // Envolvemos la lista en una FilteredList para poder buscar
        vehiculosFiltrados = new FilteredList<>(vehiculos, p -> true);
        tablaVehiculos.setItems(vehiculosFiltrados);
    }

    private void agregarEventoSeleccion() {
        // Cuando haces clic en una fila de la tabla, los datos bajan al formulario
        tablaVehiculos.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        index = tablaVehiculos.getItems().indexOf(newValue);
                        txtPlaca.setText(newValue.getPlaca());
                        txtMarca.setText(newValue.getMarca());
                        txtModelo.setText(newValue.getModelo());
                        txtDenuncia.setText(newValue.getDenuncia());
                        cbEstado.setValue(newValue.getEstado());

                        desacActBotton(false);
                        btnGuardar.setDisable(true);
                    }
                });
    }

    private void configurarBuscador() {
        // Escucha cada letra que escribes en la caja de búsqueda
        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> {
            vehiculosFiltrados.setPredicate(vehiculo -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String texto = newValue.toLowerCase();

                // Buscar por placa o por denuncia
                if (vehiculo.getPlaca().toLowerCase().contains(texto)) {
                    return true;
                } else if (vehiculo.getDenuncia().toLowerCase().contains(texto)) {
                    return true;
                }

                return false;
            });
        });
    }
}