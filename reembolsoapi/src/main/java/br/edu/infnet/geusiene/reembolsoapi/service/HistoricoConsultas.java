package br.edu.infnet.geusiene.reembolsoapi.service;
import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;
import java.util.List;

public interface HistoricoConsultas {

	 void adicionarConsulta(Paciente paciente, double valor);
	    List<Double> obterConsultas(Paciente paciente);

}
