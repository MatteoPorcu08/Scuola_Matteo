<?php
session_start();

//Creazione dei tre array
if (!isset($_SESSION['marca'])) {
    $_SESSION['marca'] = array();
    $_SESSION['modello'] = array();
    $_SESSION['quantita'] = array();
}

//Inserimento Automobile
if (isset($_POST['inserisci'])) {

    $marca = trim($_POST['marca']);
    $modello = trim($_POST['modello']);
    $quantita = $_POST['quantita'];

    if ($marca != "" && $modello != ""
        && is_numeric($quantita) && $quantita > 0) {

        $_SESSION['marca'][] = $marca;
        $_SESSION['modello'][] = $modello;
        $_SESSION['quantita'][] = $quantita;

        echo "Automobile inserita correttamente!<br>";

    } else {

        echo "Inserire dati validi!<br>";

    }
}

//Reset Archivio
if (isset($_POST['reset'])) {

    $_SESSION['marca'] = array();
    $_SESSION['modello'] = array();
    $_SESSION['quantita'] = array();

    echo "Archivio cancellato!<br>";
}

// Stampa Archivio
if (isset($_POST["stampa"])) {

    echo "<h2>ELENCO AUTOMOBILI</h2>";

    for ($i = 0; $i < count($_SESSION["marca"]); $i++) {

        echo $_SESSION["marca"][$i] . " - ";
        echo $_SESSION["modello"][$i] . " - ";
        echo $_SESSION["quantita"][$i] . " auto";
        echo "<br>";
    }
}

// Calcolo Totali per Marca
if (isset($_POST["totali"])) {

    $totali = array();

    for ($i = 0; $i < count($_SESSION["marca"]); $i++) {

        $m = $_SESSION["marca"][$i];

        if (!isset($totali[$m])) {
            $totali[$m] = 0;
        }

        $totali[$m] = $totali[$m] + $_SESSION["quantita"][$i];
    }
}

//Visualizzazione Totali
echo "<h2>TOTALE AUTO PER MARCA</h2>";

    foreach ($totali as $marca => $numero) {
        echo $marca . ": " . $numero . " auto<br>";
    }

echo "<br><br>";

echo "<a href='concessionaria.html'>Torna al programma</a>";

?>