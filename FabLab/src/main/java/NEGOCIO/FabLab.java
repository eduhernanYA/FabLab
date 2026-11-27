/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;


/*
 * ==================================================================
 *  CALIFICACIÓN PRIMER AVANCE (ESTRUCTURA) - POO 2026-2 - FABLAB UFPS
 * ==================================================================
 *  Estudiantes (códigos): 1152706, 1152711
 *
 *  RÚBRICA (escala 0.0 - 5.0):
 *   C1. Clase contenedora FabLab: colecciones y firmas de servicios RF1-RF7: 0.30 / 0.7
 *        Tiene arreglos de laboratorios, entregas, personas e inscripciones, pero no se crean en el
 *        constructor y no hay arreglo de cursos. Las firmas de RF están, pero sin parámetros.
 *   C2. Clases del negocio y atributos según el enunciado: 1.30 / 1.5
 *        Laboratorio (0.3) y Recurso (0.3) completos. Persona tiene los datos pero mezcla los roles
 *        (0.2). Curso (0.25) e Inscripción (0.25) tienen sus atributos pero no tienen constructor.
 *   C3. Relaciones OO: herencia, todo/parte, clases de asociación, asociaciones: 0.75 / 1.2
 *        No hay herencia (0). Todo/parte Laboratorio-Recurso (0.3). Inscripción (0.1).
 *        EntregaRecursos une curso y recurso con cantidades, pero solo la guarda FabLab y Curso no
 *        conoce ni sus entregas ni su laboratorio (0.15). Curso-Instructor sí; Curso-Laboratorio
 *        solo desde Laboratorio (0.2).
 *   C4. Encapsulamiento, constructores y buenas prácticas: 0.25 / 0.6
 *        Curso e Inscripción no tienen constructor ni getters/setters. Los setters de arreglos
 *        exponen la estructura interna.
 *   C5. Capa de presentación (Swing) con estructura visual y conectada al negocio sin lógica: 0.10 / 1.0
 *        Solo hay un menú con 6 botones de los RF, sin acciones, y un panel vacío (0.1). No hay
 *        ningún formulario con campos y FabLab no está conectado.
 *
 *  NOTA FINAL: 2.7 / 5.0
 *
 *  OBSERVACIONES / POR MEJORAR:
 *   - HERENCIA: no existe. Persona tiene vinculación, tipoPoblacion y entidadProcedencia, que son
 *     datos del participante. Por qué está mal: cuando se cree un instructor, esos atributos quedan
 *     vacíos o sin sentido. Además, Curso.myInstructor es de tipo Persona, así que se podría
 *     asignar un participante como instructor. Y la regla 'el instructor no puede tener dos cursos
 *     a la misma hora' no tiene una clase donde vivir. Cómo debe ser: Persona (id, nombre, correo,
 *     teléfono) como padre, Participante extends Persona (vinculación, población, entidad) e
 *     Instructor extends Persona.
 *   - RECURSOS ASIGNADOS AL CURSO: EntregaRecursos tiene la idea correcta (curso, recurso,
 *     cantidades), pero solo se guarda en un arreglo de FabLab, y Curso no conoce ni sus entregas
 *     ni su laboratorio. Por qué está mal: para iniciar un curso hay que tomar los recursos del
 *     laboratorio DE ESE CURSO, pero desde el Curso no se puede llegar a su laboratorio. Para
 *     cerrar el curso hay que buscar sus entregas recorriendo todas las entregas del sistema. Cómo
 *     debe ser: Curso con referencia a su Laboratorio y con su propio arreglo de EntregaRecursos.
 *   - CURSO E INSCRIPCIÓN: solo declaran atributos, sin constructor ni getters/setters. Por qué
 *     está mal: no se puede crear un curso con sus datos ni leerlos desde otra clase, así que
 *     FabLab no podría trabajar con ellos.
 *   - FABLAB: los arreglos se declaran pero no se crean en el constructor (quedan en null y
 *     fallarían al usarlos), y no hay arreglo de cursos. Las firmas de RF no tienen parámetros (ej.
 *     programarCurso()): cada servicio debe declarar qué datos recibe (código, nombre, laboratorio,
 *     instructor, etc.).
 *   - ENCAPSULAMIENTO: setMyRecursos() y setMyCursos() permiten reemplazar el arreglo completo del
 *     laboratorio desde afuera.
 *   - VENTANAS: solo hay un menú con botones que no hacen nada y un panel vacío. Faltan los
 *     formularios de cada RF con su estructura visual (etiquetas, campos, listas, botones,
 *     JTextArea para informes), y la ventana principal debe crear FabLab.
 *   - ANOTACIÓN (no afecta la nota): el proyecto está duplicado (FabLab/ y FabLab/FabLab/FabLab/)
 *     con versiones diferentes. Se calificó la interna, que es la más completa.
 *   - ANOTACIÓN (no afecta la nota): hay un comentario informal dentro de FabLab ('eduar trate de
 *     no tocar...').
 * ==================================================================
 * 
 */
/**
 *
 * @author Asus
 */
public class FabLab {

    private Laboratorio[] myLaboratorio;
    private TreeSet<Curso> myCursos;
    private HashSet<Persona> myPersonas;
    private ArrayList<Recurso> myInventario;
    private ArrayList<Inscripcion> myInscripciones;
    private int contadorInscripcion = 1;

