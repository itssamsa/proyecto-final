package co.edu.uniquindio.proyectofinal.plataformadeenvios.factory;

import co.edu.uniquindio.proyectofinal.plataformadeenvios.modelo.EmpresaLogistica;
import co.edu.uniquindio.proyectofinal.plataformadeenvios.modelo.Usuario;
import co.edu.uniquindio.proyectofinal.plataformadeenvios.service.IModelFactoryService;

import java.util.List;

public class ModelFactory implements IModelFactoryService {

    // Singleton
    private static ModelFactory modelFactory;
    private EmpresaLogistica empresaLogistica;


    private ModelFactory() {
        empresaLogistica = EmpresaLogistica.getInstance("Plataforma de Envíos");
    }

    public static ModelFactory getInstance() {
        if (modelFactory == null) {
            modelFactory = new ModelFactory();
        }
        return modelFactory;
    }


    @Override
    public List<Usuario> obtenerUsuario() {
        return empresaLogistica.getUsuarios();
    }

    @Override
    public boolean agregarUsuario(Usuario usuario) {
        Usuario usuarioExistente = empresaLogistica.obtenerUsuario(usuario.getIdUsuario());
        if (usuarioExistente == null) {
            empresaLogistica.getUsuarios().add(usuario);
            return true;
        }
        return false;
    }

    @Override
    public boolean eliminarUsuario(String idUsuario) {
        Usuario usuario = empresaLogistica.obtenerUsuario(idUsuario);
        if (usuario != null) {
            empresaLogistica.getUsuarios().remove(usuario);
            return true;
        }
        return false;
    }

    public boolean verificarLogin(String idUsuario, String tipoUsuario) {
        if (tipoUsuario.equalsIgnoreCase("Usuario")) {
            return empresaLogistica.obtenerUsuario(idUsuario) != null;
        } else if (tipoUsuario.equalsIgnoreCase("Repartidor")) {
            return empresaLogistica.getRepartidors().stream()
                    .anyMatch(r -> r.getIdRepartidor().equals(idUsuario));
        } else if (tipoUsuario.equalsIgnoreCase("Admin")) {
            return idUsuario.equals("admin123");
        }
        return false;
    }

    public EmpresaLogistica getEmpresaLogistica() {
        return empresaLogistica;
    }
}
