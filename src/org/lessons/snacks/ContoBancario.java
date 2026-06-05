package org.lessons.snacks;

public class ContoBancario {
    private int numeroDiConto;
    private double saldo;
    private Integer pin;
    public ContoBancario(int numeroDiConto, Integer pin) {
        this.numeroDiConto = numeroDiConto;
        this.pin = pin;
        this.saldo = 0;
    }

    public int getNumeroDiConto() {
        return numeroDiConto;
    }

    public double getSaldo() {
        return saldo;
    }

    public void deposita(double importo, Integer pin) {
        if (!this.pin.equals(pin)) {
            System.out.println("PIN errato. Impossibile effettuare il deposito.");
            return;
        }
        if (importo > 0) {
            saldo += importo;
        }
        else {
            System.out.println("Importo non valido. Il deposito deve essere maggiore di zero.");
        }
    }

    public void preleva(double importo, Integer pin) {
        if(!this.pin.equals(pin)) {
            System.out.println("PIN errato. Impossibile effettuare il prelievo.");
            return;
        }
        if (importo > 0 && saldo >= importo) {
            saldo -= importo;
        }
        else if (importo <= 0) {
            System.out.println("Importo non valido. Il prelievo deve essere maggiore di zero.");
        }
        else {
            System.out.println("Saldo insufficiente per effettuare il prelievo.");
        }
    }
}