    // private Inscripcion[] myInscripciones; 
    /*
    *RF1: Iniciar FABLAB
    *RF2. Programar un curso de formación
    *RF3. Gestionar la inscripción de participantes
    *RF4. Preparar e iniciar un curso mediante entrega de recursos
    *RF5. Cerrar el curso y conciliar los recursos utilizados
    *RF6. Finalizar la formación y determinar la certificación
    *RF7. Consultas e informes de control
     */
    public FabLab() {
        this.myLaboratorio = new Laboratorio[5];
        this.myCursos = new TreeSet<>();
        this.myInventario = new ArrayList<>();
        this.myPersonas = new HashSet<>();
        this.myInscripciones = new ArrayList<>();
        this.iniciarRecursos();

    }

    private void iniciarRecursos() {
        this.recursosIniciales();
        this.crearLaboratorios();
        this.crearInstructoresIniciales();
    }

    //RF1
    private void crearLaboratorios() {
        ArrayList<Recurso> recursosDrones = new ArrayList<>(this.myInventario.subList(0, 3));
        ArrayList<Recurso> recursosRealidad = new ArrayList<>(this.myInventario.subList(3, 5));
        ArrayList<Recurso> recursosImpresion = new ArrayList<>(this.myInventario.subList(5, 7));
        ArrayList<Recurso> recursosInternet = new ArrayList<>(this.myInventario.subList(7, 10));
        ArrayList<Recurso> recursosContenido = new ArrayList<>(this.myInventario.subList(10, 15));
        this.myLaboratorio[0] = new Laboratorio(recursosDrones, "LO1", "Drones", "DISPONIBLE", 20);
        this.myLaboratorio[1] = new Laboratorio(recursosRealidad, "LO2", "Realidad aumentada", "DISPONIBLE", 18);
        this.myLaboratorio[2] = new Laboratorio(recursosImpresion, "LO3", "Impresion 3d", "DISPONIBLE", 15);
        this.myLaboratorio[3] = new Laboratorio(recursosInternet, "LO4", "Internet de las cosas", "DISPONIBLE", 24);
        this.myLaboratorio[4] = new Laboratorio(recursosContenido, "LO5", "Contenidos digitales", "DISPONIBLE", 20);
    }

    private void recursosIniciales() {

        this.myInventario.add(new Recurso("DR-01", "Dron de formacion", "Equipo", 1500000, 6));
        this.myInventario.add(new Recurso("DR-02", "Control remoto", "Equipo", 450000, 6));
        this.myInventario.add(new Recurso("DR-03", "Bateria recargable", "Equipo", 350000, 12));
        this.myInventario.add(new Recurso("RA-01", "Visor de realidad aumentada", "Equipo", 1800000, 10));
        this.myInventario.add(new Recurso("RA-02", "Tablet de apoyo", "Equipo", 900000, 10));
        this.myInventario.add(new Recurso("I3-01", "Impresora 3D", "Equipo", 2800000, 6));
        this.myInventario.add(new Recurso("I3-02", "Filamento PLA", "Material", 90000, 20));
        this.myInventario.add(new Recurso("IO-01", "Kit arduino", "Equipo", 180000, 20));
        this.myInventario.add(new Recurso("IO-02", "Kit de sensores", "Equipo", 120000, 20));
        this.myInventario.add(new Recurso("IO-03", "Protoboard", "Equipo", 30000, 20));
        this.myInventario.add(new Recurso("CD-01", "Camara digital", "Equipo", 3200000, 6));
        this.myInventario.add(new Recurso("CD-02", "Microfono inalambrico", "Equipo", 650000, 8));
        this.myInventario.add(new Recurso("CD-03", "Kit de iluminacion LED", "Equipo", 750000, 8));
        this.myInventario.add(new Recurso("CD-04", "Tripode para camara", "Equipo", 280000, 6));
        this.myInventario.add(new Recurso("CD-05", "Tableta digitalizadora", "Equipo", 550000, 10));
    }

    //METODO PARA INSTRUCTORES INICIALES
    private void crearInstructoresIniciales() {
        this.myPersonas.add(new Persona("1090111111", "Carlos Pérez", "carlos.perez@ufps.edu.co",
                "3101111111", "UFPS", "Instructor", "FABLAB UFPS"));
        this.myPersonas.add(new Persona("1090222222", "Laura Gómez", "laura.gomez@ufps.edu.co",
                "3102222222", "UFPS", "Instructor", "FABLAB UFPS"));
        this.myPersonas.add(new Persona("1090333333", "Andrés Ramírez", "andres.ramirez@ufps.edu.co",
                "3103333333", "UFPS", "Instructor", "FABLAB UFPS"));
    }

    /* public String programarCurso(String codigo, String nombre, String area, String fechaInicio, String fechaFin,
            String horaInicio, String horaFin, int cupo, String poblacion, String entidad, String idInstructor, String codLab) {
        if (this.buscarCurso(codigo) != null) {
            return "Ya existe un curso con ese codigo";
        }

        String resultado = this.validarLaboratorio(codLab, area, cupo);
        if (!resultado.equals("OK")) {
            return resultado;
        }

        if (this.buscarPersona(idInstructor) == null) {
            return "El instructor no existe";
        }
        return "Su curso ha sido registrado exitosamente";

    }
        
     */
    public Laboratorio buscarLaboratorio(String codigo) {
        if (this.myLaboratorio != null) {
            for (int i = 0; i < this.myLaboratorio.length; i++) {
                if (this.myLaboratorio[i].getCodigo().equals(codigo)) {
                    return this.myLaboratorio[i];
                }
            }
        }
        return null;
    }

