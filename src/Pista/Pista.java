package Pista;

import java.util.ArrayList;

public class Pista {
    protected String nome;
    protected double tempo;
    protected double tempoRecordeSeg;
    protected double distanciaVoltaM;
    protected int quantidadeVoltas;
    protected ArrayList<Momento> momentosPista;

    public Pista(String nome, double tempo, double tempoRecordeSeg, double distanciaVoltaM, int quantidadeVoltas, ArrayList<Momento> momentosPista) {
        this.nome = nome;
        this.tempo = tempo;
        this.tempoRecordeSeg = tempoRecordeSeg;
        this.distanciaVoltaM = distanciaVoltaM;
        this.quantidadeVoltas = quantidadeVoltas;
        this.momentosPista = new ArrayList<Momento>();
    }

    public String getNome() {
        return nome;
    }

    public double getTempo() {
        return tempo;
    }

    public double getTempoRecordeSeg() {
        return tempoRecordeSeg;
    }

    public double getDistanciaVoltaM() {
        return distanciaVoltaM;
    }

    public int getQuantidadeVoltas() {
        return quantidadeVoltas;
    }

    public ArrayList<Momento> getMomentosPista() {
        return momentosPista;
    }


}
