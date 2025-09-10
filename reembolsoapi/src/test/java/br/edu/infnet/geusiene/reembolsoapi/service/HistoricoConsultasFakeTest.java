package br.edu.infnet.geusiene.reembolsoapi.service;

import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HistoricoConsultasFakeTest {

    @Test
    public void deveRegistrarConsultaNoHistoricoFake() {
        HistoricoConsultasFake historico = new HistoricoConsultasFake(null);
        Paciente paciente = new Paciente("João");

        historico.adicionarConsulta(paciente, 200);

        assertEquals(1, historico.obterConsultas(paciente).size());
        assertEquals(200, historico.obterConsultas(paciente).get(0));
    }
}