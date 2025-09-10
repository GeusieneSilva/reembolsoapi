package br.edu.infnet.geusiene.reembolsoapi.service;

import br.edu.infnet.geusiene.reembolsoapi.model.Paciente;


public class CalculadoraReembolso {

    public double calcular(double valorConsulta, double percentualCobertura) {
        return valorConsulta * percentualCobertura / 100;
    }

    public double calcular(double valorConsulta, double percentualCobertura, Paciente paciente) {
        return calcular(valorConsulta, percentualCobertura);
    }

    public double calcular(double valorConsulta, PlanoSaude plano, Paciente paciente) {
        return calcular(valorConsulta, plano.getPercentualCobertura());
    }
}
