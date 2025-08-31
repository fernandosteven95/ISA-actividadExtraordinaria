package hellocucumber;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculadoraSteps {

    private int numero1;
    private int numero2;
    private int resultado;

    @Dado("que ingreso {int} y {int} en la calculadora")
    public void que_ingreso_y_en_la_calculadora(Integer n1, Integer n2) {
        this.numero1 = n1;
        this.numero2 = n2;
    }

    @Cuando("presiono sumar")
    public void presiono_sumar() {
        resultado = Calculadora.sumar(numero1, numero2);
    }

    @Cuando("presiono restar")
    public void presiono_restar() {
        resultado = Calculadora.restar(numero1, numero2);
    }

    @Cuando("presiono multiplicar")
    public void presiono_multiplicar() {
        resultado = Calculadora.multiplicar(numero1, numero2);
    }

    @Cuando("presiono dividir")
    public void presiono_dividir() {
        resultado = Calculadora.dividir(numero1, numero2);
    }

    @Entonces("el resultado debe ser {int}")
    public void el_resultado_debe_ser(Integer esperado) {
        assertThat(resultado).isEqualTo(esperado);
    }
}
