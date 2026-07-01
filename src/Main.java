import ENUMS.Dificuldade;
import Jogo.Jogo;
import Piloto.Piloto;
import Pista.Pista;
import Veiculos.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Jogo jogo = new Jogo();

        Dificuldade dificuldade = jogo.escolherDificuldade();
        Piloto piloto = jogo.criarPiloto(jogo.obterFichasIniciais(dificuldade));
        ArrayList<Veiculo> veiculos = jogo.criarVeiculos();
        ArrayList<Pista> pistas = jogo.criarPistas();

        jogo.escolherVeiculoInicial(piloto, veiculos);
        Pista pista = jogo.escolherPista(pistas);
        jogo.modoCorrida(piloto, dificuldade, pista);
    }
}
