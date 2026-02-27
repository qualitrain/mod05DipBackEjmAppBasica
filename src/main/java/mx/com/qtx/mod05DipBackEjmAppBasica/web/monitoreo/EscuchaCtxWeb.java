package mx.com.qtx.mod05DipBackEjmAppBasica.web.monitoreo;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EscuchaCtxWeb implements ServletContextListener {
    private static Logger log = LoggerFactory.getLogger(EscuchaCtxWeb.class);

    public EscuchaCtxWeb() {
        log.debug("EscuchaCtxWeb.EscuchaCtxWeb()");
    }

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        log.debug("EscuchaCtxWeb.contextInitialized(" + sce.toString() + ")");
        ServletContextListener.super.contextInitialized(sce);
        ServletContext ctx = sce.getServletContext();
    }
}
