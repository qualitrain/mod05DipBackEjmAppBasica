package mx.com.qtx.mod05DipBackEjmAppBasica.web.monitoreo;

import jakarta.servlet.ServletRequestAttributeEvent;
import jakarta.servlet.ServletRequestAttributeListener;
import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpServletRequest;
import mx.com.qtx.mod05DipBackEjmAppBasica.web.util.ExploradorPeticiones;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

@Component
@WebListener
public class EscuchaPeticiones implements ServletRequestListener, ServletRequestAttributeListener {
    private static Logger log = LoggerFactory.getLogger(EscuchaPeticiones.class);
    private static AtomicLong nPeticion = new AtomicLong();

    public EscuchaPeticiones() {
        log.debug("EscuchaPeticiones.EscuchaPeticiones");
    }

    @Override
    public void requestInitialized(ServletRequestEvent sre) {
        long nRequest = nPeticion.addAndGet(1);
        HttpServletRequest req = (HttpServletRequest) sre.getServletRequest();
        String descripcionPeticion = "[" + nRequest + "] " + ExploradorPeticiones.getDescripcionPeticion(req);
        req.setAttribute("nRequest" , nRequest);
        log.debug("EscuchaPeticiones.requestInitialized " + descripcionPeticion
                + " Hilo [" + Thread.currentThread().threadId() + "]");
        if(nRequest == 1L){
            log.debug("clase que implementa HttpServletRequest:" + req.getClass().getName());
            ExploradorPeticiones.mostrarServletsRegistrados(sre.getServletContext());
            ExploradorPeticiones.mostrarFiltrosRegistrados(sre.getServletContext());
        }
    }

    @Override
    public void attributeAdded(ServletRequestAttributeEvent srae) {
        HttpServletRequest req = (HttpServletRequest)srae.getServletRequest();
        String descRequest = ExploradorPeticiones.getDescripcionPeticion(req);
        String nomAtributo = String.format("%-80s", srae.getName());
        String tipoAtributo = String.format("%-40s", srae.getValue().getClass().getSimpleName());
        String componente = String.format("%-30s",srae.getSource().getClass().getSimpleName());
        log.debug(componente + " ha agregado el atributo " + nomAtributo + " de tipo " + tipoAtributo + " a " + descRequest);
    }

    @Override
    public void requestDestroyed(ServletRequestEvent sre) {
        log.debug("EscuchaPeticiones.requestDestroyed: [" + sre.getServletRequest().getAttribute("nRequest") + "]");
    }
}
