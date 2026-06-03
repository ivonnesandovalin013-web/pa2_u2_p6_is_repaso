package application.service;

import java.util.List;
import domain.model.Profesor;
import domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {
    @Inject
    private ProfesorRepository profesorRepository;

    @Inject
    Instance<Descuento> des;

    public Double calcularSueldoNeto(Integer cedula){
        Profesor p = profesorRepository.seleccionarPorCedula(cedula);
        if(p == null) return 0.0;

        Double sueldoBase = p.getSueldo();
        Double totalDes = 0.0;

        for(Descuento descuento: des){
            totalDes += descuento.calcularDescuento(p);
            System.out.println("Aplicando: "+descuento.getClass().getSimpleName());
        }

        return sueldoBase - totalDes;
    }

    public void guardar(Profesor profesor){
        this.profesorRepository.crear(profesor);
    }

    public Profesor buscar(Integer cedula){
        return this.profesorRepository.seleccionar(cedula);
    }

    public void actualizar(Profesor profesor){
        this.profesorRepository.actualizar(profesor);
    }

    public void eliminar(Integer cedula){
        this.profesorRepository.eliminar(cedula);
    }

    public List<Profesor> buscarSueldoMayorA(Double sueldo){
        return this.profesorRepository.consultarSueldosMayorA(sueldo);
    }

    public List<Profesor> listarTodos(){
        return this.profesorRepository.listarTodos();
    }

    public List<Profesor> buscarPorAsignatura(String asignatura){
        return this.profesorRepository.seleccionarPorAsignatura(asignatura);
    }

    public Profesor buscarPorCedula(Integer cedula){
        return this.profesorRepository.seleccionarPorCedula(cedula);
    }

    public List<Profesor> buscarPorNombreOGenero(String nombre, String genero){
        return this.profesorRepository.seleccionarNombreOGenero(nombre, genero);
    }
}
