package Veiculos;

import Itens.*;
import java.util.ArrayList;

public abstract class Veiculo {
    protected String marca;
    protected  String modelo;
    protected  int potenciaCV;
    protected double pesoKg;
    protected int desgaste;
    protected  int preco;
    protected ArrayList<AlunoItem> itens;

    public Veiculo(String marca, String modelo, int potenciaCV, double pesoKg, int desgaste, int preco){
        this.marca = marca;
        this.modelo = modelo;
        this.potenciaCV = potenciaCV;
        this.pesoKg = pesoKg;
        this.desgaste = desgaste;
        this.preco = preco;
        this.itens = new ArrayList<AlunoItem>();
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getPotenciaCV() {
        return potenciaCV;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public int getDesgaste() {
        return desgaste;
    }

    public int getPreco() {
        return preco;
    }

    public void setPotenciaCV(int potenciaCV) {
        this.potenciaCV = potenciaCV;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public void setDesgaste(int desgaste) {
        this.desgaste = desgaste;
    }
    public ArrayList<AlunoItem> getItens() {
        return itens;
    }

    public void adicionarItem(AlunoItem item) {
        this.itens.add(item);
    }

    public void removerItem(AlunoItem item) {
        this.itens.remove(item);
    }

    public boolean temItens() {
        return !this.itens.isEmpty();
    }

    public void mostrarDetalhes(){
        System.out.println("O veiculo " + modelo + " da marca " +  marca + ", possui " + potenciaCV + " cavalos, pesa " + pesoKg + "Kg, custa " + preco + "€ | desgaste atual: " + desgaste);
    }
}
