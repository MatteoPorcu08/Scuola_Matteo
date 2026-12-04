<?php
session_start();

// Creiamo l'array nella sessione
if (!isset($_SESSION["studenti"])) {
    $_SESSION["studenti"] = array();
}

// Inseriamo un nuovo nome
if (isset($_POST["nome"]) && $_POST["nome"] != "") {

    $nome = $_POST["nome"];

    $_SESSION["studenti"][] = $nome;
}
?>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Archivio Studenti</title>
</head>
<body>

<h2>Inserisci il tuo nome</h2>

<form method="POST">
    Inserisci un nome:
    <input type="text" name="nome">

    <input type="submit" value="Aggiungi">
    <input type="submit" name="stampa" value="Stampa">
    <input type="submit" name="reset" value="Resetta archivio">
    <input type="submit" name="cerca" value="Cerca">
</form>

<h3>Elenco degli studenti:</h3>

<?php

//STAMPA studenti
if (isset($_POST['stampa'])) {
    for ($i = 0; $i < count($_SESSION["studenti"]); $i++) {
        echo $_SESSION["studenti"][$i] . "<br>";

    }
}

//RESET DEI CAMPI
if (isset($_POST['reset'])) {
    $_SESSION["studenti"] = null;

}

//RICERCA studente
if (isset($_POST['cerca'])) {
    for ($i = 0; $i < count($_SESSION["studenti"]); $i++) {
        if ($_SESSION["studenti"][$i] == $_POST['nome']) {
            echo $_SESSION["studenti"][$i] . "<br>";
        }
    }
}

?>

</body>
</html>