package br.edu.infnet.geusiene.reembolsoapi.service;

import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;

public class SpyAuditoria implements Auditoria {

    private boolean chamado = false;

    @Override
    public void registrarConsulta(Paciente paciente, double valor) {
        chamado = true;  
    }

    public boolean foiChamado() {
        return chamado;
    }
    public void reset() {
        chamado = false;
    }
}