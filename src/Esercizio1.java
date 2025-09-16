import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class Esercizio1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Inserisci il numero di parole N: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        Set<String> paroleInserite = new HashSet<>();
        Set<String> paroleDuplicate = new HashSet<>();

        System.out.println("Inserisci le " + n + " parole:");
        for (int i = 0; i < n; i++) {
            String parola = scanner.nextLine();
            if (!paroleInserite.add(parola)) {

                paroleDuplicate.add(parola);
            }
        }

        // Stampa tutte le parole duplicate
        System.out.println("\nParole duplicate: " + paroleDuplicate);

        // Stampa il numero di parole distinte
        System.out.println("Numero di parole distinte: " + paroleInserite.size());

        // Stampa l'elenco delle parole distinte
        System.out.println("Elenco delle parole distinte: " + paroleInserite);

        scanner.close();
    }
}