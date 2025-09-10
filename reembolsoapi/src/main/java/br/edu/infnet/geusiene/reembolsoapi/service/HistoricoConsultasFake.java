package br.edu.infnet.geusiene.reembolsoapi.service;
import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;
import java.util.*;

public class HistoricoConsultasFake implements HistoricoConsultas{
	
	private Map<Paciente, List<Double>> consultas = new HashMap<>();
	private Auditoria auditoria;
	
	public HistoricoConsultasFake(Auditoria auditoria) {
        this.auditoria = auditoria;
    }
	 @Override
	    public void adicionarConsulta(Paciente paciente, double valor) {
	        consultas.computeIfAbsent(paciente, k -> new ArrayList<>()).add(valor);
	        if (auditoria != null) {
	            auditoria.registrarConsulta(paciente, valor); // chama auditoria
	        }
	    }

	    @Override
	    public List<Double> obterConsultas(Paciente paciente) {
	        return consultas.getOrDefault(paciente, new ArrayList<>());
	    }
	}