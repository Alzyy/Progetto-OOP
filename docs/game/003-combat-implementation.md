### Combattimento

Il sistema di combattimento è organizzato tra `CombatService`, `Combat` e `CombatRepository`. Il servizio prepara l'avversario e avvia i turni fino alla determinazione del vincitore; il risultato viene registrato dal repository.

#### Avvio e coppia di combattimento

`CombatService.startCombatAndWait(Card playerCard, Card enemyCard)` usa `playerCard` per selezionare e preparare l'avversario tramite `getCardForCombat(playerCard)`. Avvia quindi un `Combat` usando `enemyCard` come carta attaccante e l'avversario generato come avversario: il parametro `enemyCard` non viene sostituito dal risultato di `getCardForCombat`. Prima dell'avvio vengono utilizzati gli oggetti associati alle due carte ricevute dal metodo, tranne la pozione di salute.

La classe `Combat` conserva l'identificatore UUID, la carta attaccante e l'avversario. Espone inoltre il vincitore e i punti esperienza assegnati.

#### Selezione dell'avversario

`getCardForCombat(Card card)` evita di restituire una carta con lo stesso nome della carta del giocatore e sceglie una carta casuale della stessa rarità. La carta viene modificata con:

- livello casuale nell'intervallo -1, 0 e +1 rispetto al livello iniziale;
- vita casuale nell'intervallo -5/+5;
- attacco casuale nell'intervallo -2/+2;
- difesa casuale nell'intervallo -2/+2.

Tutti i valori calcolati hanno un minimo pari a 1. Vengono inoltre aggiunti all'avversario oggetti casuali, se la carta del giocatore possiede oggetti associati.

#### Turni e danni

Il metodo `Combat.attack()` alterna gli attacchi tra attaccante e avversario. Il danno base è `attacco - difesa`, limitato a zero. A ogni colpo viene estratto un valore casuale:

- fino a 20%: danno doppio;
- fino al 70%: danno base;
- oltre il 70%: colpo mancato.

La vita del difensore viene ridotta a zero o più. Quando uno dei due arriva a zero, `Combat` registra il vincitore.

Alla vittoria vengono assegnati casualmente da 50 a 150 XP al vincitore e viene scritto il risultato nel registro dei combattimenti.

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

Il metodo `logCombat(String combatLog)` scrive il testo con `Files.writeString()` usando `CREATE` e `APPEND`, aggiungendo la voce allo storico senza cancellare i combattimenti precedenti. Al momento il testo scritto non contiene automaticamente un carattere di nuova riga finale.

Il repository costruisce attualmente il percorso con:

```java
System.getProperty("user.dir") + ".cardgame" + File.separator + "combat.log"
```

Il percorso attuale non usa `System.getProperty("user.home")` e può quindi non corrispondere alla directory utente `~/.cardgame`. Il metodo `load()` chiama `mkdirs()` sul `File` `combat.log` quando il file non esiste; questo controllo non distingue la directory dal file e dovrebbe essere corretto creando prima la directory padre e poi il file.

#### Interfaccia

Il pulsante **Combatti** presente in `MainMenu` ha già il collegamento al relativo handler, ma `handleCombatClick(ActionEvent e)` non contiene ancora la logica necessaria per avviare un combattimento.

I pulsanti **Le tue carte** e **Inventario** aprono rispettivamente le liste delle carte e degli oggetti del giocatore. Il pulsante **Esci** conferma e avvia la procedura di spegnimento con salvataggio.

#### Stato attuale

La struttura attuale collega:

1. la carta scelta dal giocatore;
2. una carta avversaria selezionata dal repository;
3. un oggetto `Combat` che conserva la coppia;
4. i turni e il calcolo del risultato;
5. la registrazione del vincitore tramite `CombatRepository`;
6. l'aggiornamento dell'esperienza della carta vincitrice.


