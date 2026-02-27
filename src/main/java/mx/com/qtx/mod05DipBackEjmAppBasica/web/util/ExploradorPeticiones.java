package mx.com.qtx.mod05DipBackEjmAppBasica.web.util;

import jakarta.servlet.FilterRegistration;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletRegistration;
import jakarta.servlet.http.HttpServletRequest;
import mx.com.qtx.mod05DipBackEjmAppBasica.web.monitoreo.EscuchaPeticiones;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class ExploradorPeticiones {
    private static Logger log = LoggerFactory.getLogger(ExploradorPeticiones.class);
    public static void mostrarCabecerasHttpConValores(HttpServletRequest req) {

        System.out.println("\nCabecerasHttp y Contenido");
        System.out.println("req.getCharacterEncoding() = " + req.getCharacterEncoding());
        System.out.println("req.getContentType() = " + req.getContentType());
        System.out.println("req.getContentLength() = " + req.getContentLength());
        System.out.println("req.getContentLengthLong() = " + req.getContentLengthLong());
        System.out.println("req.getLocale() = " + req.getLocale());
        System.out.println("req.getLocales() = " + Collections.list(req.getLocales()));

        List<String> lstHeadersHttp = new ArrayList<>();
        Enumeration<String> enumCabecerasHttp = req.getHeaderNames();
        while(enumCabecerasHttp.hasMoreElements()){
            lstHeadersHttp.add(enumCabecerasHttp.nextElement());
        }
        lstHeadersHttp.stream()
                .sorted()
                .forEach(cabI->System.out.printf("-%20s : %s%n",cabI, req.getHeader(cabI)));
        System.out.println("n headers Http = " + lstHeadersHttp.size());
    }

    public static void mostrarDatosAgente(HttpServletRequest req) {
        // ============ INFORMACIÓN DE CLIENTE ============
        System.out.println("\nDatos Agente");
        System.out.println("req.getRemoteAddr() = " + req.getRemoteAddr());
        System.out.println("req.getRemoteHost() = " + req.getRemoteHost());
        System.out.println("req.getRemotePort() = " + req.getRemotePort());
    }

    public static void mostrarDatosServidor(HttpServletRequest req) {
        System.out.println("\nDatos Servidor");
        System.out.println("req.getServerName() = " + req.getServerName());
        System.out.println("req.getServerPort() = " + req.getServerPort());
        System.out.println("req.getLocalName() = " + req.getLocalName());
        System.out.println("req.getLocalAddr() = " + req.getLocalAddr());
        System.out.println("req.getLocalPort() = " + req.getLocalPort());
        System.out.println("req.getScheme() = " + req.getScheme());
        System.out.println("req.getProtocol() = " + req.getProtocol());
        System.out.println("req.isSecure() = " + req.isSecure());
    }

    public static void mostrarTodoslosRecursos(ServletContext ctx) {
        mostrarRecursosRecursivamente(ctx,"/");
    }

    private static void mostrarRecursosRecursivamente(ServletContext ctx, String raiz) {
        Set<String> setRecursos = ctx.getResourcePaths(raiz);
        for(String recursoI:setRecursos){
            System.out.printf("     • %s%n", recursoI);
            if(recursoI.endsWith("/"))
                mostrarRecursosRecursivamente(ctx,recursoI);
        }

    }

    public static void mostrarServletsRegistrados(ServletContext ctx) {
        log.debug("1. 🚀 SERVLETS REGISTRADOS");
        Map<String, ? extends ServletRegistration> servlets = ctx.getServletRegistrations();

        if (servlets == null || servlets.isEmpty()) {
            log.debug("   No hay servlets registrados programáticamente");
            return;
        }

        servlets.forEach((nombreServlet, reg) -> {
            log.debug(String.format("   📌 %s", nombreServlet) );
            log.debug(String.format("      Clase: %s", reg.getClassName()) );
            log.debug(String.format("      Mappings: %s", reg.getMappings()) );
        });
    }

    public static void mostrarFiltrosRegistrados(ServletContext ctx) {
        log.debug("2. 🚀 FILTROS REGISTRADOS");
        Map<String, ? extends FilterRegistration> filtros = ctx.getFilterRegistrations();

        if (filtros == null || filtros.isEmpty()) {
            log.debug("   No hay filtros registrados programáticamente");
            return;
        }

        filtros.forEach((nombreFiltro, reg) -> {
            log.debug(String.format("   📌 %s", nombreFiltro) );
            log.debug(String.format("      Clase: %s", reg.getClassName()) );
            log.debug(String.format("      Mappings: %s", reg.getUrlPatternMappings()) );
        });
    }

    public static void mostraParametrosPeticion(HttpServletRequest req) {
        Enumeration<String> nombresParametros = req.getParameterNames();
        System.out.println("\n---- Parámetros en la Petición -----");
        System.out.println("req.getQueryString() = " + req.getQueryString());
        while(nombresParametros.hasMoreElements()){
            String nombreI = nombresParametros.nextElement();
            System.out.printf("%20s : %s%n", nombreI, req.getParameter(nombreI));
        }
    }

    public static String getDescripcionPeticion(HttpServletRequest req){
        String verboHttp = req.getMethod();
        String url = req.getRequestURL().toString();
        String queryString = req.getQueryString();
        if(queryString != null){
            url += "?" + queryString;
        }
        return verboHttp + " " + url;
    }

    public static int getNatributosPeticion(HttpServletRequest req){
        Enumeration<String> nomsAttr = req.getAttributeNames();
        int nAttribs = 0;
        while(nomsAttr.hasMoreElements()){
            nomsAttr.nextElement();
            nAttribs++;
        }
        return nAttribs;
    }

    public static String getNomsAtributos(HttpServletRequest req){
        Enumeration<String> nomsAttr = req.getAttributeNames();
        List<String> lstNomsAttrs = new ArrayList<>();
        while(nomsAttr.hasMoreElements()){
            lstNomsAttrs.add(nomsAttr.nextElement());
        }
        return lstNomsAttrs.stream().collect(Collectors.joining(","));
    }
}
