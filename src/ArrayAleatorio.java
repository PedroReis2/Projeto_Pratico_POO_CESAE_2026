import java.util.ArrayList;
import java.util.Collections;

public class ArrayAleatorio {

    public static void main(String[] args) {

        ArrayList<String> lista = new ArrayList<String>();
        lista.add("Armando");
        lista.add("Jessica");
        lista.add("Paulinha");
        lista.add("Deborah");
        lista.add("Luana");
        lista.add("Paulão");
        lista.add("Bia");
        lista.add("Irrita");
        lista.add("Rita");
        lista.add("Sofia");
        lista.add("Nuno");
        lista.add("João");
        lista.add("Filipe");
        lista.add("Barbara");
        lista.add("Miguel");
        lista.add("Leandro");
        lista.add("Leida");
        lista.add("Renan");
        lista.add("Pedro");

        // Método para baralhar o Array
        Collections.shuffle(lista);

        System.out.println(lista);

        System.out.println();

        // Imprimir os 3 primeiros (serão 3 aleatórios)
        for (int i = 0; i < 3; i++) {
            System.out.println(lista.get(i));
        }
    }
}