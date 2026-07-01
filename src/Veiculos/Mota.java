package Veiculos;

import Itens.AlunoItem;
import ENUMS.TipoMota;


import java.util.ArrayList;

public class Mota extends Veiculo{
    protected ArrayList<AlunoItem> habilidadesMota;
    protected TipoMota tipoMota;

    public Mota(String marca, String modelo, int potenciaCV, double pesoKg, int desgaste, int preco, TipoMota tipoMota, ArrayList<AlunoItem> habilidadesMota) {
        super(marca, modelo, potenciaCV, pesoKg, desgaste, preco);
        this.tipoMota = tipoMota;
        this.habilidadesMota = new ArrayList<AlunoItem>();
    }

    public TipoMota getTipoMota() {
        return tipoMota;
    }

    public void adicionarHabilidadeMota(AlunoItem habilidade) {
        this.habilidadesMota.add(habilidade);
    }

    public AlunoItem obterHabilidadeMota(int index){
        return this.habilidadesMota.get(index);
    }

    public boolean temosHabilidadeMota(){
        return this.habilidadesMota.isEmpty();
    }

    public int quantidadeHabilidadesMota(){
        return this.habilidadesMota.size();
    }

    public void removerHabilidade(AlunoItem habilidadeRemover){
        this.habilidadesMota.remove(habilidadeRemover);
    }


    public void exibirHabilidadesMota(){
        for (int i = 0; i < this.habilidadesMota.size(); i++) {
            System.out.println(i + " - ");
            this.habilidadesMota.get(i).mostrarDetalhes();
            System.out.println("\n");
        }
    }


    @Override
    public void mostrarDetalhes() {
        super.mostrarDetalhes();
        System.out.println("A mota é do tipo: " + tipoMota );
        //criar ciclo for para mostrar habilidades de cada mota
    }
}
