import java.util.HashMap;
import java.util.Map;

public class Rubrica {

    private Map<String, String> contatti;

    public Rubrica() {
        this.contatti = new HashMap<>();
    }

    //Inserisce una nuova coppia (nome, telefono) nella rubrica.

    public void inserisciContatto(String nome, String telefono) {
        contatti.put(nome, telefono);
    }

    // Cancella un contatto a partire dal nome.

    public void cancellaContatto(String nome) {
        contatti.remove(nome);
    }

    //Ricerca il nome di una persona di cui si conosce il numero di telefono.


    public String cercaNomePerNumero(String telefono) {
        for (Map.Entry<String, String> entry : contatti.entrySet()) {
            if (entry.getValue().equals(telefono)) {
                return entry.getKey();
            }
        }
        return null; // Ritorna null se il numero non viene trovato
    }

    // Ricerca il numero di telefono di una persona di cui si conosce il nome.

    public String cercaNumeroPerNome(String nome) {
        return contatti.get(nome);
    }

    // Stampa tutti i contatti presenti nella rubrica.

    public void stampaContatti() {
        if (contatti.isEmpty()) {
            System.out.println("La rubrica è vuota.");
        } else {
            System.out.println("Elenco dei contatti:");
            for (Map.Entry<String, String> entry : contatti.entrySet()) {
                System.out.println("Nome: " + entry.getKey() + ", Telefono: " + entry.getValue());
            }
        }
    }

    public static void main(String[] args) {
        Rubrica miaRubrica = new Rubrica();

        //  Inserimento
        miaRubrica.inserisciContatto("Mario Rossi", "3331234567");
        miaRubrica.inserisciContatto("Anna Bianchi", "3459876543");
        miaRubrica.inserisciContatto("Luca Verdi", "3211122334");

        //  Stampa iniziale
        miaRubrica.stampaContatti();

        //  Ricerca per nome
        String numeroLuca = miaRubrica.cercaNumeroPerNome("Luca Verdi");
        System.out.println("\nNumero di Luca Verdi: " + (numeroLuca != null ? numeroLuca : "Contatto non trovato."));

        //  Ricerca per numero
        String nomeTrovato = miaRubrica.cercaNomePerNumero("3331234567");
        System.out.println("Nome associato al numero 3331234567: " + (nomeTrovato != null ? nomeTrovato : "Contatto non trovato."));

        //  Cancellazione
        miaRubrica.cancellaContatto("Anna Bianchi");
        System.out.println("\nCancellazione di Anna Bianchi...");

        //  Stampa finale
        miaRubrica.stampaContatti();
    }
}