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
    <title>Sessione</title>
</head>
<body>

<h2>Inserisci il tuo nome</h2>

<form method="POST">
    <input type="text" name="nome" required>
    <input type="submit" value="Invia">
</form>

<?php
// Mostriamo i nomi salvati nella sessione
foreach ($_SESSION["studenti"] as $studente) {
    echo "Ciao " . htmlspecialchars($studente) . "<br>";
}
?>

</body>
</html>