    public Curso buscarCurso(String codigo) {
        for (Curso c : this.myCursos) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public Persona buscarPersona(String cedula) {
        for (Persona p : this.myPersonas) {
            if (p.getIdentificacion().equals(cedula)) {
                return p;
            }
        }
        return null;
    }

    /* public String validarLaboratorio(String codigo, String area, int cupo) {
        Laboratorio l = this.buscarLaboratorio(codigo);

        if (l == null) {
            return "El laboratorio no existe";
        }
        if (!l.getEstado().equals("DISPONIBLE")) {
            return "El laboratorio no esta disponible";
        }
        if (!l.getTipo().equals(area)) {
            return "El laboratorio no corresponde al area";
        }
        if (l.getCapacidadMaxima() < cupo) {
            return "El cupo supera la capacidad";
        }
        return "OK";
    }
     /*
 /*
    private void asignarRecursosIniciales(){
        this.myLaboratorio[0].agregarRecursos(this.myInventario.get(0));
        this.myLaboratorio[0].agregarRecursos(this.myInventario.get(1));
        this.myLaboratorio[0].agregarRecursos(this.myInventario.get(2));
        this.myLaboratorio[1].agregarRecursos(this.myInventario.get(3));
        this.myLaboratorio[1].agregarRecursos(this.myInventario.get(4));
        this.myLaboratorio[2].agregarRecursos(this.myInventario.get(5));
        this.myLaboratorio[2].agregarRecursos(this.myInventario.get(6));
        this.myLaboratorio[3].agregarRecursos(this.myInventario.get(7));
        this.myLaboratorio[3].agregarRecursos(this.myInventario.get(8));
        this.myLaboratorio[3].agregarRecursos(this.myInventario.get(9));
        this.myLaboratorio[4].agregarRecursos(this.myInventario.get(10));
        this.myLaboratorio[4].agregarRecursos(this.myInventario.get(11));
        this.myLaboratorio[4].agregarRecursos(this.myInventario.get(12));
        this.myLaboratorio[4].agregarRecursos(this.myInventario.get(13));
        this.myLaboratorio[4].agregarRecursos(this.myInventario.get(14));
    }
     */
 /*public String listarRecursos() {
        String cad = "";
        for (Recurso r : this.myInventario) {
            //  cad += r.getIdentificacion()+"\n"+r.getDescripcion()+"\n"+r.getTipoRecurso()+"\n"+r.getCantidad()+"\n"+r.getValorUnitario()+"\n"+"-----------------------------"+"\n";
            cad += r.toString() + "\n" + "-------------------------------------------------" + "\n";
        }
        return cad;
    }
     */
    public String listarLaboratorios(LocalTime horaInicio, LocalTime horaFinal, LocalDate fechaInicio, LocalDate fechaFinal) {
        String cad = "";
        for (Laboratorio l : this.myLaboratorio) {
            if (disponibilidadLaboratorio(l, horaInicio, horaFinal, fechaInicio, fechaFinal) && l.getEstado().equals("DISPONIBLE")) {
                cad += l.getCodigo() + " - " + l.getTipo() + "/";
            }
        }
        return cad;
    }

    private boolean disponibilidadLaboratorio(Laboratorio myCLaboratorio, LocalTime horaInicio, LocalTime horaFinal,
            LocalDate fechaInicio, LocalDate fechaFinal) {
        if (myLaboratorio != null) {
            for (Curso c : myCursos) {
                if (c.getMyLaboratorio().getCodigo().equals(myCLaboratorio.getCodigo())) {
                    if (horaInicio.isBefore(c.getHorarioFinal())
                            && horaFinal.isAfter(c.getHorarioInicio())
                            && !fechaInicio.isAfter(c.getFechaFin())
                            && !fechaFinal.isBefore(c.getFechaInicio())) {

                        return false;
                    }
                }
            }
        } else {
            return true;
        }
        return true;
    }

    public String listarInstructor(LocalTime horaInicio, LocalTime horaFinal, LocalDate fechaInicio, LocalDate fechaFinal) {
        String cad = "";
        for (Persona p : this.myPersonas) {
            if (p.getRol().equals("Instructor")) {
                if (disponibilidadInstructor(p, horaInicio, horaFinal, fechaInicio, fechaFinal)) {
                    cad += p.getIdentificacion() + " - " + p.getNombre() + "/";
                }
            }
        }
        return cad;
    }

    private boolean disponibilidadInstructor(Persona p, LocalTime horaInicio, LocalTime horaFinal, LocalDate fechaInicio,
            LocalDate fechaFinal) {
        if (myCursos != null) {
            for (Curso c : this.myCursos) {
                if (p.getIdentificacion().equals(c.getMyInstructor().getIdentificacion())) {
                    //verificacion de si se cruzan
                    if (horaInicio.isBefore(c.getHorarioFinal())
                            && horaFinal.isAfter(c.getHorarioInicio())
                            && !fechaInicio.isAfter(c.getFechaFin())
                            && !fechaFinal.isBefore(c.getFechaInicio())) {

                        return false;
                    }
                }
            }
        } else {
            return true;
        }
        return true;
    }

    public String listarTipoPoblaciones() {
        String cad = "";
        cad = "General/Vulnerable/Empresarial";
        return cad;
    }

    public String crearCurso(String codigo, String nombre, LocalDate fechaInicio, LocalDate fechaFinal, LocalTime horaInicio,
            LocalTime horaFinal, String laboratorio, String instructor, int capacidadMax, String entidadSolicitante, String poblacionObj) {
        String cad = "";
        poblacionObj = poblacionObj.trim();
        if (this.buscarCurso(codigo) != null) {
            return "Ya existe un curso con ese codigo";
        }
        String codigoLab = laboratorio.split(" - ")[0];
        String areaCurso = laboratorio.split(" - ")[1];
        Laboratorio myCLaboratorio = this.buscarLaboratorio(codigoLab);
        String codigoInstructor = instructor.split(" - ")[0];
        Persona myInstructor = this.buscarPersona(codigoInstructor);

        if (!this.verificarCapacidadMaxima(capacidadMax, myCLaboratorio)) {
            return "la capacidad maxima establecida es mayor a la del laboratorio";
        }

        this.myCursos.add(new Curso(nombre, areaCurso, fechaInicio, fechaFinal, horaInicio, horaFinal, capacidadMax,
                poblacionObj, entidadSolicitante, codigo, myInstructor, myCLaboratorio));

        cad = "CURSO PROGRAMADO" + "\n"
                + "Codigo: " + codigo + "\n"
                + "Nombre: " + nombre + "\n"
                + "Laboratorio: " + myCLaboratorio.getCodigo() + " - " + myCLaboratorio.getTipo() + "\n"
                + "Instructor: " + myInstructor.getIdentificacion() + " - " + myInstructor.getNombre() + "\n"
                + "Fecha: " + fechaInicio.toString() + " - " + fechaFinal.toString() + "\n"
                + "Horario: " + horaInicio.toString() + " - " + horaFinal.toString() + "\n"
                + "Cupo maximo: " + capacidadMax + "\n"
                + "Poblacion objetivo: " + poblacionObj + "\n"
                + "Estado: PROGRAMADO";

        return cad;
    }

    private boolean verificarCapacidadMaxima(int capacidadMax, Laboratorio myL) {
        if (myL.getCapacidadMaxima() >= capacidadMax) {
            return true;
        }
        return false;
    }

    public String listarCurso() {
        String cad = "";
        for (Curso c : this.myCursos) {
            if (c != null) {
                cad += c.toString() + "\n";

            }
        }
        return cad;
    }

    public String listarLaboratoriosSinTiempo() {
        String cad = "";
        for (Laboratorio l : this.myLaboratorio) {
            cad += l.getCodigo() + " - " + l.getTipo() + "/";
        }
        return cad;
    }

    public String listarRecursos(String laboratorio) {
        String cad = "";
        String codigoLaboratorio = laboratorio.split(" - ")[0];
        String areaLab = laboratorio.split(" - ")[1];

        Laboratorio myLab = this.buscarLaboratorio(codigoLaboratorio);

        cad += "************************ RECURSOS DEL LABORATORIO " + codigoLaboratorio + " *****************************" + "\n";
        String idRecurso = "";

        for (Recurso r : myLab.getMyRecursos()) {
            cad += "Codigo: " + r.getIdentificacion() + " Nombre Recurso: " + r.getDescripcion() + " Tipo: " + r.getTipoRecurso() + " Cantidad: " + r.getCantidad() + " Precio: " + r.getValorUnitario() + "\n";
            idRecurso += r.getIdentificacion() + "/";
        }

        cad += "*********************** RECURSOS DEL INVENTARIO FABLAB NO ASIGNADOS AL LABORATORIO ******************" + "\n";
        String[] x = idRecurso.split("/");

        for (Laboratorio l : myLaboratorio) {
            if (!l.equals(myLab)) {
                cad += l.listarRecursos(l.getMyRecursos());

            }

        }

        return cad;
    }

    //Requerimiento 3
    public String crearParticipante(boolean poseeEntidad, String tipo, String publica, String nombreEntidad, String identificacion,
            String nombre, String correo, String telefono, String vinculacion, String rol, String entidadProcedencia) {

        boolean esPublica = publica.equals("Pública");
        if (poseeEntidad) {
            nombreEntidad = nombreEntidad.trim();
        }
        identificacion = identificacion.trim();
        nombre = nombre.trim();
        correo = correo.trim();
        telefono = telefono.trim();
        vinculacion = vinculacion.trim();
        rol = rol.trim();
        entidadProcedencia = entidadProcedencia.trim();
        tipo = tipo.trim();

        if (identificacion.isBlank() || nombre.isBlank() || correo.isBlank() || telefono.isBlank() || vinculacion.isBlank()
                || rol.isBlank() || entidadProcedencia.isBlank()) {
            return "Hacen falta datos por rellenar";
        }
        if (poseeEntidad) {
            if (nombreEntidad.isBlank() || !publica.equals("Pública") && !publica.equals("Privada")) {
                return "Debe llenar los datos de la entidad";
            }
        }
        if (rol.equalsIgnoreCase("Instructor")) {
            return "No puede registrarse con el rol instructor";
        }
        if (!tipo.equals("General") && !tipo.equals("Vulnerable") && !tipo.equals("Empresarial")) {
            return "Debe seleccionar un tipo";
        }
        if (this.buscarPersona(identificacion) != null) {
            return "Esta cedula ya se encuentra asignada a otro participante";
        }
        if (poseeEntidad) {
            Participante nuevo = new Participante(tipo, esPublica, nombreEntidad, identificacion, nombre, correo, telefono, vinculacion,
                    rol, entidadProcedencia);
            this.myPersonas.add(nuevo);
        } else {
            Participante nuevo = new Participante(identificacion, nombre, correo, telefono, vinculacion, rol, tipo, entidadProcedencia);
            this.myPersonas.add(nuevo);
        }
        return "Su participante ha sido creado exitosamente";
    }

    private boolean estaInscrito(String cedula, String codigoCurso) {
        for (Inscripcion i : this.myInscripciones) {
            if (i.getMyParticipante().getIdentificacion().equals(cedula) && i.getMyCurso().getCodigo().equals(codigoCurso)) {
                return true;
            }
        }
        return false;
    }

    public String listarParticipantes() {
        String cad = "";
        for (Persona p : this.myPersonas) {
            if (p instanceof Participante) {
                cad += p.getIdentificacion() + " - " + p.getNombre() + "/";
            }
        }
        return cad;
    }

    private int contarInscritos(String codigoCurso) {
        int c = 0;

        for (Inscripcion i : myInscripciones) {
            if (i.getMyCurso().getCodigo().equals(codigoCurso)) {
                c++;
            }
        }
        return c;
    }

    public String listarCursosValidos() {
        String cad = "";
        for (Curso c : this.myCursos) {
            if (c.getEstado().equals("Programado") && this.contarInscritos(c.getCodigo()) < c.getCupo()) {
                cad += c.getCodigo() + " - " + c.getNombre() + "/";
            }
        }
        return cad;
    }

    public String crearInscripcion(String codigoCurso, String cedula, String fecha) {
        if (codigoCurso == null || cedula == null || codigoCurso.isBlank() || cedula.isBlank()
                || codigoCurso.equals("<NO SELECCIONADO>") || cedula.equals("<NO SELECCIONADO>")) {
            return "Debe seleccionar un curso y un participante";
        }
        if (fecha == null || fecha.isBlank()) {
            return "Digite la fecha de inscripcion";
        }

        LocalDate fechaInscripcion;
        try {
            fechaInscripcion = LocalDate.parse(fecha.trim(), fechaIns);
        } catch (DateTimeParseException e) {
            return "La fecha no es valida. Use el formato dd/mm/aaaa";
        }

        String codigo = codigoCurso.split(" - ")[0].trim();
        String identificacion = cedula.split(" - ")[0].trim();

        Curso curso = this.buscarCurso(codigo);
        if (curso == null) {
            return "El curso no existe";
        }
        Persona persona = this.buscarPersona(identificacion);
        if (!(persona instanceof Participante)) {
            return "El participante no existe";
        }
        Participante participante = (Participante) persona;

        if (!curso.getEstado().equals("Programado")) {
            return "El curso ya no admite inscripciones (estado: " + curso.getEstado() + ")";
        }
        // La poblacion del participante debe coincidir con la poblacion objetivo del curso
        if (participante.getTipo() == null || curso.getPoblacionObjetivo() == null
                || !participante.getTipo().trim().equalsIgnoreCase(curso.getPoblacionObjetivo().trim())) {
            return "La poblacion del participante (" + participante.getTipo()
                    + ") no coincide con la poblacion objetivo del curso (" + curso.getPoblacionObjetivo() + ")";
        }
        if (fechaInscripcion.isAfter(curso.getFechaInicio())) {
            return "La fecha de inscripcion no puede ser posterior a la fecha de inicio del curso ("
                    + curso.getFechaInicio().format(fechaIns) + ")";
        }
        if (this.estaInscrito(identificacion, codigo)) {
            return "El participante ya esta inscrito en este curso";
        }
        if (this.contarInscritos(codigo) >= curso.getCupo()) {
            return "El curso ya no tiene cupos disponibles";
        }

        Inscripcion nueva = new Inscripcion(String.valueOf(this.contadorInscripcion),
                fechaInscripcion.format(fechaIns), participante, curso);
        this.myInscripciones.add(nueva);
        curso.getMyParticipantes().add(participante);
        this.contadorInscripcion++;

        return "INSCRIPCION EXITOSA\nNumero " + nueva.getNumeroInscripcion()
                + "\nCurso: " + curso.getNombre()
                + "\nParticipante: " + participante.getNombre()
                + "\nPoblacion: " + participante.getTipo()
                + "\nCupos restantes: " + (curso.getCupo() - this.contarInscritos(codigo));
    }

    public int getContadorInscripcion() {
        return contadorInscripcion;
    }

    private static final DateTimeFormatter fechaIns = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    //Requerimiento 4
    public String iniciarCurso(String codigo, ArrayList<String> ids, ArrayList<Integer> disponibles, ArrayList<Integer> cantidades) {
        String cad = "";
        Curso myCurso = this.buscarCurso(codigo);
        Laboratorio lab = myCurso.getMyLaboratorio();

        if (!lab.getEstado().equals("DISPONIBLE")) {
            return "El laboratorio no esta disponible";
        }

        if (ids.isEmpty()) {
            return "Debe solicitar almenos un recurso";
        }

        for (int i = 0; i < ids.size(); i++) {
            Recurso r = lab.buscarRecurso(ids.get(i));
            if (!r.hayDisponible(cantidades.get(i))) {
                return "No hay suficientes cantidades de " + r.getDescripcion() + " Disponible: " + r.getCantidadDisponible();
            }

        }

        cad += "INICIO DE CURSO: " + myCurso.getCodigo() + " - " + myCurso.getNombre().toUpperCase() + "\n"
                + "Instructor: " + myCurso.getMyInstructor().getNombre() + "\n\n"
                + "RECURSOS ENTREGADOS\n";

        for (int i = 0; i < ids.size(); i++) {
            Recurso r = lab.buscarRecurso(ids.get(i));
            EntregaRecursos e = new EntregaRecursos(r, myCurso, cantidades.get(i));
            r.entregar(cantidades.get(i));
            myCurso.agregarEntrega(e);
            cad += e.mensajeEntrega() + "\n";
        }
        myCurso.setEstado("EN FORMACION");
        lab.setEstado("OCUPADO");

        cad += "\nCurso: " + myCurso.getEstado() + "\n"
                + "Laboratorio " + lab.getCodigo() + ": " + lab.getEstado();
        return cad;
    }

    public String listarCursosDisponibles() {
        String cad = "";
        for (Curso c : myCursos) {
            if (c.getEstado().equals("Programado")) {
                cad += c.getCodigo() + " - " + c.getNombre() + "/";
            }
        }
        return cad;
    }

    public String listarRecursosDelCurso(String codigoCurso) {
        String cad = "";
        Curso c = this.buscarCurso(codigoCurso);
        if (c == null) {
            return cad;
        }
        for (Recurso r : c.getMyLaboratorio().getMyRecursos()) {
            cad += r.getIdentificacion() + ";" + r.getDescripcion() + ";" + r.getCantidadDisponible() + "/";
        }
        return cad;
    }

    /*
    *
    *Sustentacion avance dos
    *
     */
    public String listarRecursoYParticipante(String laboratorio) {
        String cad = "";
        String codigoLab = laboratorio.split(" - ")[0];
        if (this.myCursos.isEmpty()) {
            return "No hay cursos registrados";
        }

        Laboratorio myLab = this.buscarLaboratorio(codigoLab);

        for (Curso c : myCursos) {
            if (c.getMyLaboratorio().equals(myLab)) {
                cad += "Codigo curso: " + c.getCodigo() + " Nombre: " + c.getNombre() + " Fecha: " + c.getFechaInicio().toString() + " al " + c.getFechaFin().toString() + "\n"
                        + " Horario: " + c.getHorarioInicio() + " - " + c.getHorarioFinal() + " Instructor: " + c.getMyInstructor().getNombre() + " Cupo: " + c.getCupo() + " Estado: " + c.getEstado() + "\n";

            }
            cad += "************************ RECURSOS ASIGNADOS **********************************" + "\n";
            if (!c.listarEntregas().isEmpty()) {
                cad += c.listarEntregas() + "\n";
            }

            cad += "*********************************PARTICIPANTES*********************************" + "\n";

            if (!c.listarParticipantes().isEmpty()) {
                cad += c.listarParticipantes() + "\n";
            }
            cad += "********************************************************************************" + "\n";
            cad += "\n";

        }
        return cad;
    }

    /*
    *
    *REQUERIMIENTO 5
    *
     */
    public String listarCursosActivos() {
        String cad = "";
        if (!myCursos.isEmpty()) {
            for (Curso c : myCursos) {
                if (c.getEstado().equals("EN FORMACION") && !c.isConciliado()) {
                    cad += c.getCodigo() + " - " + c.getNombre() + "/";
                }
            }
        }
        return cad;
    }

    public String listarEntregaCurso(String codigoCurso) {
        String cad = "";
        Curso myCurso = this.buscarCurso(codigoCurso);
        if (myCurso == null) {
            return cad;
        }
        for (EntregaRecursos e : myCurso.getMyEntregas()) {
            cad += e.getMyRecurso().getIdentificacion() + ";" + e.getMyRecurso().getDescripcion()
                    + ";" + e.getCantEntregada() + "/";
        }
        return cad;
    }

    public String cerrarCurso(String codigo, ArrayList<Integer> buenos,
            ArrayList<Integer> danados, ArrayList<Integer> perdidos) {
        Curso c = this.buscarCurso(codigo);

        ArrayList<EntregaRecursos> entregas = c.getMyEntregas();

        //Verificaciones 
        if (!c.getEstado().equals("EN FORMACION")) {
            return "El curso no esta en formacion (estado: " + c.getEstado() + ")";
        }
        if (c.isConciliado()) {
            return "Los recursos de este curso ya fueron conciliados";
        }

        for (int i = 0; i < entregas.size(); i++) {
            EntregaRecursos e = entregas.get(i);
            if (buenos.get(i) < 0 || danados.get(i) < 0 || perdidos.get(i) < 0) {
                return "Hay cantidades negativas en " + e.getMyRecurso().getDescripcion();
            }
            if (buenos.get(i) + danados.get(i) + perdidos.get(i) != e.getCantEntregada()) {
                return "La conciliacion de " + e.getMyRecurso().getDescripcion()
                        + " no cuadra: entregada " + e.getCantEntregada()
                        + " pero reporta " + (buenos.get(i) + danados.get(i) + perdidos.get(i));
            }
        }

        Laboratorio lab = c.getMyLaboratorio();
        String cad = "CIERRE DEL CURSO " + c.getCodigo() + "\n"
                + "Laboratorio: " + lab.getCodigo() + " - " + lab.getTipo().toUpperCase() + "\n";
        double total = 0;

        for (int i = 0; i < entregas.size(); i++) {
            EntregaRecursos e = entregas.get(i);
            Recurso r = e.getMyRecurso();
            int b = buenos.get(i), d = danados.get(i), p = perdidos.get(i);

            e.setCantDisponible(b);
            e.setCantDañada(d);
            e.setCantPerdida(p);
            r.conciliar(e.getCantEntregada(), d, p);

            cad += "\n" + r.getDescripcion() + "\n"
                    + "Entregados: " + e.getCantEntregada() + " | Bien: " + b
                    + " | Dañados: " + d + " | Perdidos: " + p + "\n";
            if (d > 0) {
                double costo = d * r.getValorUnitario() * FACTOR_REPARACION;
                total += costo;
                cad += "Costo estimado daño: " + this.moneda(costo) + "\n";
            }
            if (p > 0) {
                double valor = p * r.getValorUnitario();
                total += valor;
                cad += "Valor pérdida: " + this.moneda(valor) + "\n";
            }
        }

        c.setConciliado(true);
        lab.setEstado("DISPONIBLE");

        cad += "\nVALOR TOTAL AFECTACIÓN: " + this.moneda(total) + "\n"
                + "Curso: " + c.getEstado() + "\n"
                + "Laboratorio: " + lab.getEstado();
        return cad;
    }

    //Metodo para que la plata quede en como se veria en una actual maquina, waos
    private String moneda(double v) {
        return "$" + String.format(new java.util.Locale("es", "CO"), "%,.0f", v);
    }

    //REQUERIMIENTO 6
    public String listarCursosParaFinalizar() {
        String cad = "";
        for (Curso c : this.myCursos) {
            if (c.getEstado().equals("EN FORMACION") && c.isConciliado()) {
                cad += c.getCodigo() + " - " + c.getNombre() + "/";
            }
        }
        return cad;
    }

    public String listarParticipantesCurso(String codigoCurso) {
        String cad = "";
        for (Inscripcion i : this.myInscripciones) {
            if (i.getMyCurso().getCodigo().equals(codigoCurso) && i.getEstado().equals("Inscrito")) {
                cad += i.getMyParticipante().getIdentificacion() + ";" + i.getMyParticipante().getNombre() + "/";
            }
        }
        return cad;
    }

    private ArrayList<Inscripcion> inscripcionesPorProcesar(String codigo) {
        ArrayList<Inscripcion> lista = new ArrayList<>();
        for (Inscripcion i : this.myInscripciones) {
            if (i.getMyCurso().getCodigo().equals(codigo) && i.getEstado().equals("Inscrito")) {
                lista.add(i);
            }
        }
        return lista;
    }

    public String finalizarCurso(String codigo, int totalClases,
            ArrayList<Integer> asistidas, ArrayList<Double> notas) {

        Curso c = this.buscarCurso(codigo);
        if (c == null) {
            return "El curso no existe";
        }
        if (!c.getEstado().equals("EN FORMACION")) {
            return "El curso no esta en formacion (estado: " + c.getEstado() + ")";
        }
        if (!c.isConciliado()) {
            return "Primero deben conciliarse los recursos del curso";
        }
        if (totalClases <= 0) {
            return "El numero de clases debe ser mayor que 0";
        }

        ArrayList<Inscripcion> inscritas = this.inscripcionesPorProcesar(codigo);
        if (inscritas.isEmpty()) {
            return "El curso no tiene participantes inscritos por procesar";
        }
        if (asistidas.size() != inscritas.size() || notas.size() != inscritas.size()) {
            return "Faltan datos de asistencia o nota";
        }

        for (int i = 0; i < inscritas.size(); i++) {
            String nombre = inscritas.get(i).getMyParticipante().getNombre();
            if (asistidas.get(i) < 0 || asistidas.get(i) > totalClases) {
                return "Clases asistidas invalidas para " + nombre + " (debe estar entre 0 y " + totalClases + ")";
            }
            if (notas.get(i) < 0 || notas.get(i) > 5) {
                return "Nota invalida para " + nombre + " (debe estar entre 0.0 y 5.0)";
            }
        }

        int certificados = 0;
        String detalle = "";
        for (int i = 0; i < inscritas.size(); i++) {
            Inscripcion ins = inscritas.get(i);
            ins.setPorcentajeAsistencia(asistidas.get(i) * 100 / totalClases);
            ins.setNotaFinal(notas.get(i));
            ins.evaluarCertificacion();

            if (ins.getCertificacion().equals("CERTIFICADO")) {
                certificados++;
            }
            detalle += ins.getMyParticipante().getNombre()
                    + " | Asistencia: " + ins.getPorcentajeAsistencia() + "%"
                    + " | Nota: " + String.format(java.util.Locale.US, "%.1f", ins.getNotaFinal())
                    + " | " + ins.getCertificacion()
                    + (ins.getMotivo().isEmpty() ? "" : " - " + ins.getMotivo()) + "\n";
        }

        int total = inscritas.size();
        double porcentaje = certificados * 100.0 / total;
        c.setEstado("FINALIZADO");

        return "CURSO: " + c.getCodigo() + " - " + c.getNombre() + "\n"
                + detalle
                + "Inscritos: " + total + " | Certificados: " + certificados
                + " | No certificados: " + (total - certificados) + "\n"
                + "Porcentaje certificacion: " + String.format(java.util.Locale.US, "%.1f", porcentaje) + "%";
    }

    //REQUERIMIENTO 7
    private static final double FACTOR_REPARACION = 0.30;

    private double valorAfectacion(EntregaRecursos e) {
        double v = e.getMyRecurso().getValorUnitario();
        return e.getCantDañada() * v * FACTOR_REPARACION + e.getCantPerdida() * v;
    }

    private int sumarEntregas(Recurso r, boolean danadas) {
        int total = 0;
        for (Curso c : this.myCursos) {
            for (EntregaRecursos e : c.getMyEntregas()) {
                if (e.getMyRecurso().getIdentificacion().equals(r.getIdentificacion())) {
                    total += danadas ? e.getCantDañada() : e.getCantPerdida();
                }
            }
        }
        return total;
    }

    public String listarTodosLosCursos() {
        String cad = "";
        for (Curso c : this.myCursos) {
            cad += c.getCodigo() + " - " + c.getNombre() + "/";
        }
        return cad;
    }

    public String informeCurso(String seleccion) {
        if (seleccion == null || seleccion.isBlank() || seleccion.equals("<NO SELECCIONADO>")) {
            return "Debe seleccionar un curso";
        }
        Curso c = this.buscarCurso(seleccion.split(" - ")[0].trim());
        if (c == null) {
            return "El curso no existe";
        }

        int inscritos = this.contarInscritos(c.getCodigo());
        int certificados = 0;
        int noCertificados = 0;
        for (Inscripcion i : this.myInscripciones) {
            if (i.getMyCurso().getCodigo().equals(c.getCodigo())) {
                if (i.getCertificacion().equals("CERTIFICADO")) {
                    certificados++;
                } else if (i.getCertificacion().equals("NO CERTIFICADO")) {
                    noCertificados++;
                }
            }
        }

        String cad = "INFORME DE CURSO\n"
                + "Codigo: " + c.getCodigo() + "\n"
                + "Nombre: " + c.getNombre() + "\n"
                + "Area: " + c.getAreaTecnologia() + "\n"
                + "Estado: " + c.getEstado() + "\n"
                + "Laboratorio: " + c.getMyLaboratorio().getCodigo() + " - " + c.getMyLaboratorio().getTipo() + "\n"
                + "Instructor: " + c.getMyInstructor().getIdentificacion() + " - " + c.getMyInstructor().getNombre() + "\n"
                + "Fechas: " + c.getFechaInicio() + " al " + c.getFechaFin() + "\n"
                + "Horario: " + c.getHorarioInicio() + " - " + c.getHorarioFinal() + "\n"
                + "Poblacion objetivo: " + c.getPoblacionObjetivo() + "\n"
                + "Entidad solicitante: " + c.getEntidadSolicitante() + "\n"
                + "Cupo: " + c.getCupo() + " | Inscritos: " + inscritos
                + " | Cupos disponibles: " + (c.getCupo() - inscritos) + "\n";

        if (c.getEstado().equalsIgnoreCase("FINALIZADO") && (certificados + noCertificados) > 0) {
            double porcentaje = certificados * 100.0 / (certificados + noCertificados);
            cad += "Certificados: " + certificados + " | No certificados: " + noCertificados + "\n"
                    + "Porcentaje de certificacion: " + String.format(java.util.Locale.US, "%.1f", porcentaje) + "%";
        } else {
            cad += "Certificacion: pendiente (el curso aun no ha sido finalizado)";
        }
        return cad;
    }

    public String informeInventario(String seleccion) {
        if (seleccion == null || seleccion.isBlank() || seleccion.equals("<NO SELECCIONADO>")) {
            return "Debe seleccionar un laboratorio";
        }
        Laboratorio lab = this.buscarLaboratorio(seleccion.split(" - ")[0].trim());
        if (lab == null) {
            return "El laboratorio no existe";
        }

        String cad = "INVENTARIO - LABORATORIO " + lab.getTipo().toUpperCase() + " (" + lab.getCodigo() + ")\n";
        int totalDanados = 0;
        int totalPerdidos = 0;
        double valor = 0;

        for (Recurso r : lab.getMyRecursos()) {
            int danados = this.sumarEntregas(r, true);
            int perdidos = this.sumarEntregas(r, false);
            int totalInicial = r.getCantidad() + perdidos;

            cad += r.getIdentificacion() + " | " + r.getDescripcion()
                    + " | Total: " + totalInicial
                    + " | Disponible: " + r.getCantidadDisponible()
                    + " | En uso: " + r.getCantidadUso()
                    + " | Dañados: " + danados
                    + " | Perdidos: " + perdidos + "\n";

            totalDanados += danados;
            totalPerdidos += perdidos;
            valor += danados * r.getValorUnitario() * FACTOR_REPARACION + perdidos * r.getValorUnitario();
        }

        cad += "Total recursos dañados: " + totalDanados + "\n"
                + "Total recursos perdidos: " + totalPerdidos + "\n"
                + "Valor estimado afectaciones: " + this.moneda(valor);
        return cad;
    }

    public String informeConsolidado() {
        int programados = 0, enFormacion = 0, finalizados = 0, cancelados = 0;
        java.util.TreeMap<String, Integer> porArea = new java.util.TreeMap<>();
        double valor = 0;

        for (Curso c : this.myCursos) {
            String est = c.getEstado();
            if (est.equalsIgnoreCase("Programado")) {
                programados++;
            } else if (est.equalsIgnoreCase("EN FORMACION")) {
                enFormacion++;
            } else if (est.equalsIgnoreCase("FINALIZADO")) {
                finalizados++;
                porArea.merge(c.getAreaTecnologia(), 1, Integer::sum);
            } else if (est.equalsIgnoreCase("Cancelado")) {
                cancelados++;
            }
            for (EntregaRecursos e : c.getMyEntregas()) {
                valor += this.valorAfectacion(e);
            }
        }

        int max = 0;
        for (int n : porArea.values()) {
            max = Math.max(max, n);
        }
        String areas = "";
        for (java.util.Map.Entry<String, Integer> e : porArea.entrySet()) {
            if (e.getValue() == max) {
                areas += (areas.isEmpty() ? "" : ", ") + e.getKey();
            }
        }
        if (areas.isEmpty()) {
            areas = "Ninguna (aun no hay cursos finalizados)";
        } else {
            areas += " (" + max + " curso" + (max == 1 ? "" : "s") + " finalizado" + (max == 1 ? "" : "s") + ")";
        }

        return "CONSOLIDADO DEL FABLAB\n"
                + "Cursos programados: " + programados + "\n"
                + "Cursos en formacion: " + enFormacion + "\n"
                + "Cursos finalizados: " + finalizados + "\n"
                + "Cursos cancelados: " + cancelados + "\n"
                + "Area con mas cursos realizados: " + areas + "\n"
                + "Valor total de daños y pérdidas: " + this.moneda(valor);
    }
}
