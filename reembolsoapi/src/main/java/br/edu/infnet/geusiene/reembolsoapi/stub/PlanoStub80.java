package br.edu.infnet.geusiene.reembolsoapi.stub;

import br.edu.infnet.geusiene.reembolsoapi.service.PlanoSaude;

public class PlanoStub80 implements PlanoSaude {
    @Override
    public double getPercentualCobertura() {
        return 80;
    }
}
