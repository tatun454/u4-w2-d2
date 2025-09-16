import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Esercizio2 {

    //Genera e restituisce una lista ordinata di N interi casuali da 0 a 100.
    public static List<Integer> generaListaCasuale(int n) {
        List<Integer> lista = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            lista.add(random.nextInt(101)); // Genera un numero tra 0 e 100
        }
        Collections.sort(lista);
        return lista;
    }

    //Accetta una lista e ne restituisce una nuova composta dagli elementi originali in ordine inverso.

    public static List<Integer> creaListaInversa(List<Integer> lista) {
        List<Integer> nuovaLista = new ArrayList<>(lista); // Copia la lista originale
        List<Integer> listaInversa = new ArrayList<>(lista);
        Collections.reverse(listaInversa);
        nuovaLista.addAll(listaInversa);
        return nuovaLista;
    }

    /**
     * Stampa i valori di una lista in base a un flag booleano.
     * Se il booleano è true, stampa i valori in posizioni pari.
     * Se il booleano è false, stampa i valori in posizioni dispari.
     */
    public static void stampaLista(List<Integer> lista, boolean stampaPari) {
        System.out.print("Elementi in posizioni " + (stampaPari ? "pari" : "dispari") + ": ");
        int inizio = stampaPari ? 0 : 1;
        for (int i = inizio; i < lista.size(); i += 2) {
            System.out.print(lista.get(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Esempio di utilizzo delle tre funzioni
        int N = 10;
        List<Integer> listaGenerata = generaListaCasuale(N);
        System.out.println("Lista generata e ordinata: " + listaGenerata);

        List<Integer> listaConInverso = creaListaInversa(listaGenerata);
        System.out.println("Lista con elementi originali e inversi: " + listaConInverso);

        stampaLista(listaConInverso, true);  // Stampa posizioni pari
        stampaLista(listaConInverso, false); // Stampa posizioni dispari
    }
}