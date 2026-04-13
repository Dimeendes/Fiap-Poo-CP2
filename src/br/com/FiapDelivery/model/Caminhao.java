package br.com.FiapDelivery.model;

public class Caminhao extends Veiculo {
    private int numeroEixos;

    public Caminhao(String placa, double capacidade, int numeroEixos){
        super(placa, capacidade);
        setNumeroEixos(numeroEixos);
    }

    public int getNumeroEixos(){
        return numeroEixos;
    }

    private void setNumeroEixos(int numeroEixos){
        if(numeroEixos <= 0){
            System.out.println("Quantidade inválida de eixos");
        }
        this.numeroEixos = numeroEixos;
    }
}
