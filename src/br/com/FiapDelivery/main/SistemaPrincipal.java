package br.com.FiapDelivery.main;

import br.com.FiapDelivery.model.Caminhao;
import br.com.FiapDelivery.model.Moto;
import br.com.FiapDelivery.model.Pacote;
import br.com.FiapDelivery.model.Rota;
import br.com.FiapDelivery.model.Veiculo;
public class SistemaPrincipal {
    public static void main(String[] args){
        Veiculo caminhao = new Caminhao("ABC1234", 500.0, 1);
        Veiculo moto = new Moto("DEF5678", 15.0, true);
        Pacote pacote1 = new Pacote("BR999", 10.5);
        Pacote pacote2 = new Pacote("US001",2.0);
        
        Rota rota1 = new Rota(pacote1, caminhao);
        Rota rota2 = new Rota(pacote2, moto);

        rota1.IniciarEntrega();
        rota2.IniciarEntrega();
    }
}
