<!DOCTYPE html>
<html lang="it">
<head>
    <title>Ricerca Studenti</title>
</head>
<body>
    <h2>Ricerca di uno studente</h2>

    <form method="GET" action="">
        Inserisci il nome da cercare:
        <input type="text" name="nome">
        <input type="submit" value="Cerca">
    </form>

    <br>
    <table border="1" cellpadding="5">
        <tr>
            <th>ID</th>
            <th>Nome</th>
        </tr>
        <?php
        function cercaStudente($nomeCercato) {
            $studenti = array("Marco", "Luca", "Anna", "Giulia", "Paolo");
            $nomeCercato = trim($nomeCercato);
            $trovato = false;

            for ($i = 0; $i < count($studenti); $i++) {
                if (strcasecmp($studenti[$i], $nomeCercato) == 0) {
                    $trovato = true;
                    echo '<tr><td>' . $i . '</td><td>' . $studenti[$i] . '</td></tr>';
                }
            }

            if (!$trovato) {
                echo '<tr><td colspan="2">Nome non trovato!</td></tr>';
            }
        }

        if (isset($_GET["nome"]) && $_GET["nome"] != "") {
            cercaStudente($_GET["nome"]);
        }
        ?>
    </table>
</body>
</html>