package it.univaq.disim.lpo.unifymusic.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import it.univaq.disim.lpo.unifymusic.exception.DuplicateException;
import it.univaq.disim.lpo.unifymusic.exception.ElementoNonTrovatoException;

// Gestisce elementi che implementano Ricercabile, associandoli al loro ID.
public class Catalogo<T extends Ricercabile> {

    private Map<String, T> elementi;

    // Crea un catalogo vuoto che mantiene l'ordine di inserimento.
    public Catalogo() {
        elementi = new LinkedHashMap<>();
    }

    // Aggiunge un elemento al catalogo.
    // Se l'ID è già presente, lancia DuplicateException.
    public void aggiungi(T elemento) throws DuplicateException {
        if (elemento == null) {
            throw new IllegalArgumentException("L'elemento non può essere null.");
        }

        String id = elemento.getId();

        if (id == null) {
            throw new IllegalArgumentException("L'ID non può essere null.");
        }

        if (elementi.containsKey(id)) {
            throw new DuplicateException("Elemento già presente con ID: " + id);
        }

        // Usa l'ID come chiave per memorizzare l'elemento.
        elementi.put(id, elemento);
    }

    // Rimuove l'elemento associato all'ID indicato.
    // Se l'ID non esiste, lancia ElementoNonTrovatoException.
    public void rimuovi(String id) throws ElementoNonTrovatoException {
        if (id == null) {
            throw new IllegalArgumentException("L'ID non può essere null.");
        }

        if (!elementi.containsKey(id)) {
            throw new ElementoNonTrovatoException(
                    "Elemento non trovato con ID: " + id
            );
        }

        elementi.remove(id);
    }

    // Cerca un elemento tramite il suo ID.
    // Restituisce un Optional contenente l'elemento, oppure vuoto se manca.
    public Optional<T> trovaPerId(String id) {
        if (id == null) {
            throw new IllegalArgumentException("L'ID non può essere null.");
        }

        // get cerca nella mappa; ofNullable gestisce anche un risultato null.
        return Optional.ofNullable(elementi.get(id));
    }

    // Cerca gli elementi che corrispondono al testo indicato.
    public List<T> cerca(String testo) {
        if (testo == null) {
            throw new IllegalArgumentException("Il testo non può essere null.");
        }

        // La lambda accetta un candidato se corrisponde al testo cercato.
        CriterioFiltro<T> regola =
                candidato -> candidato.corrisponde(testo);

        // Passa la regola a filtra, che la esegue su ogni elemento.
        return filtra(regola);
    }

    // Restituisce gli elementi accettati dal filtro ricevuto.
    // Se nessuno viene accettato, restituisce una lista vuota.
    public List<T> filtra(CriterioFiltro<T> filtro) {
        if (filtro == null) {
            throw new IllegalArgumentException("Il filtro non può essere null.");
        }

        List<T> risultati = new ArrayList<>();

        // Scorre gli oggetti contenuti nella mappa.
        for (T elemento : elementi.values()) {
            // Esegue la regola e aggiunge l'elemento se restituisce true.
            if (filtro.accetta(elemento)) {
                risultati.add(elemento);
            }
        }

        // Impedisce modifiche dirette alla lista restituita.
        return Collections.unmodifiableList(risultati);
    }

    // Restituisce tutti gli elementi attraverso una raccolta non modificabile.
    public Collection<T> getTutti() {
        return Collections.unmodifiableCollection(elementi.values());
    }

    // Restituisce una vista non modificabile della mappa con ID e oggetti.
    public Map<String, T> getElementi() {
        return Collections.unmodifiableMap(elementi);
    }

    // Sostituisce la mappa dopo aver controllato le associazioni tra ID e oggetti.
    // Conserva una copia per evitare modifiche tramite la mappa ricevuta.
    public void setElementi(Map<String, T> elementi) {
        if (elementi == null) {
            throw new IllegalArgumentException("La mappa non può essere null.");
        }

        Map<String, T> copia = new LinkedHashMap<>();

        // Scorre le chiavi e recupera gli oggetti associati.
        for (String id : elementi.keySet()) {
            T elemento = elementi.get(id);

            if (id == null || elemento == null) {
                throw new IllegalArgumentException(
                        "ID ed elemento non possono essere null."
                );
            }

            // Verifica che la chiave sia uguale all'ID dell'oggetto.
            if (!id.equals(elemento.getId())) {
                throw new IllegalArgumentException(
                        "La chiave deve coincidere con l'ID dell'elemento."
                );
            }

            copia.put(id, elemento);
        }

        // Sostituisce la mappa solo dopo aver completato tutti i controlli.
        this.elementi = copia;
    }
}