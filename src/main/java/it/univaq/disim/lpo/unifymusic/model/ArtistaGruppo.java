package it.univaq.disim.lpo.unifymusic.model;

import java.util.*;

public class ArtistaGruppo extends Artista {

    private int annoFormazione;
    private List<Artista> componenti;

    //Costruttori
    public ArtistaGruppo() {
        super();
        this.componenti = new ArrayList<>();
    }

    public ArtistaGruppo(String id, String nomeArte, String biografia, GenereMusicale genere, int annoFormazione) {
        super(id, nomeArte, biografia, genere);
        this.annoFormazione = annoFormazione;
        this.componenti = new ArrayList<>();
    }

    //Metodo astratto di Artista
    @Override
    public String getDescrizione() {
        String nome = (getNomeArte() != null) ? getNomeArte() : "Sconosciuto";
        String gen = (getGenere() != null) ? getGenere().getEtichetta() : "";
        String anno = (annoFormazione > 0) ? " (dal " + annoFormazione + ")" : "";
        return "Gruppo musicale: " + nome + anno + " - " + gen + " - " + componenti.size();
    }

    //Getter e Setter
    public int getAnnoFormazione() {
        return annoFormazione;
    }

    public void setAnnoFormazione(int annoFormazione) {
        this.annoFormazione = annoFormazione;
    }

    public List<Artista> getComponenti() {
        return Collections.unmodifiableList(componenti);
    }

    //Metodi per aggiungere e rimuovere un componente
    public void aggiungiComponente(Artista componente) {
        if (componente != null && !componente.equals(this) && !componenti.contains(componente)) {
            componenti.add(componente);
        }
    }

    public void rimuoviComponente(Artista componente) {
        if (componente != null && componenti.size() > 2) {
            componenti.remove(componente);
        }
    }
}
