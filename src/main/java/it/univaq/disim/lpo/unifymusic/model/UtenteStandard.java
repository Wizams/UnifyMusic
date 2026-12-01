package it.univaq.disim.lpo.unifymusic.model;

import java.time.LocalDate;
import java.util.*;

import it.univaq.disim.lpo.unifymusic.exception.BranoNonTrovatoException;
import it.univaq.disim.lpo.unifymusic.exception.DuplicateException;
import it.univaq.disim.lpo.unifymusic.exception.ElementoNonTrovatoException;

public class UtenteStandard extends Utente {

    private List<Playlist> playlist;
    private Playlist preferiti;
    private CodaRiproduzione coda;
    private List<VoceCronologia> cronologia;


    // Crea un utente con i dati personali e le raccolte vuote.
    public UtenteStandard(String id, String nome, String cognome,
                          String email, LocalDate dataNascita) {
        super(id, nome, cognome, email, dataNascita);

        playlist = new ArrayList<>();
        preferiti = new Playlist(
                "Canzoni Preferite",
                "I brani preferiti dell'utente"
        );
        coda = new CodaRiproduzione();
        cronologia = new ArrayList<>();
    }

    // L'utente standard non può gestire il catalogo musicale.
    @Override
    public boolean puoGestireCatalogo() {
        return false;
    }

