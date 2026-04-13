package br.com.FiapDelivery.model;
public class Rota {
    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo){
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void IniciarEntrega(){
        System.out.println("\n=====Iniciando Entrega=====");
        System.out.println("Levando pacote " + pacote.getCodigo());
        System.out.println("\nPlaca do veiculo de entrega:  " + veiculo.getPlaca());
    }
}
