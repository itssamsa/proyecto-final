package co.edu.uniquindio.proyectofinal.plataformadeenvios.modelo;

import java.util.ArrayList;

public class Repartidor {
    private String idRepartidor;
    private String nombre;
    private String telefono;
    private Disponibilidad disponibilidada;
    private ArrayList<String>  zonas=new ArrayList<>();
    private ArrayList<Envio> enviosAsignados=new ArrayList<>();
}
