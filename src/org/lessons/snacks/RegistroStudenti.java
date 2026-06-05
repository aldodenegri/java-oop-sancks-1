package org.lessons.snacks;

public class RegistroStudenti {
    private Studente[] studenti;

    public RegistroStudenti() {
        this.studenti = new Studente[10];
    }

    public void aggiungiStudente(Studente studente){
        if(studente != null){
            for(int i = 0; i < studenti.length; i++){
                if(studenti[i] == null){
                    studenti[i] = studente;
                    break;
                }
            }
        }
        else {
            System.out.println("Studente non valido. Impossibile aggiungere uno studente null.");
        }
    }
    public void stampaStudenti(){
        System.out.println("Elenco studenti:");
        for(Studente studente : studenti){
            if(studente != null){
                System.out.println(studente.studenteComeString());
            }
        }
    }
}
