package br.com.FiapDelivery.model;

public class Moto extends Veiculo {
    private boolean hasBau;

    public Moto(String placa, double capacidade, boolean hasBau){
        super(placa, capacidade);
        this.hasBau = hasBau;
    }

    public boolean hasBau(){
        return hasBau;
    }
}
