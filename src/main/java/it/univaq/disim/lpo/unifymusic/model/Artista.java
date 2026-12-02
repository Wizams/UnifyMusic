package it.univaq.disim.lpo.unifymusic.model;

import java.util.*;

public abstract class Artista implements Ricercabile {

    private String id;
    private String nomeArte;
    private String biografia;
    private GenereMusicale genere;
    private List<Album> discografia;

    //COSTRUTTORI

    public Artista(){
        this.discografia = new ArrayList<>();
    }

    public Artista(String id, String nomeArte, String biografia, GenereMusicale genere){
        this.id = id;
        this.nomeArte = nomeArte;
        this.biografia = biografia;
        this.genere = genere;
        this.discografia = new ArrayList<>();
    }

    //Metodo astratto

    public abstract String getDescrizione();


    //Getter e Setter

    public List<Album> getDiscografia(){
        return Collections.unmodifiableList(discografia);
    }

    public void setDiscografia(List<Album> discografia){
        this.discografia = discografia;
    }

    public void setID (String id){
        this.id = id;
    }

    public String getNomeArte() {
        return nomeArte;
    }

    public void setNomeArte(String nomeArte) {
        this.nomeArte = nomeArte;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public GenereMusicale getGenere() {
        return genere;
    }

    public void setGenere(GenereMusicale genere) {
        this.genere = genere;
    }


    //Metodi per aggiungere e rimuovere un album dalla discografia

    public void aggiungiAlbum(Album album){
        if (album != null && !discografia.contains(album)) {
            discografia.add(album);
            album.setArtista(this);
        }
    }

    public void rimuoviAlbum(Album album){
        if (album != null && discografia.contains(album)) {
            discografia.remove(album);
            album.setArtista(null);
        }
    }


    // Metodi di Ricercabile

    @Override
    public String getId(){
        return this.id;
    }

    @Override
    public String getTestoRicerca() {
        String nome = (nomeArte != null) ? nomeArte : "";
        String bio = (biografia != null) ? biografia : "";
        String gen = (genere != null) ? genere.getEtichetta() : "";
        return (nome + " " + bio + " " + gen).trim();
    }


    //Metodi di Object

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Artista)) return false;
        Artista artista = (Artista) obj;
        return Objects.equals(id, artista.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        String nome = (nomeArte != null) ? nomeArte : "Sconosciuto";
        String gen = (genere != null ? genere.getEtichetta() : "nessun genere");
        return nome + " (" + gen + ")";
    }
}
