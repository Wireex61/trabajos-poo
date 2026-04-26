package pe.edu.upeu.service;

import pe.edu.upeu.model.Vehiculo;
import pe.edu.upeu.repository.VehiculoRepository;
import java.util.List;

public class VehiculoServiceImp implements VehiculoService {

    // Obtenemos la instancia del repositorio
    VehiculoRepository vr = VehiculoRepository.getInstance();

    // Aplicamos el patrón Singleton idéntico a tu muestra
    private static VehiculoService instance = new VehiculoServiceImp();

    public static VehiculoService getInstance() {
        if (instance == null) {
            instance = new VehiculoServiceImp();
        }
        return instance;
    }

    @Override
    public void save(Vehiculo v) {
        vr.save(v);
    }

    @Override
    public List<Vehiculo> finAll() {
        // Lógica de tu muestra: si no hay datos, carga los de prueba
        if (vr.finAll().isEmpty()) {
            vr.cargarDatos();
        }
        return vr.finAll();
    }

    @Override
    public void update(Vehiculo v, int index) {
        vr.update(v, index);
    }

    @Override
    public void delete(int index) {
        vr.delete(index);
    }
}