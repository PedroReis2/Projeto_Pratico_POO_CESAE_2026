package Oficina;

import Itens.*;
import Piloto.Piloto;
import Veiculos.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class Oficina {
    protected ArrayList<Veiculo> garagem; // veiculos que o piloto pode comprar durante o jogo
    protected ArrayList<AlunoItem> stock; // itens que o piloto poderá comprar durante o jogo


    public Oficina(ArrayList<Veiculo> garagem, ArrayList<AlunoItem> stock) {
        this.garagem = new ArrayList<Veiculo>();
        this.stock = new ArrayList<AlunoItem>();
    }

    public ArrayList<Veiculo> getGaragem() {
        return garagem;
    }

    public ArrayList<AlunoItem> getStock() {
        return stock;
    }

    public void imprimirStock() {
        ArrayList<AlunoItem> stockAleatorio = new ArrayList<>(stock);
        Collections.shuffle(stockAleatorio);

        int quantidade = Math.min(6, stockAleatorio.size());

        System.out.println("** STOCK DA OFICINA **");

        for (int i = 0; i < quantidade; i++) {
            System.out.println((i + 1) + " - " + stockAleatorio.get(i).getNome()
                    + " | " + stockAleatorio.get(i).getPrecoFichas() + " fichas");
        }
    }

    public void imprimirGaragem() {
        ArrayList<Veiculo> garagemAleatoria = new ArrayList<>(garagem);
        Collections.shuffle(garagemAleatoria);

        int quantidade = Math.min(12, garagemAleatoria.size());

        System.out.println("** GARAGEM DA OFICINA **");

        for (int i = 0; i < quantidade; i++) {
            System.out.println((i + 1) + " - " + descreverVeiculo(garagemAleatoria.get(i)));
        }
    }

    public void venderItem(Piloto piloto) {
        Scanner input = new Scanner(System.in);

        if (stock.isEmpty()) {
            System.out.println("A oficina nao tem itens disponíveis.");
            return;
        }

        System.out.println("** COMPRAR ITEM **");

        for (int i = 0; i < stock.size(); i++) {
            System.out.println((i + 1) + " - " + stock.get(i).getNome()
                    + " | " + stock.get(i).getPrecoFichas() + " fichas");
        }

        System.out.print("Sua escolha: ");
        int escolha = input.nextInt() - 1;

        if (escolha < 0 || escolha >= stock.size()) {
            System.out.println("Opção invalida.");
            return;
        }

        AlunoItem itemEscolhido = stock.get(escolha);

        if (piloto.getFichasCorrida() < itemEscolhido.getPrecoFichas()) {
            System.out.println("Nao tem fichas suficientes.");
            return;
        }

        Veiculo veiculoAtual = piloto.getVeiculoAtual();

        veiculoAtual.adicionarItem(itemEscolhido);

        piloto.setFichasCorrida(piloto.getFichasCorrida() - itemEscolhido.getPrecoFichas());
        stock.remove(itemEscolhido);

        System.out.println("Item comprado com sucesso.");
    }

    public void venderVeiculo(Piloto piloto) {
        Scanner input = new Scanner(System.in);

        if (garagem.isEmpty()) {
            System.out.println("A oficina nao tem veículos disponíveis.");
            return;
        }

        System.out.println("** COMPRAR VEICULO **");

        for (int i = 0; i < garagem.size(); i++) {
            System.out.println((i + 1) + " - " + descreverVeiculo(garagem.get(i)));
        }

        System.out.print("Sua escolha: ");
        int escolha = input.nextInt() - 1;

        if (escolha < 0 || escolha >= garagem.size()) {
            System.out.println("Opção invalida.");
            return;
        }

        Veiculo veiculoEscolhido = garagem.get(escolha);

        if (piloto.getFichasCorrida() < veiculoEscolhido.getPreco()) {
            System.out.println("Não tem fichas suficientes.");
            return;
        }

        piloto.setVeiculoAtual(veiculoEscolhido);
        piloto.setFichasCorrida(piloto.getFichasCorrida() - veiculoEscolhido.getPreco());
        garagem.remove(veiculoEscolhido);

        System.out.println("Veículo comprado com sucesso.");
    }

    public String descreverVeiculo(Veiculo veiculo) {
        String descricao = veiculo.getMarca() + " " + veiculo.getModelo()
                + " | " + veiculo.getPotenciaCV() + "CV"
                + " | " + veiculo.getPesoKg() + "Kg"
                + " | desgaste " + veiculo.getDesgaste()
                + " | " + veiculo.getPreco() + " fichas";

        if (veiculo instanceof Carro carro) {
            descricao += " | carro " + carro.getTipoCarro();
        } else if (veiculo instanceof Mota mota) {
            descricao += " | mota " + mota.getTipoMota();
        }

        return descricao;
    }
}
