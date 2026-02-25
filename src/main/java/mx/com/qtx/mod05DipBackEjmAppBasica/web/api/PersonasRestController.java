package mx.com.qtx.mod05DipBackEjmAppBasica.web.api;

import jakarta.servlet.http.HttpServletRequest;
import mx.com.qtx.mod05DipBackEjmAppBasica.entidades.Persona;
import mx.com.qtx.mod05DipBackEjmAppBasica.web.IGestorPersonas;
import mx.com.qtx.mod05DipBackEjmAppBasica.web.PersonasController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonasRestController {
    private static Logger log = LoggerFactory.getLogger(PersonasRestController.class);

    private final IGestorPersonas gestorPersonas;

    public PersonasRestController(IGestorPersonas gestorPersonas) {
        this.gestorPersonas = gestorPersonas;
    }

    @GetMapping
    public List<Persona> listarTodas(HttpServletRequest req) {
        log.debug("PersonasRestController.listarTodas() Hilo[" + Thread.currentThread().threadId() + "], peticion " + req.getAttribute("nRequest"));

        return gestorPersonas.getPersonasTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Persona> obtenerPorId(@PathVariable int id,HttpServletRequest req) {
        log.debug("PersonasRestController.obtenerPorId() Hilo[" + Thread.currentThread().threadId() + "], peticion " + req.getAttribute("nRequest"));
        Persona persona = gestorPersonas.getPersona(id);
        return persona != null
                ? ResponseEntity.ok(persona)
                : ResponseEntity.notFound().build();
    }
}
