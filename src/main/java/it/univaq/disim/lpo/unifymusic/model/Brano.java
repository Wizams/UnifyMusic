package it.univaq.disim.lpo.unifymusic.model;

import java.util.*;

public class Brano implements  Ricercabile, Riproducibile{

    private String id;
    private String titolo;
    private int durataSecondi;
    private int annoPubblicazione;
    private GenereMusicale genere;
    private int numeroAscolti;
    private Album album;

    //Costruttori
    public Brano() {
    }

    public Brano(String id, String titolo, int durataSecondi, int annoPubblicazione, GenereMusicale genere) {
        this.id = id;
        this.titolo = titolo;
        this.durataSecondi = durataSecondi;
        this.annoPubblicazione = annoPubblicazione;
        this.genere = genere;
        this.numeroAscolti = 0;
    }

    // ---- metodi di dominio ----
    public Artista getArtista(){
        return (album != null) ? album.getArtista() : null;
    }

    public void incrementaAscolti() {
        this.numeroAscolti++;
    }

    public String getDurataFormattata() {
        int minuti = durataSecondi / 60;
        int secondi = durataSecondi % 60;
        return String.format("%02d:%02d", minuti, secondi);
    }


    // ---- GEtter e Setter ----

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public int getDurataSecondi() {
        return durataSecondi;
    }

    public void setDurataSecondi(int durataSecondi) {
        this.durataSecondi = durataSecondi;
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

    public int getNumeroAscolti() {
        return numeroAscolti;
    }

    public void setNumeroAscolti(int numeroAscolti) {
        this.numeroAscolti = numeroAscolti;
    }

    public Album getAlbum() {
        return album;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }


    // ---- Metodi di Riproducibile ----

    @Override
    public String getNome() {
        return titolo;
    }

    @Override
    public List<Brano> getBrani() {
        List<Brano> lista = new ArrayList<>();
        lista.add(this);
        return Collections.unmodifiableList(lista);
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
        String alb = (album != null && album.getTitolo() != null) ? album.getTitolo() : "";
        String art = (getArtista() != null && getArtista().getNomeArte() != null) ? getArtista().getNomeArte() : "";
        return (tit + " " + gen + " " + alb + " " + art).trim();
    }


    // ---- Metodi di Object ----

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Brano)) return false;
        Brano brano = (Brano) obj;
        return Objects.equals(id, brano.id);
    }

    @Override
    public String toString() {
        String tit = (titolo != null) ? titolo : "Sconosciuto";
        String art = (getArtista() != null && getArtista().getNomeArte() != null) ? getArtista().getNomeArte() : "Artista sconosciuto";
        return tit + " - " + art + " (" + getDurataFormattata() + ")";
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
