<?php
session_start();

// Se viene inserito un nome
if (isset($_POST["nome"])) {
    $_SESSION["nome"] = $_POST["nome"];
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
// Se il nome è salvato nella sessione
if (isset($_SESSION["nome"])) {
    echo "Ciao " . htmlspecialchars($_SESSION["nome"]);
}
?>

</body>
</html>