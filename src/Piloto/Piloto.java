package Piloto;

import Itens.*;
import Veiculos.*;
import Pista.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Piloto {
    protected String nome;
    protected int fichasCorrida;
    protected Veiculo veiculoAtual;
    protected int vitorias;

    public Piloto(String nome, int fichasCorrida, Veiculo veiculoAtual, int vitorias) {
        this.nome = nome;
        this.fichasCorrida = fichasCorrida;
        this.veiculoAtual = veiculoAtual;
        this.vitorias = 0;

    }

    public String getNome() {
        return nome;
    }

    public int getFichasCorrida() {
        return fichasCorrida;
    }

    public Veiculo getVeiculoAtual() {
        return veiculoAtual;
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setFichasCorrida(int fichasCorrida) {
        this.fichasCorrida = fichasCorrida;
    }

    public void setVeiculoAtual(Veiculo veiculoAtual) {
        this.veiculoAtual = veiculoAtual;
    }

    public void adicionarVitoria() {
        this.vitorias++;
    }

    public AlunoItem escolherItem() {
        Scanner input = new Scanner(System.in);

        if (!veiculoAtual.temItens()) {
            System.out.println("Este veiculo nao tem poderes disponiveis.");
            return null;
        }

        for (int i = 0; i < veiculoAtual.getItens().size(); i++) {
            AlunoItem item = veiculoAtual.getItens().get(i);
            System.out.println((i + 1) + " - " + item.getNome()
                    + " | " + item.getPrecoFichas() + " fichas");
        }

        System.out.print("Sua escolha: ");
        int escolha = input.nextInt() - 1;

        if (escolha < 0 || escolha >= veiculoAtual.getItens().size()) {
            System.out.println("Opcao invalida.");
            return null;
        }

        AlunoItem item = veiculoAtual.getItens().get(escolha);
        veiculoAtual.removerItem(item);

        return item;
    }

    public double corrida(Pista pista) {
        // Guarda o tempo total que o piloto vai demorar na corrida inteira
        double tempoTotal = 0;

        // Repete a corrida pelo número de voltas definido na pista
        for (int volta = 1; volta <= pista.getQuantidadeVoltas(); volta++) {

            // Calcula o desempenho do veículo nesta volta.
            // Mais potência melhora o desempenho.
            // Mais peso e mais desgaste pioram o desempenho.
            double denominador = (1.6 * veiculoAtual.getPotenciaCV())
                    - (0.2 * veiculoAtual.getPesoKg())
                    - (0.5 * veiculoAtual.getDesgaste());

            // Evita divisão por zero ou por número negativo.
            // Se o veículo estiver muito mau, usamos 1 como desempenho mínimo.
            if (denominador <= 0) {
                denominador = 1;
            }

            // Calcula o tempo base da volta.
            // Quanto maior for a distância, maior o tempo.
            // Quanto melhor for o desempenho, menor o tempo.
            double tempoVolta = pista.getDistanciaVoltaM() / denominador;

            // Percorre todos os momentos da pista:
            // curvas, gravilha, pista molhada, obstáculos, etc.
            for (Momento momento : pista.getMomentosPista()) {

                // Calcula o atraso causado por este momento da pista.
                // O peso e a potência do veículo influenciam o atraso.
                double atrasoMomento = ((veiculoAtual.getPesoKg() * momento.getAtrasoPeso())
                        + (veiculoAtual.getPotenciaCV() * momento.getAtrasoPotencia())) / 100;

                // Soma o atraso ao tempo desta volta
                tempoVolta += atrasoMomento;
            }

            // Soma o tempo desta volta ao tempo total da corrida
            tempoTotal += tempoVolta;

            // No fim de cada volta, o desgaste do veículo aumenta em 20
            veiculoAtual.setDesgaste(veiculoAtual.getDesgaste() + 20);
        }

        // Devolve o tempo final da corrida
        return tempoTotal;
    }

    public double correrUmaVolta(Pista pista) {
        double denominador = (1.6 * veiculoAtual.getPotenciaCV())
                - (0.2 * veiculoAtual.getPesoKg())
                - (0.5 * veiculoAtual.getDesgaste());

        if (denominador <= 0) {
            denominador = 1;
        }

        double tempoVolta = pista.getDistanciaVoltaM() / denominador;

        for (Momento momento : pista.getMomentosPista()) {
            double atrasoMomento = ((veiculoAtual.getPesoKg() * momento.getAtrasoPeso())
                    + (veiculoAtual.getPotenciaCV() * momento.getAtrasoPotencia())) / 100;

            tempoVolta += atrasoMomento;
        }

        veiculoAtual.setDesgaste(veiculoAtual.getDesgaste() + 20);

        return tempoVolta;
    }


}
