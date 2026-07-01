package Itens;

import ENUMS.TipoAlunoItem;
import Tools.*;

public class AlunoItem {
    protected String nome;
    protected TipoAlunoItem tipo;
    protected String efeito;
    protected int precoFichas;

    public AlunoItem(String nome, TipoAlunoItem tipo, String efeito, int precoFichas) {
        this.nome = nome;
        this.tipo = tipo;
        this.efeito = efeito;
        this.precoFichas = precoFichas;
    }

    public String getNome() {
        return nome;
    }

    public TipoAlunoItem getTipo() {
        return tipo;
    }

    public String getEfeito() {
        return efeito;
    }

    public int getPrecoFichas() {
        return precoFichas;
    }

    public void mostrarNome() {
        System.out.println(nome + " - " + precoFichas + " fichas");
    }

    public void mostrarDetalhes() {
        ConsoleColors.println("O item " + nome + " " + efeito + " e custa: " + precoFichas,
                ConsoleColors.RED_BOLD_BRIGHT);
    }
}
