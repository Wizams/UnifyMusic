package it.univaq.disim.lpo.unifymusic.service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Servizio Singleton per la registrazione cronologica degli eventi principali
 * di UnifyMusic su un file di log testuale in modalità append.
 */
public final class LogService {

    // Unica istanza condivisa del servizio (pattern Singleton eager)
    private static final LogService instance = new LogService();

    // Percorso del file su cui vengono scritte e lette le righe di log
    private Path logPath;

    // Formattatore per data e ora dei singoli eventi (es. 2026-12-21 17:30:12)
    private final DateTimeFormatter formatter;

    // Costruttore privato: impedisce di creare altre istanze con "new LogService()"
    private LogService() {
        this.logPath = Path.of("data", "unifymusic.log");
        this.formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    /**
     * Restituisce l'unica istanza condivisa di {@code LogService}.
     *
     * @return l'istanza Singleton del servizio di logging
     */
    public static LogService getInstance() {
        return instance;
    }

    /**
     * Modifica il percorso del file di log utilizzato dal servizio.
     * Utile ad esempio nei test per scrivere su un file separato.
     *
     * @param logPath nuovo percorso del file di log (non può essere {@code null})
     * @throws IllegalArgumentException se {@code logPath} è {@code null}
     */
    public synchronized void setLogPath(Path logPath) {
        if (logPath == null) {
            throw new IllegalArgumentException("Il percorso del file di log non può essere null.");
        }
        this.logPath = logPath;
    }

    /**
     * Aggiunge una nuova riga formattata in fondo al file di log.
     * Se il file o la cartella genitore non esistono ancora, vengono creati automaticamente.
     * Eventuali errori di I/O vengono segnalati su {@code System.err} senza bloccare l'applicazione.
     *
     * @param tipo categoria dell'evento da registrare; se {@code null}, viene usata {@link TipoEvento#ERRORE}
     * @param messaggio descrizione testuale dell'evento; se {@code null}, viene scritta una stringa vuota
     */
    public synchronized void registra(TipoEvento tipo, String messaggio) {
        // Valori di sicurezza per evitare NullPointerException o testo "null" nel file di log
        TipoEvento categoria = (tipo != null) ? tipo : TipoEvento.ERRORE;
        String testo = (messaggio != null) ? messaggio : "";

        // Costruzione della riga nel formato: [data ora] [TIPO] messaggio
        String timestamp = LocalDateTime.now().format(formatter);
        String riga = String.format("[%s] [%s] %s", timestamp, categoria, testo);

        try {
            // Se il percorso include una cartella genitore (es. "data"), assicuriamoci che esista
            Path parent = logPath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            // try-with-resources: chiude automaticamente il BufferedWriter anche in caso di errore
            // CREATE crea il file se manca; APPEND aggiunge in fondo senza cancellare le vecchie righe
            try (BufferedWriter bw = Files.newBufferedWriter(
                    logPath,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND)) {
                bw.write(riga);
                bw.newLine();
            }
        } catch (IOException e) {
            // Un problema sul file di log non deve mai interrompere il normale uso dell'app
            System.err.println("Impossibile scrivere sul file di log: " + e.getMessage());
        }
    }

    /**
     * Registra un evento di tipo {@link TipoEvento#ERRORE}, includendo tipo e messaggio
     * dell'eccezione se presente.
     *
     * @param messaggio descrizione dell'operazione fallita; se {@code null}, usa un testo predefinito
     * @param errore eccezione o errore verificatosi (può essere {@code null})
     */
    public void registraErrore(String messaggio, Throwable errore) {
        String dettaglio = (messaggio != null) ? messaggio : "Errore applicativo";
        if (errore != null) {
            // getSimpleName() ricava solo il nome della classe (es. "IOException") senza il package
            dettaglio += " | " + errore.getClass().getSimpleName() + ": " + errore.getMessage();
        }
        registra(TipoEvento.ERRORE, dettaglio);
    }

    /**
     * Legge e restituisce tutte le righe attualmente salvate nel file di log.
     *
     * @return lista contenente le righe del log, oppure una lista vuota se il file non esiste
     *         o non è leggibile
     */
    public synchronized List<String> leggiLog() {
        // Evita errori nel caso in cui non sia ancora stato registrato alcun evento
        if (!Files.exists(logPath)) {
            return new ArrayList<>();
        }
        try {
            return Files.readAllLines(logPath, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Impossibile leggere il file di log: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
