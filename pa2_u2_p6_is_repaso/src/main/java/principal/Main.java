package principal;
import java.time.LocalDate;

import application.service.ProfesorService;
import domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class,args);
    }

    public static class App implements QuarkusApplication{

        @Inject
        private ProfesorService profesorService;

        @Override
        public int run(String... args) {
            
            Profesor p1 = new Profesor();
            p1.setNombre("Juan");
            p1.setApellido("Aguirre");
            p1.setGenero("M");
            p1.setAsignatura("Historia");
            p1.setSueldo(1352.50);
            p1.setFechaIngreso(LocalDate.of(2015, 8, 15));

            Profesor p2 = new Profesor();
            p2.setNombre("Juan");
            p2.setApellido("Aguirre");
            p2.setGenero("M");
            p2.setAsignatura("Historia");
            p2.setSueldo(1500.50);
            p2.setFechaIngreso(LocalDate.of(2015, 8, 15));

        

            System.out.println("Guardar");
            this.profesorService.guardar(p1);
            this.profesorService.guardar(p2);

            System.out.println("Buscar");
            Profesor profesorEncontrado = this.profesorService.buscar(123457);
            if(profesorEncontrado != null){
                System.out.println("Profesor encontrado: " + profesorEncontrado);
            }else{
                System.out.println("Profesor no encontrado");
            }

            System.out.println("Actualizar");
            if(profesorEncontrado != null){
                System.out.println("Profesor encontrado: " + profesorEncontrado.getNombre());
                profesorEncontrado.setNombre("Marco");
                this.profesorService.actualizar(profesorEncontrado);
            }else{
                System.out.println("No encontrado");
            }

            //this.profesorService.eliminar(123456);
            

            System.out.println("Buscar sueldo mayor a 1100.0");
            for(Profesor p: this.profesorService.buscarSueldoMayorA(1100.0)){
                System.out.println(p);
            }

            System.out.println("Listar todos");
            for(Profesor p: this.profesorService.listarTodos()){
                System.out.println(p);
            }

            System.out.println("Buscar por asignatura");
            for(Profesor p: this.profesorService.buscarPorAsignatura("Historia")){
                System.out.println(p);
            }

            System.out.println("Buscar por cedula");
            Profesor profeEncontrado = this.profesorService.buscarPorCedula(123457);
            if(profeEncontrado != null){
                System.out.println("Profe encontrado: "+ profeEncontrado);
            }else{
                System.out.println("No encontrado");
            }

            System.out.println("Buscar por nombre o genero");
            for(Profesor p: this.profesorService.buscarPorNombreOGenero("Juan", null)){
                System.out.println("Profesor encontrado"+p.toString());
            }
            for(Profesor p: this.profesorService.buscarPorNombreOGenero(null, "M")){
                System.out.println("Profe encontrado: "+p);
            }
            for(Profesor p: this.profesorService.buscarPorNombreOGenero("Juan", "M")){
                System.out.println("Profe encontrado: "+p);
            }

            Double sueldoNeto = profesorService.calcularSueldoNeto(123457);
            System.out.println("Sueldo Neto: "+ sueldoNeto);







            return 0;
        }

    }


}
