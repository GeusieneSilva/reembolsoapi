package br.edu.infnet.geusiene.reembolsoapi.service;

import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;

public interface AutorizadorReembolso {
    boolean autorizar(double valorConsulta, Paciente paciente);
}
