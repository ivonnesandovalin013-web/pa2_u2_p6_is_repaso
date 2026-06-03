package domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")
@NamedQueries({
    @NamedQuery(name = "Profesor.listarTodos",query = "SELECT p FROM Profesor p" ),
    @NamedQuery(name = "Profesor.buscarPorAsignatura", query = "SELECT p FROM Profesor p WHERE p.asignatura = :asignatura")
    })
public class Profesor {
    @Id
    @SequenceGenerator(name = "seq_profesor_generator", sequenceName = "seq_profesor",initialValue = 123456, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_profesor_generator")
    @Column(name = "prof_cedula")
    private Integer cedula;
    @Column(name = "prof_nombre")
    private String nombre;
    @Column(name = "prof_apellido")
    private String apellido;
    @Column(name= "prof_genero")
    private String genero;
    @Column(name = "prof_asignatura")
    private String asignatura;
    @Column(name = "prof_sueldo")
    private Double sueldo;
    @Column(name = "prof_fecha_ingreso")
    private LocalDate fechaIngreso;

    public Integer getCedula() {
        return cedula;
    }
    public void setCedula(Integer cedula) {
        this.cedula = cedula;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
     public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public String getAsignatura() {
        return asignatura;
    }
    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }
    public Double getSueldo() {
        return sueldo;
    }
    public void setSueldo(Double sueldo) {
        this.sueldo = sueldo;
    }
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }
    public void setFechaIngreso(LocalDate fecha_ingreso) {
        this.fechaIngreso = fecha_ingreso;
    }
   
    @Override
    public String toString() {
        return "Profesor [cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + ", genero=" + genero
                + ", asignatura=" + asignatura + ", sueldo=" + sueldo + ", fechaIngreso=" + fechaIngreso + "]";
    }

    

    

}