    // Crea una playlist personale, la salva e la restituisce.
    public Playlist creaPlaylist(String nome, String descrizione) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "Il nome non può essere nullo o vuoto."
            );
        }

        Playlist nuova = new Playlist(nome, descrizione);

        playlist.add(nuova);

        return nuova;
    }

    // Rinomina una playlist presente tra quelle dell'utente.
    public void rinominaPlaylist(Playlist p, String nuovoNome)
            throws ElementoNonTrovatoException {

        if (nuovoNome == null || nuovoNome.isBlank()) {
            throw new IllegalArgumentException(
                    "Il nome non può essere nullo o vuoto."
            );
        }

        Playlist trovata = cercaPlaylistPersonale(p);

        trovata.rinomina(nuovoNome);
    }

    // Elimina una playlist personale.
    // I brani rimangono disponibili nel catalogo musicale.
    public void eliminaPlaylist(Playlist p)
            throws ElementoNonTrovatoException {

        Playlist trovata = cercaPlaylistPersonale(p);

        playlist.remove(trovata);
    }

    // Cerca la playlist conservata dall'utente, confrontando gli ID tramite equals.
    private Playlist cercaPlaylistPersonale(Playlist p)
            throws ElementoNonTrovatoException {

        if (p == null) {
            throw new IllegalArgumentException(
                    "La playlist non può essere null."
            );
        }

        for (Playlist corrente : playlist) {
            if (corrente.equals(p)) {
                return corrente;
            }
        }

        throw new ElementoNonTrovatoException(
                "Playlist non presente tra quelle dell'utente."
        );
    }

    // Aggiunge un brano ai preferiti.
    // La classe Playlist controlla null e duplicati.
    public void aggiungiAiPreferiti(Brano b)
            throws DuplicateException {

        preferiti.aggiungiBrano(b);
    }

    // Rimuove un brano dai preferiti.
    // La classe Playlist segnala se il brano non è presente.
    public void rimuoviDaiPreferiti(Brano b)
            throws BranoNonTrovatoException {

        preferiti.rimuoviBrano(b);
    }

    // Controlla se il brano è presente nei preferiti.
    public boolean isPreferito(Brano b) {
        if (b == null) {
            throw new IllegalArgumentException(
                    "Il brano non può essere null."
            );
        }

        return preferiti.getBrani().contains(b);
    }

    // Registra un ascolto e incrementa il contatore del brano.
    public void registraAscolto(VoceCronologia voce) {
        controllaVoce(voce);

        cronologia.add(voce);

        voce.brano().incrementaAscolti();
    }

    // Controlla che una voce della cronologia contenga dati validi.
    private void controllaVoce(VoceCronologia voce) {
        if (voce == null || voce.brano() == null || voce.dataOra() == null) {
            throw new IllegalArgumentException(
                    "La voce, il brano e la data devono essere presenti."
            );
        }

        if (voce.durataAscoltata() < 0) {
            throw new IllegalArgumentException(
                    "La durata ascoltata non può essere negativa."
            );
        }
    }

    // Somma i secondi effettivamente ascoltati presenti nella cronologia.
    public int getTempoTotaleAscolto() {
        int totale = 0;

        for (VoceCronologia voce : cronologia) {
            totale = totale + voce.durataAscoltata();
        }

        return totale;
    }

    // Restituisce al massimo "limite" brani, dal più ascoltato al meno ascoltato.
    public List<Brano> getTopBrani(int limite) {
        if (limite < 0) {
            throw new IllegalArgumentException(
                    "Il limite non può essere negativo."
            );
        }

        Map<Brano, Integer> conteggi = new LinkedHashMap<>();

        // Conta quante volte ciascun brano compare nella cronologia.
        for (VoceCronologia voce : cronologia) {
            Brano brano = voce.brano();

            if (!conteggi.containsKey(brano)) {
                conteggi.put(brano, 0);
            }

            conteggi.put(brano, conteggi.get(brano) + 1);
        }

        List<Brano> risultati = new ArrayList<>();

        // Sceglie ogni volta il brano più ascoltato tra quelli rimasti.
        while (!conteggi.isEmpty() && risultati.size() < limite) {
            Brano migliore = null;
            int massimo = -1;

            for (Brano brano : conteggi.keySet()) {
                if (conteggi.get(brano) > massimo) {
                    migliore = brano;
                    massimo = conteggi.get(brano);
                }
            }

            risultati.add(migliore);

            // Lo rimuove solo dalla mappa temporanea dei conteggi.
            conteggi.remove(migliore);
        }

        return Collections.unmodifiableList(risultati);
    }

    // Classifica gli artisti contando gli ascolti personali dei loro brani.
    public List<Artista> getTopArtisti(int limite) {
        if (limite < 0) {
            throw new IllegalArgumentException(
                    "Il limite non può essere negativo."
            );
        }

        Map<Artista, Integer> conteggi = new LinkedHashMap<>();

        for (VoceCronologia voce : cronologia) {
            Artista artista = voce.brano().getArtista();

            // Esclude dalla classifica i brani senza artista associato.
            if (artista != null) {
                if (!conteggi.containsKey(artista)) {
                    conteggi.put(artista, 0);
                }

                conteggi.put(artista, conteggi.get(artista) + 1);
            }
        }

        List<Artista> risultati = new ArrayList<>();

        // Sceglie ogni volta l'artista con più ascolti tra quelli rimasti.
        while (!conteggi.isEmpty() && risultati.size() < limite) {
            Artista migliore = null;
            int massimo = -1;

            for (Artista artista : conteggi.keySet()) {
                if (conteggi.get(artista) > massimo) {
                    migliore = artista;
                    massimo = conteggi.get(artista);
                }
            }

            risultati.add(migliore);

            conteggi.remove(migliore);
        }

        return Collections.unmodifiableList(risultati);
    }

    // Suggerisce brani dello stesso genere dei preferiti.
    // Esclude i brani già presenti nei preferiti.
    public List<Brano> suggerisciBrani(Libreria lib) {
        if (lib == null) {
            throw new IllegalArgumentException(
                    "La libreria non può essere null."
            );
        }

        List<GenereMusicale> generi = new ArrayList<>();

        // Raccoglie i generi dei preferiti senza ripeterli.
        for (Brano brano : preferiti.getBrani()) {
            GenereMusicale genere = brano.getGenere();

            if (genere != null && !generi.contains(genere)) {
                generi.add(genere);
            }
        }

        List<Brano> suggeriti = new ArrayList<>();

        // Cerca nel catalogo i brani con uno dei generi raccolti.
        for (Brano brano : lib.getBrani().getTutti()) {
            if (generi.contains(brano.getGenere()) && !isPreferito(brano)) {
                suggeriti.add(brano);
            }
        }

        return Collections.unmodifiableList(suggeriti);
    }

    // Restituisce una lista non modificabile delle playlist personali.
    public List<Playlist> getPlaylist() {
        return Collections.unmodifiableList(playlist);
    }

    // Restituisce la playlist dei preferiti, separata dalle altre.
    public Playlist getPreferiti() {
        return preferiti;
    }

    // Restituisce la coda utilizzata per gestire l'ordine dei brani.
    public CodaRiproduzione getCoda() {
        return coda;
    }

    // Restituisce una lista non modificabile degli ascolti registrati.
    public List<VoceCronologia> getCronologia() {
        return Collections.unmodifiableList(cronologia);
    }

    // Sostituisce le playlist personali con una copia controllata della lista.
    public void setPlaylist(List<Playlist> playlist)
            throws DuplicateException {

        if (playlist == null) {
            throw new IllegalArgumentException(
                    "La lista delle playlist non può essere null."
            );
        }

        List<Playlist> copia = new ArrayList<>();

        for (Playlist p : playlist) {
            if (p == null || p.equals(preferiti)) {
                throw new IllegalArgumentException(
                        "Playlist nulla o coincidente con i preferiti."
                );
            }

            if (copia.contains(p)) {
                throw new DuplicateException(
                        "Playlist già presente."
                );
            }

            copia.add(p);
        }

        this.playlist = copia;
    }

    // Sostituisce i preferiti mantenendoli separati dalle playlist personali.
    public void setPreferiti(Playlist preferiti) {
        if (preferiti == null || playlist.contains(preferiti)) {
            throw new IllegalArgumentException(
                    "Preferiti nulli o già presenti tra le playlist personali."
            );
        }

        this.preferiti = preferiti;
    }

    // Sostituisce la coda di riproduzione.
    public void setCoda(CodaRiproduzione coda) {
        if (coda == null) {
            throw new IllegalArgumentException(
                    "La coda non può essere null."
            );
        }

        this.coda = coda;
    }

    // Ripristina la cronologia senza incrementare nuovamente gli ascolti.
    public void setCronologia(List<VoceCronologia> cronologia) {
        if (cronologia == null) {
            throw new IllegalArgumentException(
                    "La cronologia non può essere null."
            );
        }

        List<VoceCronologia> copia = new ArrayList<>();

        for (VoceCronologia voce : cronologia) {
            controllaVoce(voce);
            copia.add(voce);
        }

        this.cronologia = copia;
    }
}