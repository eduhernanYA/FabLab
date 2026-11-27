/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

/**
 *
 * @author Asus
 */
public class Inscripcion {

    private String numeroInscripcion;
    private String fecha;
    private Persona myParticipante;
    private Curso myCurso;
    private int porcentajeAsistencia;
    private double notaFinal;
    private String estado;
    private String certificacion;
    private String motivo;

    public Inscripcion(String numeroInscripcion, String fecha, Persona myParticipante, Curso myCurso) {
        this.numeroInscripcion = numeroInscripcion;
        this.fecha = fecha;
        this.myParticipante = myParticipante;
        this.myCurso = myCurso;
        this.porcentajeAsistencia = 0;
        this.notaFinal = 0.0;
        this.estado = "Inscrito";
        this.certificacion = "Pendiente";
        this.motivo = "";
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getNumeroInscripcion() {
        return numeroInscripcion;
    }

    public void setNumeroInscripcion(String numeroInscripcion) {
        this.numeroInscripcion = numeroInscripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Persona getMyParticipante() {
        return myParticipante;
    }

    public void setMyParticipante(Persona myParticipante) {
        this.myParticipante = myParticipante;
    }

    public Curso getMyCurso() {
        return myCurso;
    }

    public void setMyCurso(Curso myCurso) {
        this.myCurso = myCurso;
    }

    public int getPorcentajeAsistencia() {
        return porcentajeAsistencia;
    }

    public void setPorcentajeAsistencia(int porcentajeAsistencia) {
        this.porcentajeAsistencia = porcentajeAsistencia;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCertificacion() {
        return certificacion;
    }

    public void setCertificacion(String certificacion) {
        this.certificacion = certificacion;
    }

    public void evaluarCertificacion() {
        boolean asistenciaOk = this.porcentajeAsistencia >= 80;
        boolean notaOk = this.notaFinal >= 3.0;

        if (asistenciaOk && notaOk) {
            this.certificacion = "CERTIFICADO";
            this.estado = "Aprobado";
            this.motivo = "";
        } else {
            this.certificacion = "NO CERTIFICADO";
            this.estado = "No aprobado";
            if (!asistenciaOk && !notaOk) {
                this.motivo = "Asistencia y nota insuficientes";
            } else if (!asistenciaOk) {
                this.motivo = "Asistencia insuficiente";
            } else {
                this.motivo = "Nota insuficiente";
            }
        }
    }
}
