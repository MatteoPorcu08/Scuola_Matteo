<!DOCTYPE html>
<html lang="it">
<head>
    <title>Ricerca Auto</title>
</head>
<body>
    <h2>Ricerca di un'auto per marca</h2>

    <!-- Form per inviare la marca da cercare tramite metodo GET -->
    <form method="GET" action="">
        Inserisci la marca da cercare:
        <input type="text" name="marca">
        <input type="submit" value="Cerca">
    </form>

    <?php
        // Dati iniziali delle auto
        $marche = array("Volvo", "Volvo", "Fiat", "Fiat", "Nissan", "Nissan", "Ferrari");
        $modelli = array("XC40", "XC50", "Panda", "500", "GT-R", "Micra", "F40");
        $veicoli = array(3, 2, 4, 2, 1, 5, 2);

        // Verifichiamo se il parametro del form è stato inviato e non è vuoto
        if (isset($_GET["marca"]) && $_GET["marca"] != "") {
            $marca_cercata = trim($_GET["marca"]);

            $trovato = false;
            $totale_veicoli = 0; // Variabile per accumulare il numero totale di macchine della marca

            echo '<h3>Risultati della ricerca</h3>';
            echo '<table border="1">';
            echo '<tr><th>Indice</th><th>Marca</th><th>Modello</th><th>Quantità</th></tr>';

            // Ciclo for per scorrere gli array paralleli
            for ($i = 0; $i < count($marche); $i++) {
                // Confronto case-insensitive (ignora maiuscole e minuscole)
                if (strcasecmp($marche[$i], $marca_cercata) == 0) {
                    $trovato = true;
                    
                    // Sommiamo la quantità di veicoli al totale della marca
                    $totale_veicoli = $totale_veicoli + $veicoli[$i];

                    // Mostriamo i dati dell'auto trovata nella riga della tabella
                    echo '<tr>';
                    echo '<td>' . $i . '</td>';
                    echo '<td>' . $marche[$i] . '</td>';
                    echo '<td>' . $modelli[$i] . '</td>';
                    echo '<td>' . $veicoli[$i] . '</td>';
                    echo '</tr>';
                }
            }
            echo '</table>';

            // Se abbiamo trovato almeno un'auto, mostriamo il totale complessivo della marca
            if ($trovato == true) {
                echo '<p><b>Numero totale di macchine per la marca ' . htmlspecialchars($marca_cercata) . ': ' . $totale_veicoli . '</b></p>';
            } else {
                echo "<p>Marca non trovata!</p>";
            }
        }
    ?>
</body>
</html>