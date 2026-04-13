package br.com.FiapDelivery.model;

public class Veiculo {
    private String placa;
    private double capacidade;
    
    public Veiculo(String placa, double capacidade){
        setPlaca(placa);
        setCapacidade(capacidade);
    }

    public String getPlaca(){
        return placa;
    }

    private void setPlaca(String placa){
        if(placa == null || placa.trim().isEmpty()){
            System.out.println("Placa inválida");
            return;
        }
        this.placa = placa;
    }

    public double getCapacidade(){
        return capacidade;
    }

    private void setCapacidade(double capacidade){
        if(capacidade < 0){
            System.out.println("Capacidade não pode ser negativa");
            return;
        }
        this.capacidade = capacidade;
    }
}
