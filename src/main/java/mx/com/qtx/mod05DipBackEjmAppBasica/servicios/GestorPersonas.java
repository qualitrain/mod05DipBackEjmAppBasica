package mx.com.qtx.mod05DipBackEjmAppBasica.servicios;

import mx.com.qtx.mod05DipBackEjmAppBasica.entidades.Persona;
import mx.com.qtx.mod05DipBackEjmAppBasica.web.IGestorPersonas;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GestorPersonas implements IGestorPersonas {

    private final IGestorBD gestorBD;

    public GestorPersonas(IGestorBD gestorBD) {

        this.gestorBD = gestorBD;
    }

    @Override
    public Persona getPersona(int id) {
        try {
            return gestorBD.leerPersonaXID(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Persona> getPersonasTodas() {
        try {
            return gestorBD.getPersonasTodas();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
