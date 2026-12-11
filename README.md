# Progetto OOP

*Progetto di OOP per l'esame*

## Cos'è

Un piccolo gioco desktop realizzato in Java 25. Il giocatore apre pacchetti per ottenere carte, le raccoglie nel proprio inventario e le schiera in scontri. Ogni carta ha statistiche, un livello e può avere oggetti equipaggiati.

## Stack tecnologico

- **Java 25** per il gioco
- **Swing** per l'interfaccia grafica
- **Jackson 3** per la persistenza dei dati
- **Gradle** come build tool
- **JUnit** per i test unitari
- **Git** per il version control
- **GitHub Actions** per la CI (compilazione e test automatici)

Caffeine e HikariCP con SQLite sono stati presi in considerazione ma esclusi dalla prima versione: con un solo utente concorrente e un database SQLite locale, caching e connection pooling probabilmente non darebbero un beneficio visibile.

## Stato attuale

Le classi principali dei modelli, dei repository e della persistenza sono definite. Sono già implementati il caricamento delle carte e degli oggetti da JSON, il salvataggio e il caricamento del giocatore, gli inventari, l'assegnazione degli oggetti alle carte e gli effetti degli oggetti. Sono inoltre presenti la selezione dell'avversario, il ciclo di combattimento, il calcolo dell'esperienza e la scrittura del registro dei risultati.

L'apertura dei pacchetti non è ancora implementata. Il nuovo gioco e il caricamento sono gestiti dal menu iniziale; il pulsante **Combatti** è visibile ma il relativo gestore non avvia ancora l'interfaccia completa del combattimento.

## Game loop

Il ciclo di gioco attuale è:

1. Il giocatore apre un pacchetto e ottiene alcune carte.
2. Le carte ottenute vengono aggiunte all'inventario.
3. Il giocatore sceglie una carta da schierare.
4. Il gioco seleziona una carta avversaria di livello simile.
5. Le due carte si scontrano secondo le regole di combattimento.
6. Il risultato viene mostrato e, se necessario, salvato.


---

### Selezione dell’avversario

`CombatService` seleziona casualmente una carta della stessa rarità della carta schierata.

Prima dell'inizio del combattimento, il codice calcola valori casuali per livello, vita, attacco e difesa dell'avversario. Il livello può variare di un livello in meno, restare invariato oppure aumentare di un livello; vita, attacco e difesa hanno rispettivamente variazioni casuali nell'intervallo da -5 a +5, da -2 a +2 e da -2 a +2, con limiti minimi a 1.

---

### Assegnazione dei punti esperienza

Il codice verifica direttamente la soglia necessaria per passare dal livello corrente al livello successivo:

$$\mathrm{XP}(lvl) = 5 \cdot lvl^2 + 50 \cdot lvl + 100$$

Ogni carta parte dal livello 0. Quando i suoi XP accumulati raggiungono la soglia del livello successivo, il livello viene incrementato. I combattimenti assegnano un valore casuale tra 50 e 150 XP alla carta vincitrice.

---


### Apertura dei pacchetti (non ancora implementata)

Ogni pacchetto contiene 5 carte. Quando l'utente clicca **«Apri pacchetto»**, il gioco sceglie casualmente un tipo di pacchetto tra quelli disponibili, tutti con la stessa probabilità. Genera un indice casuale tra `0` e `numeroDiPackType - 1` e seleziona il pacchetto corrispondente. Il weighted raffle viene usato solo per estrarre la rarità delle carte.

| Tipo di pacchetto | Comune | Non comune | Rara | Epica |
|---|---:|---:|---:|---:|
| Base | 70 | 20 | 8 | 2 |
| Argento | 45 | 30 | 20 | 5 |
| Oro | 20 | 30 | 35 | 5 |

I valori della tabella sono **pesi di estrazione**, non percentuali garantite. Per ogni carta, il gioco somma i pesi del pacchetto estratto, genera un numero casuale compreso tra 1 e il totale e determina la rarità corrispondente usando gli intervalli cumulativi. Poi sceglie casualmente una carta disponibile di quella rarità. La procedura viene ripetuta 5 volte.

Le probabilità effettive di ciascuna rarità si ottengono dividendo il relativo peso per la somma dei pesi del pacchetto.


### Utilizzo di AI Generativa

Nel progetto è stata utilizzata l'ai generativa per la generazione degli asset, per degli aiuti sul codice per swing (maggiormente centraggio di cose) e alcuni fix sulle action di github e come brain storming (pensare al game loop e idee)