package it.univaq.disim.lpo.unifymusic.model;

import java.util.*;

public class Album implements Riproducibile, Ricercabile {

    private String id;
    private String titolo;
    private int annoPubblicazione;
    private GenereMusicale genere;
    private String copertina;
    private Artista artista;
    private List<Brano> brani;

    // ---- Costruttori ----

    public Album() {
        this.brani = new ArrayList<>();
    }

    public Album(String id, String titolo, int annoPubblicazione, GenereMusicale genere, String copertina, Artista artista) {
        this.id = id;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.genere = genere;
        this.copertina = copertina;
        this.artista = artista;
        this.brani = new ArrayList<>();
    }


    // ---- Metodi di Album ----

    public void aggiungiBrano(Brano brano){
        if (brano != null && !brani.contains(brano)) {
            brani.add(brano);
            brano.setAlbum(this);
        }
    }

    public void rimuoviBrano(Brano brano){
        if (brano != null && brani.size() > 1 && brani.contains(brano)){
            brani.remove(brano);
            brano.setAlbum(null);
        }
    }


    // ---- Getter e Setter ----

    public String getTitolo(){
        return this.titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public int getAnnoPubblicazione() {
        return annoPubblicazione;
    }

    public void setAnnoPubblicazione(int annoPubblicazione) {
        this.annoPubblicazione = annoPubblicazione;
    }

    public GenereMusicale getGenere() {
        return genere;
    }

    public void setGenere(GenereMusicale genere) {
        this.genere = genere;
    }

    public String getCopertina() {
        return copertina;
    }

    public void setCopertina(String copertina) {
        this.copertina = copertina;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }


    // ---- Metodi di Riproducibile ----

    @Override
    public String getNome() {
        return titolo;
    }

    @Override
    public List<Brano> getBrani() {
        return Collections.unmodifiableList(brani);
    }


    // ---- Metodi di Ricercabile ----

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTestoRicerca() {
        String tit = (titolo != null) ? titolo : "";
        String gen = (genere != null) ? genere.getEtichetta() : "";
        String art = (artista != null && artista.getNomeArte() != null) ? artista.getNomeArte() : "";
        return (tit + " " + gen + " " + art).trim();
    }

    // ---- Metodi di Object ----

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Album)) return false;
        Album album = (Album) obj;
        return Objects.equals(id, album.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        String tit = (titolo != null) ? titolo : "Sconosciuto";
        String art = (artista != null && artista.getNomeArte() != null) ? " - " + artista.getNomeArte() : "";
        String anno = (annoPubblicazione > 0) ? " (pubblicato nel " + annoPubblicazione + ")" : "";
        return tit + art + anno;
    }
}
