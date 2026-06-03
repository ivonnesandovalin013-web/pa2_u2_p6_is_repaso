package application.strategy;

import application.service.Descuento;
import domain.model.Profesor;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoLey implements Descuento{

    @Override
    public Double calcularDescuento(Profesor p) {
        return p.getSueldo()*0.05;
    }

}
