package br.com.FiapDelivery.model;

public class Pacote {
    private String codigo;
    private double peso;
    private String status;

    public Pacote(String codigo, double peso){

    this.codigo = codigo;
    setPeso(peso);
    this.status = "Pendente";
    }

    public String getCodigo() {
        return codigo;
    }
    
    public double getPeso(){
        return peso;
    }

    private void setPeso(double peso){
        if(peso <= 0){
            System.out.println("Valor de peso inválido");
            return;
        }
        this.peso = peso;
    }

    public String getStatus(){
        return status;
    }

    private void atualizarStatus(String novoStatus){
        this.status = novoStatus;
    }


}
