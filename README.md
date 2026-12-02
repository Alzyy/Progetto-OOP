# Progetto OOP

*Progetto di OOP per l'esame*

## Cos'è

Un piccolo gioco desktop realizzato in Java 25. Il giocatore apre pacchetti per ottenere carte, le raccoglie nel proprio inventario e le schiera in scontri. Ogni carta ha statistiche, un livello e può avere oggetti equipaggiati.

## Stack tecnologico

- **Java 25** per il gioco
- **Swing** per l'interfaccia grafica
- **SQLite** come database
- **Jackson 3** per leggere e scrivere file JSON
- **Gradle** come build tool
- **JUnit** per i test unitari
- **Git** per il version control
- **GitHub Actions** per la CI (compilazione e test automatici)

Caffeine e HikariCP sono stati presi in considerazione ma esclusi dalla prima versione: con un solo utente concorrente e un database SQLite locale, caching e connection pooling probabilmente non darebbero un beneficio visibile.

## Game loop

Il ciclo di gioco previsto è semplice:

1. Il giocatore apre un pacchetto e ottiene alcune carte.
2. Le carte ottenute vengono aggiunte all'inventario.
3. Il giocatore sceglie una carta da schierare.
4. Il gioco seleziona una carta avversaria di livello simile.
5. Le due carte si scontrano secondo le regole di combattimento.
6. Il risultato viene mostrato e, se necessario, salvato.


---

### Selezione dell'avversario

Le carte disponibili per gli scontri possono essere mantenute ordinate per livello. Quando il giocatore schiera una carta, una binary search individua la posizione corrispondente al livello della carta. Si seleziona poi un avversario tra le carte vicine, entro un intervallo di livelli definito (per esempio, livello del giocatore ±2).

Se sono presenti più carte candidate, il gioco ne sceglie una casualmente. In questo modo gli avversari restano di livello simile senza rendere ogni scontro identico. La binary search trova il punto di partenza; la scelta casuale tra i candidati evita di dipendere da quale elemento equivalente restituisce la ricerca.

---

### Assegnazione dei punti esperienza

La quantità di XP necessaria per raggiungere il livello `lvl` è calcolata con la formula:

$$\mathrm{XP}(lvl) = 5 \cdot lvl^2 + 50 \cdot lvl + 100$$
La formula è ispirata al sistema di livelli del bot Discord MEE6.

Ogni carta parte dal livello 0. Per ricavare il livello a partire dagli XP accumulati, si usa:

$$L = \left\lfloor \sqrt[3]{0{,}6 \cdot (xp + 225)} - 4{,}5 \right\rfloor$$

La formula può differire di un livello nei primi tre livelli; dal livello 4 in poi, di solito restituisce il livello corretto.

---


### Apertura dei pacchetti

Ogni pacchetto contiene 5 carte. Quando l'utente clicca **«Apri pacchetto»**, il gioco sceglie casualmente un tipo di pacchetto tra quelli disponibili, tutti con la stessa probabilità. Genera un indice casuale tra `0` e `numeroDiPackType - 1` e seleziona il pacchetto corrispondente. Il weighted raffle viene usato solo per estrarre la rarità delle carte.

| Tipo di pacchetto | Comune | Non comune | Rara | Epica |
|---|---:|---:|---:|---:|
| Base | 70 | 20 | 8 | 2 |
| Argento | 45 | 30 | 20 | 5 |
| Oro | 20 | 30 | 35 | 5 |

I valori della tabella sono **pesi di estrazione**, non percentuali garantite. Per ogni carta, il gioco somma i pesi del pacchetto estratto, genera un numero casuale compreso tra 1 e il totale e determina la rarità corrispondente usando gli intervalli cumulativi. Poi sceglie casualmente una carta disponibile di quella rarità. La procedura viene ripetuta 5 volte.

Le probabilità effettive di ciascuna rarità si ottengono dividendo il relativo peso per la somma dei pesi del pacchetto.
