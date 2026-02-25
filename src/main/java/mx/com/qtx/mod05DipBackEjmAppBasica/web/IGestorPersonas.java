package mx.com.qtx.mod05DipBackEjmAppBasica.web;

import mx.com.qtx.mod05DipBackEjmAppBasica.entidades.Persona;

import java.util.List;

public interface IGestorPersonas {
    Persona getPersona(int id);

    List<Persona> getPersonasTodas();
}
