package application.strategy;

import application.service.Descuento;
import domain.model.Profesor;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoSeguro implements Descuento {

    @Override
    public Double calcularDescuento(Profesor p) {
        if(p.getSueldo()>1000){
            return p.getSueldo()*0.10;
        }
        return 0.0;
    }

}
