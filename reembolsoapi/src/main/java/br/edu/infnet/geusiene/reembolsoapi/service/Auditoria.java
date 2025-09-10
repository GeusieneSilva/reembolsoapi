package br.edu.infnet.geusiene.reembolsoapi.service;
import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;

public interface Auditoria {
    void registrarConsulta(Paciente paciente, double valor);
}

