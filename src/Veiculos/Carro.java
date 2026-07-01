package Veiculos;

import ENUMS.TipoCarro;
import Itens.*;


import java.util.ArrayList;

public class Carro extends Veiculo {
    protected TipoCarro tipoCarro;
    protected ArrayList<AlunoItem> kitCorrida;

    public Carro(String marca, String modelo, int potenciaCV, double pesoKg, int desgaste, int preco, TipoCarro tipoCarro, ArrayList<AlunoItem> kitCorrida) {
        super(marca, modelo, potenciaCV, pesoKg, desgaste, preco);
        this.tipoCarro = tipoCarro;
        this.kitCorrida = new ArrayList<AlunoItem>();
    }

    public void adicionarKitCorrida(AlunoItem modificacao) {
        this.kitCorrida.add(modificacao);
    }

    public AlunoItem obterKitCorrida(int index){
        return this.kitCorrida.get(index);
    }

    public boolean temosKitCorrida(){
        return this.kitCorrida.isEmpty();
    }

    public int quantidadeKitCorrida(){
        return this.kitCorrida.size();
    }

    public void removerKitCorrida(AlunoItem kitCorridaRemover){
        this.kitCorrida.remove(kitCorridaRemover);
    }

    public TipoCarro getTipoCarro() {
        return tipoCarro;
    }

    public void exibirKitCorrida(){
        for (int i = 0; i < this.kitCorrida.size(); i++){
            System.out.println(i + " - ");
            this.kitCorrida.get(i).mostrarDetalhes();
            System.out.println("\n");
        }
    }

    @Override
    public void mostrarDetalhes() {
        super.mostrarDetalhes();
        System.out.println("O carro é do tipo: " + tipoCarro);
    }
}
