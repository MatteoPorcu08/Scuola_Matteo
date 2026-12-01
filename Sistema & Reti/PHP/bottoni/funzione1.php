<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <title>Bottoni</title>
</head>
<body>
    <form method="post"></form>
        <button type="submit" name="botton1">Invia e attiva funzione</button>
        <button type="submit" name="botton2">Cerca</button>
    </form>

    <?php
    //1. Definisci la funzione PHP che vuoi richiamare
    function miaFunzione() {
        echo "La funzione è stata attivata!";
    }

    //2. Controlla se il form è stato inviato
    if (isset($_POST['botton1'])) {
        miaFunzione(); //Chiama la funzione
    }
    function tuaFunzione() {
        echo "La funzione di ricerca è stata attivata!";
    }

    //3. Controlla se il form è stato inviato
    if (isset($_POST['subimit'])) {
        tuaFunzione(); //Chiama la funzione
    }
    ?>

</body>
</html>