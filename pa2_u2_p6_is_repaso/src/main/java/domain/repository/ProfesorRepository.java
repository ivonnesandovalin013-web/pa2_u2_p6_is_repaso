package domain.repository;

import java.util.List;

import domain.model.Profesor;

public interface ProfesorRepository {
    public void crear(Profesor profesor);
    public Profesor seleccionar(Integer cedula);
    public void actualizar(Profesor profesor);
    public void eliminar(Integer cedula);
    public List<Profesor> consultarSueldosMayorA(Double sueldo);
    public List<Profesor> listarTodos();
    public List<Profesor> seleccionarPorAsignatura(String asignatura);
    public Profesor seleccionarPorCedula(Integer cedula);
    public List<Profesor> seleccionarNombreOGenero(String nombre, String genero);

}
