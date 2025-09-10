package br.edu.infnet.geusiene.reembolsoapi.service;

import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;
import br.edu.infnet.geusiene.reembolsoapi.stub.PlanoStub50;
import br.edu.infnet.geusiene.reembolsoapi.stub.PlanoStub80;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraReembolsoTest {

    @Test
    public void deveCalcularReembolsoBasico() {
        CalculadoraReembolso calc = new CalculadoraReembolso();
        assertEquals(140, calc.calcular(200, 70));
    }

    @Test
    public void deveTratarCasosDeBorda() {
        CalculadoraReembolso calc = new CalculadoraReembolso();
        assertEquals(0, calc.calcular(0, 70));
        assertEquals(0, calc.calcular(200, 0));
        assertEquals(200, calc.calcular(200, 100));
    }

    @Test
    public void deveCalcularComPacienteDummy() {
        CalculadoraReembolso calc = new CalculadoraReembolso();
        Paciente dummy = new Paciente("Dummy");
        assertEquals(140, calc.calcular(200, 70, dummy));
    }

    @Test
    public void deveCalcularComPlanoStub() {
        CalculadoraReembolso calc = new CalculadoraReembolso();
        Paciente paciente = new Paciente("Maria");
        assertEquals(100, calc.calcular(200, new PlanoStub50(), paciente));
        assertEquals(160, calc.calcular(200, new PlanoStub80(), paciente));
    }
}
