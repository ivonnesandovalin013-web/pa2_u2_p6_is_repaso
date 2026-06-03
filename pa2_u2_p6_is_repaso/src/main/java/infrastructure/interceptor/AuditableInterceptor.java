package infrastructure.interceptor;

import java.lang.reflect.Array;
import java.util.Arrays;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditable
@Interceptor
@Priority(1) //opcional
public class AuditableInterceptor {

    @AroundInvoke
    public Object interceptorAcceso(InvocationContext context)throws Exception{
        System.out.println("Se está ejecutando el método: "+ context.getMethod().getName());
        System.out.println("Parametros enviados: "+ Arrays.toString(context.getParameters()));

        Object resultado = context.proceed();

        System.out.println("Se finalizó el método");
        return resultado;
    }

}
