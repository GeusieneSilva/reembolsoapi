package br.edu.infnet.geusiene.reembolsoapi.service;

import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;


public class ReembolsoService {

    private CalculadoraReembolso calculadora;
    private AutorizadorReembolso autorizador;

    public ReembolsoService(CalculadoraReembolso calculadora, AutorizadorReembolso autorizador) {
        this.calculadora = calculadora;
        this.autorizador = autorizador;
    }

    public double calcularReembolso(double valorConsulta, double percentualCobertura, Paciente paciente) {
        if (!autorizador.autorizar(valorConsulta, paciente)) {
            throw new RuntimeException("Consulta não autorizada para reembolso");
        }
        return calculadora.calcular(valorConsulta, percentualCobertura, paciente);
    }

    public double calcularReembolso(double valorConsulta, PlanoSaude plano, Paciente paciente) {
        if (!autorizador.autorizar(valorConsulta, paciente)) {
            throw new RuntimeException("Consulta não autorizada para reembolso");
        }
        return calculadora.calcular(valorConsulta, plano, paciente);
    }
}
