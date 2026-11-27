/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 *
 * @author Asus
 */
public class Curso implements Comparable<Curso> {

    private String nombre;
    private String areaTecnologia;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalTime horarioInicio;
    private LocalTime horarioFinal;
    private int cupo;
    private String estado;
    private String poblacionObjetivo;
    private String entidadSolicitante;
    private String codigo;
    private Persona myInstructor;
    private ArrayList<Participante> myParticipantes;
    private Laboratorio myLaboratorio;
    private ArrayList<EntregaRecursos> myEntregas;
    private boolean conciliado;

    public Curso(String nombre, String areaTecnologia, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horarioInicio,
            LocalTime horarioFinal, int cupo, String poblacionObjetivo, String entidadSolicitante,
            String codigo, Persona myInstructor, Laboratorio myLaboratorio) {
        this.nombre = nombre;
        this.areaTecnologia = areaTecnologia;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.horarioInicio = horarioInicio;
        this.horarioFinal = horarioFinal;
        this.cupo = cupo;
        this.estado = "Programado";
        this.poblacionObjetivo = poblacionObjetivo;
        this.entidadSolicitante = entidadSolicitante;
        this.codigo = codigo;
        this.myInstructor = myInstructor;
        this.myParticipantes = new ArrayList<>();
        this.myLaboratorio = myLaboratorio;
        this.myEntregas = new ArrayList<>();
        this.conciliado = false;
    }

    @Override
    public int compareTo(Curso otro) {
        return this.codigo.compareTo(((Curso) otro).getCodigo());
    }

    @Override
    public int hashCode() {
        return this.codigo.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return this.codigo.equals(((Curso) obj).getCodigo());
    }

    public String listarParticipantes() {
        String cad = "";
        if(myParticipantes.isEmpty()){
            return "No hay participantes asignados al curso";
        }
        for (Participante p : myParticipantes) {
            if (!p.getRol().toLowerCase().equals("externo")) {
                cad += "Cedula: " + p.getIdentificacion() + " Nombre: " + p.getNombre() + " Correo: " + p.getCorreo() + " Rol: " + p.getRol() + "\n";
            }else{
                cad += "Cedula: " + p.getIdentificacion() + " Nombre: " + p.getNombre() + " Correo: " + p.getCorreo() + " Rol: " + p.getRol() + " Nombre Entidad: "+p.getEntidadProcedencia()+"\n";
            }
        }
        return cad;
    }
    
    public String listarEntregas(){
        if(myEntregas.isEmpty()){
            return "No tiene entregas asignadas";
        }
        String cad = "";
        for(EntregaRecursos e: myEntregas){
            cad+= e.toString();
        }
        
        return cad;
    }

    public void agregarEntrega(EntregaRecursos e) {
        this.myEntregas.add(e);
    }

    public Curso() {
    }

    public ArrayList<EntregaRecursos> getMyEntregas() {
        return myEntregas;
    }

    public void setMyEntregas(ArrayList<EntregaRecursos> myEntregas) {
        this.myEntregas = myEntregas;
    }
    
    public Laboratorio getMyLaboratorio() {
        return myLaboratorio;
    }

    public void setMyLaboratorio(Laboratorio myLaboratorio) {
        this.myLaboratorio = myLaboratorio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isConciliado() {
        return conciliado;
    }

    public void setConciliado(boolean conciliado) {
        this.conciliado = conciliado;
    }
    
    public String getAreaTecnologia() {
        return areaTecnologia;
    }

    public void setAreaTecnologia(String areaTecnologia) {
        this.areaTecnologia = areaTecnologia;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(LocalTime horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public LocalTime getHorarioFinal() {
        return horarioFinal;
    }

    public void setHorarioFinal(LocalTime horarioFinal) {
        this.horarioFinal = horarioFinal;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPoblacionObjetivo() {
        return poblacionObjetivo;
    }

    public void setPoblacionObjetivo(String poblacionObjetivo) {
        this.poblacionObjetivo = poblacionObjetivo;
    }

    public String getEntidadSolicitante() {
        return entidadSolicitante;
    }

    public void setEntidadSolicitante(String entidadSolicitante) {
        this.entidadSolicitante = entidadSolicitante;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Persona getMyInstructor() {
        return myInstructor;
    }

    public void setMyInstructor(Persona myInstructor) {
        this.myInstructor = myInstructor;
    }

    public ArrayList<Participante> getMyParticipantes() {
        return myParticipantes;
    }

    public void setMyParticipantes(ArrayList<Participante> myParticipantes) {
        this.myParticipantes = myParticipantes;
    }

    @Override
    public String toString() {
        return "Curso{" + "nombre=" + nombre + ", areaTecnologia=" + areaTecnologia + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", horarioInicio=" + horarioInicio + ", horarioFinal=" + horarioFinal + ", cupo=" + cupo + ", estado=" + estado + ", poblacionObjetivo=" + poblacionObjetivo + ", entidadSolicitante=" + entidadSolicitante + ", codigo=" + codigo + ", myInstructor=" + myInstructor + ", myParticipantes=" + myParticipantes + '}';
    }

}
