package mx.com.qtx.mod05DipBackEjmAppBasica.web.monitoreo;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import mx.com.qtx.mod05DipBackEjmAppBasica.web.util.ExploradorPeticiones;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

public class FiltroMonitoreoGral implements Filter {
    private static Logger log = LoggerFactory.getLogger(FiltroMonitoreoGral.class);
    private static AtomicLong nPeticion = new AtomicLong();

    public FiltroMonitoreoGral() {
        log.debug("FiltroMonitoreoGral.FiltroMonitoreoGral");
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.debug("FiltroMonitoreoGral.init");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        long nRequest = nPeticion.addAndGet(1);
        log.debug("FiltroMonitoreoGral.doFilter");
        HttpServletRequest req = (HttpServletRequest) request;

        String descripcionPeticion = "[" + nRequest + "] " + ExploradorPeticiones.getDescripcionPeticion(req);
        log.debug("ANTES de procesar petición " + descripcionPeticion);
        log.debug("Thread.currentThread().threadId() = " + Thread.currentThread().threadId());

        String descripcionAtributos = getDescripcionAtributos(req);
        log.debug(descripcionAtributos);

        HttpServletRequestWrapper wrapperReq = new HttpServletRequestWrapper(req);
        chain.doFilter(wrapperReq,response);

        log.debug("DESPUES de procesar petición " + descripcionPeticion);
        descripcionAtributos = getDescripcionAtributos(req);
        log.debug(descripcionAtributos);
    }

    private static String getDescripcionAtributos(HttpServletRequest req) {
        int nAtributos = ExploradorPeticiones.getNatributosPeticion(req);
        String nomsAtributos = ExploradorPeticiones.getNomsAtributos(req);
        String descripcionAtributos = "La peticion tiene " + nAtributos + " atributos";
        if(nAtributos > 0){
            descripcionAtributos += " [" + nomsAtributos + "]";
        }
        return descripcionAtributos;
    }

    @Override
    public void destroy() {
        log.debug("FiltroMonitoreoGral.destroy");
    }
}
