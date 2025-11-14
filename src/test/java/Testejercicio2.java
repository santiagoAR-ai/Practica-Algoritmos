import EstructurasTP1.Arboles.ArbolGeneral;
import org.junit.jupiter.api.Test;
import Practica.Ejercicio2Parcial;

public class Testejercicio2 {
    @Test
    public void test(){
        ArbolGeneral<String> juan = new ArbolGeneral<>("Juan");
        ArbolGeneral<String> pedro = new ArbolGeneral<>("Pedro");
        ArbolGeneral<String> maria = new ArbolGeneral<>("Maria");
        ArbolGeneral<String> luis = new ArbolGeneral<>("Luis");

        pedro.agregarHijo(luis);
        juan.agregarHijo(pedro);
        juan.agregarHijo(maria);

        var recorrerArbolGenealogico= new Ejercicio2Parcial();
        recorrerArbolGenealogico.contarDescendientes(juan);

    }
}
