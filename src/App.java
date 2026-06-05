import org.lessons.snacks.RegistroStudenti;
import org.lessons.snacks.Studente;
import org.lessons.snacks.ContoBancario;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Studente studente1 = new Studente("Mario", "Rossi", 20);
        Studente studente2 = new Studente("Luigi", "Verdi", 22);
        RegistroStudenti registro = new RegistroStudenti();
        registro.aggiungiStudente(studente1);
        registro.aggiungiStudente(studente2);
        registro.stampaStudenti();

        ContoBancario conto = new ContoBancario(12345, 1234);
        Scanner scanner = new Scanner(System.in);
        Integer pinDaUtente;
        System.out.print("Inserisci il PIN per effettuare un deposito: ");
        pinDaUtente = scanner.nextInt();
        if (pinDaUtente == null || pinDaUtente != 1234) {
            System.out.println("PIN errato. Impossibile effettuare il deposito.");
        }
        else {
            conto.deposita(1000, pinDaUtente);
            System.out.println("Saldo dopo deposito: " + conto.getSaldo());
            pinDaUtente = null;
        }
        System.out.print("Inserisci il PIN per effettuare un prelievo: ");
        pinDaUtente = scanner.nextInt();
        if (pinDaUtente == null || pinDaUtente != 1234) {
            System.out.println("PIN errato. Impossibile effettuare il prelievo.");
        }
        else {
            conto.preleva(200, pinDaUtente);
            System.out.println("Saldo dopo prelievo: " + conto.getSaldo());
        }
        scanner.close();
    }
}
