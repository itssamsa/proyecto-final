package co.edu.uniquindio.proyectofinal.plataformadeenvios.modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Envio {
    private String idEnvio;
    private String idUsuario;
    private Direccion origen;
    private Direccion destino;
    private double pesoKg;
    private dimensiones;
    private double costo;
    private Estado estado;
    private LocalDate fechaCreacion;
    private LocalDate fechaEstimadoEntrega;
    private ArrayList<ServicioAdicional> servicioAdicional=new ArrayList<>();

}
