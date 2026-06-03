package infrastructure.respository;

import java.util.ArrayList;
import java.util.List;

import domain.model.Profesor;
import domain.repository.ProfesorRepository;
import infrastructure.interceptor.Auditable;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository{

    @Inject
    private EntityManager em;

    @Override
    public void crear(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionar(Integer cedula) {
        return this.em.find(Profesor.class, cedula);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer cedula) {
        Profesor p = this.em.find(Profesor.class, cedula);
        if(p !=null){
            this.em.remove(p);
            System.out.println("Eliminado correctamente");
        }else{
            System.out.println("Profesor no encontrado");
        }
    }

    @Override
    public List<Profesor> consultarSueldosMayorA(Double sueldo) {
       TypedQuery<Profesor> myQuery = this.em.createQuery("SELECT p FROM Profesor p WHERE p.sueldo > :sueldo",Profesor.class);
       myQuery.setParameter("sueldo", sueldo);
       return myQuery.getResultList();
    }

    @Override
    public List<Profesor> listarTodos() {
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.listarTodos", Profesor.class);
        return myQuery.getResultList(); 
    }

    @Override
    public List<Profesor> seleccionarPorAsignatura(String asignatura) {
       TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.buscarPorAsignatura", Profesor.class);
       myQuery.setParameter("asignatura", asignatura);
       return myQuery.getResultList();
    }

    @Override
    @Auditable
    public Profesor seleccionarPorCedula(Integer cedula) {
        Query query = this.em.createNativeQuery("SELECT * FROM profesor WHERE prof_cedula = :cedula",Profesor.class);
        query.setParameter("cedula", cedula);
        List<Profesor> resultado = query.getResultList();
        if(resultado.isEmpty()){
            return null;
        }
        return resultado.getFirst();
    }

    @Override
    public List<Profesor> seleccionarNombreOGenero(String nombre, String genero) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> myQuery = cb.createQuery(Profesor.class);
        Root<Profesor> root = myQuery.from(Profesor.class);

        List<Predicate> condiciones =  new ArrayList<>();

        if(nombre != null){
            Predicate p1 = cb.equal(root.get("nombre"), nombre);
            condiciones.add(p1);
        }
        if(genero != null){
            Predicate p2 = cb.equal(root.get("genero"), genero);
            condiciones.add(p2);
        }
        myQuery.select(root).where(condiciones);

        TypedQuery<Profesor> query = this.em.createQuery(myQuery);
        return query.getResultList();

    }

    



}
