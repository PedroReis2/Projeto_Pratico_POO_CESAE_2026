package Jogo;

import ENUMS.*;
import Itens.AlunoItem;
import Piloto.Piloto;
import Veiculos.*;
import Pista.*;
import Tools.Audio;
import Tools.ConsoleColors;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Jogo {
    public ArrayList<AlunoItem> criarItensAlunos() {
        ArrayList<AlunoItem> alunos = new ArrayList<>();

        alunos.add(new AlunoItem("Armando",  TipoAlunoItem.ARMANDO, "bate e perde.", 700));
        alunos.add(new AlunoItem("Jessica",  TipoAlunoItem.JESSICA, "obrigatório trocar de carro ou mota.", 1000));
        alunos.add(new AlunoItem("Paulinha",  TipoAlunoItem.PAULINHA, "atrasa 20 segundos.", 750));
        alunos.add(new AlunoItem("Deborah",  TipoAlunoItem.DEBORAH, "se houver obstáculo, bate.", 1000));
        alunos.add(new AlunoItem("Luana",  TipoAlunoItem.LUANA, "pista fica molhada.", 690));
        alunos.add(new AlunoItem("Paulão",  TipoAlunoItem.PAULAO, "acelera 20 segundos.", 700));
        alunos.add(new AlunoItem("Beatriz",  TipoAlunoItem.BEATRIZ, "joga um obstáculo na pista.", 410));
        alunos.add(new AlunoItem("Rita Semedo",  TipoAlunoItem.IRRITA, "IA faz errar o caminho.", 300));
        alunos.add(new AlunoItem("Rita",  TipoAlunoItem.RITA, "tocar uma música.", 1));
        alunos.add(new AlunoItem("Sofia",  TipoAlunoItem.SOFIA, "poder aleatório.", 240));
        alunos.add(new AlunoItem("Nuno",  TipoAlunoItem.NUNO, "colocou um piloto automático", 120)); //termina entre 1 e 5
        alunos.add(new AlunoItem("Joao",  TipoAlunoItem.JOAO, "você venceu", 2000));
        alunos.add(new AlunoItem("Filipe",  TipoAlunoItem.FILIPE, "você dormiu no volante e perdeu tempo.", 200));
        alunos.add(new AlunoItem("Barbara",  TipoAlunoItem.BARBARA, "utiliza um canhão para atrapalhar outros pilotos.", 600));
        alunos.add(new AlunoItem("Miguel",  TipoAlunoItem.MIGUEL, "troca para outro veiculo.", 190));
        alunos.add(new AlunoItem("Leandro",  TipoAlunoItem.LEANDRO, "Nao sofre atrasos em curvas.", 970));
        alunos.add(new AlunoItem("Leida",  TipoAlunoItem.LEIDA, "faz flashes atrasarem outros pilotos.", 660));
        alunos.add(new AlunoItem("Renan",  TipoAlunoItem.RENAN, "adiciona 1610 fichas e recupera o custo do poder.", 610));
        alunos.add(new AlunoItem("Pedro",  TipoAlunoItem.PEDRO, "dobra imediatamente as fichas atuais e recupera o custo do poder.", 500));

        return alunos;
    }

    public AlunoItem sortearAluno(ArrayList<AlunoItem> alunos) {
        Collections.shuffle(alunos);
        return alunos.get(0);
    }

    public Dificuldade escolherDificuldade() {
        Scanner input = new Scanner(System.in);

        ConsoleColors.title("Escolha a dificuldade");
        ConsoleColors.println("1 - Facil   | 4 voltas | 3000 fichas | poderes preco normal",
                ConsoleColors.GREEN_BOLD_BRIGHT);
        ConsoleColors.println("2 - Normal  | 6 voltas | 2000 fichas | poderes preco normal",
                ConsoleColors.YELLOW_BOLD_BRIGHT);
        ConsoleColors.println("3 - Dificil | 8 voltas | 1500 fichas | poderes custam o dobro",
                ConsoleColors.RED_BOLD_BRIGHT);

        System.out.print("Sua escolha: ");
        int escolha = input.nextInt();

        switch (escolha) {
            case 1:
                return Dificuldade.FACIL;
            case 2:
                return Dificuldade.NORMAL;
            case 3:
                return Dificuldade.DIFICIL;
            default:
                ConsoleColors.warning("Opcao invalida. Foi escolhido Normal por defeito.");
                return Dificuldade.NORMAL;
        }
    }

    public int obterVoltas(Dificuldade dificuldade) {
        switch (dificuldade) {
            case FACIL:
                return 4;
            case DIFICIL:
                return 8;
            default:
                return 6;
        }
    }

    public int obterFichasIniciais(Dificuldade dificuldade) {
        switch (dificuldade) {
            case FACIL:
                return 3000;
            case DIFICIL:
                return 1500;
            default:
                return 2000;
        }
    }

    public int calcularPrecoPoder(AlunoItem item, Dificuldade dificuldade) {
        if (dificuldade == Dificuldade.DIFICIL) {
            return item.getPrecoFichas() * 2;
        }

        return item.getPrecoFichas();
    }

    public Piloto criarPiloto(int fichasIniciais) {
        Scanner input = new Scanner(System.in);

        ConsoleColors.title("Escolha o seu piloto");
        ConsoleColors.println("1 - Vitor", ConsoleColors.CYAN_BOLD_BRIGHT);
        ConsoleColors.println("2 - Bruno", ConsoleColors.CYAN_BOLD_BRIGHT);
        ConsoleColors.println("3 - Sara", ConsoleColors.CYAN_BOLD_BRIGHT);
        ConsoleColors.println("4 - Marcia", ConsoleColors.CYAN_BOLD_BRIGHT);
        ConsoleColors.println("5 - Alex", ConsoleColors.CYAN_BOLD_BRIGHT);

        System.out.print("Sua escolha: ");
        int escolha = input.nextInt();

        String nomePiloto;

        switch (escolha) {
            case 1:
                nomePiloto = "Vítor";
                break;
            case 2:
                nomePiloto = "Bruno";
                break;
            case 3:
                nomePiloto = "Sara";
                break;
            case 4:
                nomePiloto = "Marcia";
                break;
            case 5:
                nomePiloto = "Alex";
                break;
            default:
                nomePiloto = "Vítor";
                System.out.println("Opcao invalida. Foi escolhido Vítor por defeito.");
                break;
        }
        return new Piloto(nomePiloto, fichasIniciais, null, 0);
    }

    public ArrayList<Veiculo> criarVeiculos() {
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        veiculos.add(new Carro("Ferrari", "F1 CESAE", 850, 740, 0, 900, TipoCarro.F1, new ArrayList<>()));

        veiculos.add(new Carro("Mercedes", "W14", 820, 760, 0, 850, TipoCarro.F1, new ArrayList<>()));

        veiculos.add(new Carro("Red Bull", "RB Turbo", 880, 730, 0, 950, TipoCarro.F1, new ArrayList<>()));

        veiculos.add(new Carro("McLaren", "Papaya", 800, 750, 0, 820, TipoCarro.F1, new ArrayList<>()));

        veiculos.add(new Carro("Subaru", "Impreza", 420, 1250, 0, 500, TipoCarro.RALLY, new ArrayList<>()));

        veiculos.add(new Carro("Mitsubishi", "Lancer Evo", 430, 1280, 0, 520, TipoCarro.RALLY, new ArrayList<>()));

        veiculos.add(new Carro("Ford", "Focus Rally", 410, 1220, 0, 480, TipoCarro.RALLY, new ArrayList<>()));

        veiculos.add(new Carro("Toyota", "Yaris Rally", 400, 1190, 0, 470, TipoCarro.RALLY, new ArrayList<>()));

        veiculos.add(new Carro("Porsche", "911 GT3", 510, 1430, 0, 650, TipoCarro.GT, new ArrayList<>()));

        veiculos.add(new Carro("BMW", "M4 GT", 530, 1500, 0, 620, TipoCarro.GT, new ArrayList<>()));
        veiculos.add(new Carro("Audi", "R8 GT", 540, 1480, 0, 680, TipoCarro.GT, new ArrayList<>()));

        veiculos.add(new Carro("Lamborghini", "Huracan GT", 560, 1450, 0, 720, TipoCarro.GT, new ArrayList<>()));

        veiculos.add(new Mota("Yamaha", "R1", 200, 200, 0, 400, TipoMota.SPORT, new ArrayList<>()));

        veiculos.add(new Mota("Kawasaki", "Ninja", 210, 210, 0, 420, TipoMota.SPORT, new ArrayList<>()));

        veiculos.add(new Mota("Ducati", "Panigale", 220, 195, 0, 450, TipoMota.SPORT, new ArrayList<>()));

        veiculos.add(new Mota("Honda", "CBR", 190, 205, 0, 380, TipoMota.NAKED, new ArrayList<>()));

        return veiculos;
    }

    public void escolherVeiculoInicial(Piloto piloto, ArrayList<Veiculo> veiculos) {
        Scanner input = new Scanner(System.in);

        ConsoleColors.title("Escolha o tipo de veiculo");
        ConsoleColors.println("1 - Carros", ConsoleColors.BLUE_BOLD_BRIGHT);
        ConsoleColors.println("2 - Motas", ConsoleColors.PURPLE_BOLD_BRIGHT);
        System.out.print("Sua escolha: ");
        int escolhaTipo = input.nextInt();

        ArrayList<Veiculo> veiculosDisponiveis = new ArrayList<>();

        for (Veiculo veiculo : veiculos) {
            if (escolhaTipo == 1 && veiculo instanceof Carro) {
                veiculosDisponiveis.add(veiculo);
            } else if (escolhaTipo == 2 && veiculo instanceof Mota) {
                veiculosDisponiveis.add(veiculo);
            }
        }

        if (veiculosDisponiveis.isEmpty()) {
            System.out.println("Opcao invalida. Foram apresentados os carros por defeito.");

            for (Veiculo veiculo : veiculos) {
                if (veiculo instanceof Carro) {
                    veiculosDisponiveis.add(veiculo);
                }
            }
        }

        ConsoleColors.title("Escolha o seu veiculo");
        for (int i = 0; i < veiculosDisponiveis.size(); i++) {
            System.out.println((i + 1) + " - " + descreverVeiculo(veiculosDisponiveis.get(i)));
        }

        System.out.print("Sua escolha: ");
        int escolha = input.nextInt() - 1;

        if (escolha < 0 || escolha >= veiculosDisponiveis.size()) {
            System.out.println("Opcao invalida. Foi escolhido o primeiro veiculo.");
            escolha = 0;
        }

        Veiculo veiculoEscolhido = veiculosDisponiveis.get(escolha);
        piloto.setVeiculoAtual(veiculoEscolhido);

        System.out.println("Piloto escolhido: " + piloto.getNome());
        System.out.println("Veiculo escolhido:");
        veiculoEscolhido.mostrarDetalhes();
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

    public ArrayList<Pista> criarPistas() {
        ArrayList<Pista> pistas = new ArrayList<>();

        ArrayList<Momento> momentos1 = new ArrayList<>();

        momentos1.add(new Momento("Curva em U", 0.4, 0.2));

        momentos1.add(new Momento("Pista escorregadia", 0.3, 0.3));

        pistas.add(new Pista("Circuito CESAE", 0, 90, 1200, 3, momentos1));

        ArrayList<Momento> momentos2 = new ArrayList<>();

        momentos2.add(new Momento("Gravilha", 0.6, 0.1));
        momentos2.add(new Momento("Curva apertada", 0.5, 0.2));

        pistas.add(new Pista("Vale dos Bugs", 0, 130, 1800, 3, momentos2));

        ArrayList<Momento> momentos3 = new ArrayList<>();

        momentos3.add(new Momento("Reta longa", 0.1, 0.4));

        momentos3.add(new Momento("Obstaculos na pista", 0.5, 0.3));

        pistas.add(new Pista("Autoestrada Java", 0, 170, 2500, 4, momentos3));

        ArrayList<Momento> momentosFinal = new ArrayList<>();

        momentosFinal.add(new Momento("Curva em S", 0.4, 0.3));

        momentosFinal.add(new Momento("Chuva intensa", 0.6, 0.2));

        momentosFinal.add(new Momento("Zona de obstaculos", 0.5, 0.4));

        momentosFinal.add(new Momento("Reta final", 0.1, 0.5));

        pistas.add(new Pista("Rainbow Road CESAE", 0, 420, 5000, 5, momentosFinal));


        return pistas;
    }

    public Pista escolherPista(ArrayList<Pista> pistas) {
        Scanner input = new Scanner(System.in);

        ConsoleColors.title("Escolha a pista");

        for (int i = 0; i < pistas.size(); i++) {
            Pista pista = pistas.get(i);
            System.out.println((i + 1) + " - " + descreverPista(pista));
        }

        System.out.print("Sua escolha: ");
        int escolha = input.nextInt() - 1;

        if (escolha < 0 || escolha >= pistas.size()) {
            System.out.println("Opcao invalida. Foi escolhida a primeira pista.");
            escolha = 0;
        }

        Pista pistaEscolhida = pistas.get(escolha);
        ConsoleColors.info("Pista escolhida: " + pistaEscolhida.getNome());

        return pistaEscolhida;
    }

    public String descreverPista(Pista pista) {
        return pista.getNome()
                + " | " + pista.getDistanciaVoltaM() + "m por volta"
                + " | recorde " + pista.getTempoRecordeSeg() + "s"
                + " | " + pista.getQuantidadeVoltas() + " voltas base";
    }

    public String sortearPilotoRival(Piloto piloto) {
        ArrayList<String> rivais = new ArrayList<>();

        rivais.add("Vítor");
        rivais.add("Bruno");
        rivais.add("Sara");
        rivais.add("Marcia");
        rivais.add("Alex");

        rivais.remove(piloto.getNome());

        Collections.shuffle(rivais);

        return rivais.get(0);
    }

    public ArrayList<String> criarListaRivais(Piloto piloto) {
        ArrayList<String> rivais = new ArrayList<>();

        rivais.add("Vítor");
        rivais.add("Bruno");
        rivais.add("Sara");
        rivais.add("Marcia");
        rivais.add("Alex");

        rivais.remove(piloto.getNome());

        return rivais;
    }

    public void imprimirRankingRivais(Piloto piloto, double tempoJogador, Random random) {
        ArrayList<String> rivais = criarListaRivais(piloto);
        ArrayList<Double> tempos = new ArrayList<>();

        for (int i = 0; i < rivais.size(); i++) {
            tempos.add(tempoJogador + 5 + (random.nextDouble() * 45));
        }

        for (int i = 0; i < tempos.size() - 1; i++) {
            for (int j = i + 1; j < tempos.size(); j++) {
                if (tempos.get(j) < tempos.get(i)) {
                    double tempoTemporario = tempos.get(i);
                    tempos.set(i, tempos.get(j));
                    tempos.set(j, tempoTemporario);

                    String rivalTemporario = rivais.get(i);
                    rivais.set(i, rivais.get(j));
                    rivais.set(j, rivalTemporario);
                }
            }
        }

        ConsoleColors.println("Ranking dos outros corredores:", ConsoleColors.WHITE_BOLD);

        for (int i = 0; i < rivais.size(); i++) {
            System.out.println((i + 2) + "º lugar - " + rivais.get(i)
                    + " | tempo: " + String.format(java.util.Locale.US, "%.2f", tempos.get(i)) + "s");
        }
    }

    public void imprimirArteFinal(boolean venceu) {
        String caminho;

        if (venceu) {
            caminho = "Resources/Images/won.txt";
        } else {
            caminho = "Resources/Images/lost.txt";
        }

        try {
            System.out.println(Files.readString(Path.of(caminho)));
        } catch (IOException e) {
            System.out.println("Nao foi possivel carregar a imagem final: " + caminho);
        }
    }


    public ArrayList<AlunoItem> sortearTresPoderes(ArrayList<AlunoItem> todosItens) {
        ArrayList<AlunoItem> disponiveis = new ArrayList<>();

        for (AlunoItem item : todosItens) {
            disponiveis.add(item);
        }

        Collections.shuffle(disponiveis);

        ArrayList<AlunoItem> sorteados = new ArrayList<>();

        for (int i = 0; i < 3 && i < disponiveis.size(); i++) {
            sorteados.add(disponiveis.get(i));
        }

        return sorteados;
    }

    public void modoCorrida(Piloto piloto, Dificuldade dificuldade, Pista pista) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        ArrayList<AlunoItem> todosItens = criarItensAlunos();

        int totalVoltas = obterVoltas(dificuldade);

        double tempoTotal = 0;
        boolean armandoPendente = false;
        boolean corridaTerminada = false;
        boolean venceuCorrida = false;

        ConsoleColors.title("Corrida iniciada");
        ConsoleColors.info("Dificuldade: " + dificuldade);
        ConsoleColors.info("Pista: " + pista.getNome());
        ConsoleColors.info("Total de voltas: " + totalVoltas);

        for (int volta = 1; volta <= totalVoltas && !corridaTerminada; volta++) {
            System.out.println();
            ConsoleColors.println("===== VOLTA " + volta + " =====", ConsoleColors.PURPLE_BOLD_BRIGHT);
            ConsoleColors.println("Fichas disponiveis: " + piloto.getFichasCorrida(),
                    ConsoleColors.YELLOW_BOLD_BRIGHT);
            ConsoleColors.println("Garagem da volta: escolha 1 dos 3 poderes.",
                    ConsoleColors.CYAN_BOLD_BRIGHT);

            ArrayList<AlunoItem> poderesDaVolta = sortearTresPoderes(todosItens);

            for (int i = 0; i < poderesDaVolta.size(); i++) {
                AlunoItem poder = poderesDaVolta.get(i);
                int precoPoder = calcularPrecoPoder(poder, dificuldade);
                System.out.println((i + 1) + " - " + poder.getNome() + " - " + precoPoder + " fichas");
            }

            System.out.print("Sua escolha: ");
            int escolha = input.nextInt() - 1;

            if (escolha < 0 || escolha >= poderesDaVolta.size()) {
                System.out.println("Opcao invalida. Nenhum poder foi escolhido.");
            } else {
                AlunoItem itemEscolhido = poderesDaVolta.get(escolha);
                int precoPoder = calcularPrecoPoder(itemEscolhido, dificuldade);

                if (piloto.getFichasCorrida() < precoPoder) {
                    System.out.println("Nao tem fichas suficientes para usar este poder.");
                } else {
                    piloto.setFichasCorrida(piloto.getFichasCorrida() - precoPoder);

                    System.out.println();
                    System.out.println("Poder escolhido: " + itemEscolhido.getNome());
                    System.out.println("Efeito: " + itemEscolhido.getEfeito());
                    System.out.println("Custo aplicado: " + precoPoder + " fichas");

                    switch (itemEscolhido.getTipo()) {
                        case ARMANDO:
                            System.out.println("Armando ativado: o veiculo ficou em risco de bater numa volta futura.");
                            armandoPendente = true;
                            break;

                        case RENAN:
                            piloto.setFichasCorrida(piloto.getFichasCorrida() + 1610 + precoPoder);
                            System.out.println("Renan ativado: ganhou 1610 fichas e recuperou o custo do poder.");
                            System.out.println("Fichas atuais: " + piloto.getFichasCorrida());
                            break;

                        case JESSICA:
                            System.out.println("Jessica ativada: escolha um novo veiculo.");
                            ArrayList<Veiculo> veiculos = criarVeiculos();
                            escolherVeiculoInicial(piloto, veiculos);
                            break;

                        case PAULINHA:
                            System.out.println("Paulinha ativada: perdeu 20 segundos.");
                            tempoTotal += 20;
                            break;

                        case DEBORAH:
                            System.out.println(sortearPilotoRival(piloto)
                                    + " deixou um obstaculo na pista. Deborah fez "
                                    + piloto.getNome() + " bater o veiculo.");
                            corridaTerminada = true;
                            break;

                        case LUANA:
                            int atrasoLuana = random.nextInt(11) + 10;
                            System.out.println("Luana ativada: a pista ficou molhada. Perdeu "
                                    + atrasoLuana + " segundos.");
                            tempoTotal += atrasoLuana;
                            break;

                        case PAULAO:
                            System.out.println("Paulao ativado: ganhou 20 segundos.");
                            tempoTotal = Math.max(0, tempoTotal - 20);
                            break;

                        case BEATRIZ:
                            System.out.println(piloto.getNome() + " usou Beatriz para lancar um obstaculo contra "
                                    + sortearPilotoRival(piloto) + ".");
                            break;

                        case IRRITA:
                            System.out.println("Irrita ativada: a IA mandou para outro caminho. Chegou em ultimo.");
                            corridaTerminada = true;
                            break;

                        case RITA:
                            System.out.println("Rita ativada: musica a tocar.");
                            Audio.playEffect("Resources/Audio/freesound_community-yoshi-99954.wav");
                            break;

                        case SOFIA:
                            AlunoItem itemAleatorio = sortearAluno(todosItens);
                            System.out.println("Sofia ativada: na proxima volta recebeu aleatoriamente "
                                    + itemAleatorio.getNome() + ".");
                            piloto.getVeiculoAtual().adicionarItem(itemAleatorio);
                            break;

                        case NUNO:
                            int posicao = random.nextInt(3) + 1;
                            System.out.println("Nuno ativado: piloto automatico terminou em " + posicao + " lugar.");
                            venceuCorrida = posicao == 1;
                            corridaTerminada = true;
                            break;

                        case JOAO:
                            System.out.println("Joao ativado: corrida encerrada. Voce venceu com o tempo atual.");
                            piloto.adicionarVitoria();
                            venceuCorrida = true;
                            corridaTerminada = true;
                            break;

                        case FILIPE:
                            int atrasoFilipe = random.nextInt(21) + 10;
                            System.out.println("Filipe ativado: dormiu no volante e perdeu "
                                    + atrasoFilipe + " segundos.");
                            tempoTotal += atrasoFilipe;
                            break;

                        case BARBARA:
                            System.out.println(piloto.getNome() + " usou Barbara para atingir "
                                    + sortearPilotoRival(piloto)
                                    + " com o canhao e tirar esse piloto da corrida.");
                            break;

                        case MIGUEL:
                            System.out.println("Miguel ativado: trocou o seu veiculo aleatoriamente.");
                            ArrayList<Veiculo> listaVeiculos = criarVeiculos();
                            Veiculo novoVeiculo = listaVeiculos.get(random.nextInt(listaVeiculos.size()));
                            piloto.setVeiculoAtual(novoVeiculo);
                            novoVeiculo.mostrarDetalhes();
                            break;

                        case LEANDRO:
                            System.out.println("Leandro ativado: os atrasos em curvas serao ignorados futuramente.");
                            break;

                        case LEIDA:
                            System.out.println(piloto.getNome() + " usou Leida para atrapalhar "
                                    + sortearPilotoRival(piloto) + " com flashes.");
                            break;

                        case PEDRO:
                            piloto.setFichasCorrida((piloto.getFichasCorrida() * 2) + precoPoder);
                            System.out.println("Pedro ativado: as fichas atuais foram dobradas e o custo do poder foi recuperado.");
                            System.out.println("Fichas atuais: " + piloto.getFichasCorrida());
                            break;
                    }
                }
            }

            if (!corridaTerminada) {
                double tempoVolta = piloto.correrUmaVolta(pista);
                tempoTotal += tempoVolta;

                System.out.println("Tempo da volta: "
                        + String.format(java.util.Locale.US, "%.2f", tempoVolta) + "s");
                System.out.println("Tempo total: "
                        + String.format(java.util.Locale.US, "%.2f", tempoTotal) + "s");
                imprimirRankingRivais(piloto, tempoTotal, random);

                if (armandoPendente && random.nextInt(100) < 30) {
                    System.out.println("O efeito do Armando aconteceu: o veiculo bateu.");
                    corridaTerminada = true;
                }
            }
        }

        if (!corridaTerminada) {
            venceuCorrida = true;
        }

        int fichasGanhas = 300;

        piloto.setFichasCorrida(piloto.getFichasCorrida() + fichasGanhas);

        System.out.println();
        System.out.println("Corrida terminada!");
        System.out.println("Tempo final: "
                + String.format(java.util.Locale.US, "%.2f", tempoTotal) + " segundos");
        if (venceuCorrida && tempoTotal < pista.getTempoRecordeSeg()) {
            ConsoleColors.success("Parabens! Voce quebrou o recorde original da pista.");
        } else if (venceuCorrida) {
            ConsoleColors.info("Voce venceu a corrida, mas nao bateu o recorde original da pista.");
        }
        System.out.println("Fichas ganhas: " + fichasGanhas);
        System.out.println("Fichas finais: " + piloto.getFichasCorrida());
        imprimirArteFinal(venceuCorrida);
    }
}
