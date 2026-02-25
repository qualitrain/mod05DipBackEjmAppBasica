package mx.com.qtx.mod05DipBackEjmAppBasica.web.api;

import mx.com.qtx.mod05DipBackEjmAppBasica.entidades.Persona;
import mx.com.qtx.mod05DipBackEjmAppBasica.web.IGestorPersonas;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonasRestController {

    private final IGestorPersonas gestorPersonas;

    public PersonasRestController(IGestorPersonas gestorPersonas) {
        this.gestorPersonas = gestorPersonas;
    }

    @GetMapping
    public List<Persona> listarTodas() {

        return gestorPersonas.getPersonasTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Persona> obtenerPorId(@PathVariable int id) {
        Persona persona = gestorPersonas.getPersona(id);
        return persona != null
                ? ResponseEntity.ok(persona)
                : ResponseEntity.notFound().build();
    }
}
