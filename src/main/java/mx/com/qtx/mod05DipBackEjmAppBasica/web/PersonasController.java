package mx.com.qtx.mod05DipBackEjmAppBasica.web;

import jakarta.servlet.http.HttpServletRequest;
import mx.com.qtx.mod05DipBackEjmAppBasica.entidades.Persona;
import mx.com.qtx.mod05DipBackEjmAppBasica.persistencia.GestorBD_MySQL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class PersonasController {
    private static Logger log = LoggerFactory.getLogger(PersonasController.class);

    private final IGestorPersonas gestorPersonas;

    public PersonasController(IGestorPersonas gestorPersonas) {
        log.debug("PersonasController.PersonasController");
        this.gestorPersonas = gestorPersonas;
    }

    @GetMapping({"/", "/index"})
    public String index(HttpServletRequest req) {
        log.debug("PersonasController.index() Hilo[" + Thread.currentThread().threadId() + "], peticion " + req.getAttribute("nRequest"));

        return "redirect:/personas";
    }

    @GetMapping("/personas")
    public String consulta(Model model,HttpServletRequest req) {
        log.debug("PersonasController.consulta() Hilo[" + Thread.currentThread().threadId() + "], peticion " + req.getAttribute("nRequest"));
        return "consulta";
    }

    @GetMapping("/personas/consulta")
    public String consultaBack(Model model,HttpServletRequest req) {
        log.debug("PersonasController.consultaBack() Hilo[" + Thread.currentThread().threadId() + "], peticion " + req.getAttribute("nRequest"));
        return "consulta";
    }

    @GetMapping("/personas/todas")
    public String listarTodas(Model model,HttpServletRequest req) {
        log.debug("PersonasController.listarTodas() Hilo[" + Thread.currentThread().threadId() + "], peticion " + req.getAttribute("nRequest"));
        List<Persona> personas = gestorPersonas.getPersonasTodas();
        model.addAttribute("personas", personas);
        return "lista";
    }

    @GetMapping("/personas/{id}")
    public String obtenerPorId(@PathVariable int id, Model model, HttpServletRequest req) {
        log.debug("PersonasController.obtenerPorId() Hilo[" + Thread.currentThread().threadId() + "], peticion " + req.getAttribute("nRequest"));
        Persona persona = gestorPersonas.getPersona(id);
        if (persona == null) {
            model.addAttribute("mensaje", "No existe una persona con ese ID");
            return "consulta";
        }
        model.addAttribute("persona", persona);
        return "crud";
    }

    @PostMapping("/personas")
    public String postPersonas(HttpServletRequest req) {
        log.debug("PersonasController.postPersonas() Hilo[" + Thread.currentThread().threadId() + "], peticion " + req.getAttribute("nRequest"));

        return "redirect:/personas";
    }
}
