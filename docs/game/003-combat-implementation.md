### Combattimento

Il sistema di combattimento è organizzato tra `CombatService` e `CombatRepository`. La logica completa non è ancora implementata: al momento esistono la struttura base del servizio, la coppia di carte e il registro dei risultati.

#### Coppia di combattimento

`CombatService` contiene una `ConcurrentHashMap<Card, Card>` chiamata `combatPairs`. La mappa è pensata per associare una carta del giocatore alla carta avversaria.

```java
private final ConcurrentHashMap<Card, Card> combatPairs;
private final CardRepository repo;
```

Il costruttore riceve un `CardRepository`, ma oggi inizializza il campo `repo` tramite `CardRepository.getInstance()` anziché conservare il parametro ricevuto.

Al momento `CombatService` non espone ancora metodi per:

- scegliere una carta avversaria;
- selezionare la rarità o il livello dell'avversario;
- eseguire i turni di combattimento;
- calcolare danni, vittorie e sconfitte;
- assegnare esperienza;
- aggiornare la vita delle carte;
- registrare il risultato.

#### Selezione dell'avversario

Nel progetto è prevista la selezione casuale di una carta avversaria della stessa rarità della carta del giocatore. Il livello dell'avversario dovrebbe essere vicino a quello del giocatore, con una variazione tra -2 e +2 livelli.

Questa logica non è ancora presente in `CombatService`.

#### Log dei combattimenti

`CombatRepository` è responsabile della creazione e della scrittura dello storico dei combattimenti.

Ogni voce è pensata nel formato:

```text
(%uuid) %c1 vs %c2 - Winner: %winner
```

Per esempio:

```text
(123e4567-e89b-12d3-a456-426614174000) Fireball vs Icebolt - Winner: Fireball
```

Il metodo `logCombat(String combatLog)` scrive il testo con `Files.writeString()` usando `CREATE` e `APPEND`, quindi aggiunge una riga allo storico senza cancellare i combattimenti precedenti.

Il percorso attuale viene costruito con:

```java
System.getProperty("user.dir") + ".cardgame" + File.separator + "combat.log"
```

La directory prevista per i dati utente è `~/.cardgame`, mentre il percorso attuale dovrebbe essere corretto usando `System.getProperty("user.home")` e `File.separator` o `Path`.

Il metodo `load()` verifica il file con `exists()` e poi chiama `mkdirs()` quando il file non esiste. Essendo `combatLogs` un `File` che rappresenta il file `combat.log`, il metodo dovrebbe verificare e creare prima la directory padre, poi il file di log quando necessario.

#### Interfaccia

Il pulsante **Combatti** presente in `MainMenu` ha già il collegamento al relativo handler, ma `handleCombatClick(ActionEvent e)` non contiene ancora la logica necessaria per avviare un combattimento.

Anche i pulsanti **Le tue carte**, **Inventario** e **Esci** hanno metodi separati da completare o integrare nel menu principale.

#### Stato previsto

La struttura futura del combattimento dovrebbe collegare:

1. la carta scelta dal giocatore;
2. una carta avversaria selezionata dal repository;
3. una coppia salvata in `CombatService`;
4. i turni e il calcolo del risultato;
5. la registrazione del vincitore tramite `CombatRepository`;
6. l'eventuale aggiornamento di esperienza, livello e vita delle carte.


