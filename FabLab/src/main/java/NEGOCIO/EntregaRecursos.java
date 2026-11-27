/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

/**
 *
 * @author Asus
 */
public class EntregaRecursos {

    private int cantEntregada;
    private int cantDisponible;
    private int cantDañada;
    private int cantPerdida;
    private Recurso myRecurso;
    private Curso myCurso;

    public EntregaRecursos(Recurso myRecurso, Curso myCurso, int cantEntregada) {
        this.myRecurso = myRecurso;
        this.myCurso = myCurso;
        this.cantEntregada = cantEntregada;
        this.cantDañada = 0;
        this.cantPerdida = 0;
        this.cantDisponible = cantEntregada;
    }

    //mensaje para la entrega
    public String mensajeEntrega() {
        return this.myRecurso.getDescripcion() + ": " + this.cantEntregada;
    }
    
    public String listarRecursos(){
        return "codigoRecurso: "+this.myRecurso.getIdentificacion()+" Nombre: "+this.myRecurso.getDescripcion()+" tipo: "+this.myRecurso.getTipoRecurso()+" Total Entregado: "+this.cantEntregada+" Disponibles: "+this.cantDisponible+"\n";
    }
    
    
    public int getCantEntregada() {
        return cantEntregada;
    }

    public void setCantEntregada(int cantEntregada) {
        this.cantEntregada = cantEntregada;
    }

    public int getCantDisponible() {
        return cantDisponible;
    }

    public void setCantDisponible(int cantDisponible) {
        this.cantDisponible = cantDisponible;
    }

    public int getCantDañada() {
        return cantDañada;
    }

    public void setCantDañada(int cantDañada) {
        this.cantDañada = cantDañada;
    }

    public int getCantPerdida() {
        return cantPerdida;
    }

    public void setCantPerdida(int cantPerdida) {
        this.cantPerdida = cantPerdida;
    }

    public Recurso getMyRecurso() {
        return myRecurso;
    }

    public void setMyRecurso(Recurso myRecurso) {
        this.myRecurso = myRecurso;
    }

    public Curso getMyCurso() {
        return myCurso;
    }

    public void setMyCurso(Curso myCurso) {
        this.myCurso = myCurso;
    }

    @Override
    public String toString() {
        return "codigoRecurso: "+this.myRecurso.getIdentificacion()+" Nombre: "+this.myRecurso.getDescripcion()+" tipo: "+this.myRecurso.getTipoRecurso()+" Total Entregado: "+this.cantEntregada+" Disponibles: "+this.cantDisponible+"\n";
    }

}
