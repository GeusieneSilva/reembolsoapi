package br.edu.infnet.geusiene.reembolsoapi.service;
import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class SpyAuditoriaTest {
	
	 @Test
	    public void deveChamarAuditoriaAoRegistrarConsulta() {
	        SpyAuditoria spy = new SpyAuditoria();
	        HistoricoConsultasFake historico = new HistoricoConsultasFake(spy);

	        Paciente paciente = new Paciente("João");
	        historico.adicionarConsulta(paciente, 200);

	        assertTrue(spy.foiChamado(), "Auditoria deve ter sido chamada");
	    }
	}


