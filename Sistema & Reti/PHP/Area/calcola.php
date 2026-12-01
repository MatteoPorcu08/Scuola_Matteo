<?php

    $r=$_POST['raggio'];
    $h=$_POST['altezza'];

    $area=2*pi()*$r*($r+$h);

    $volume=pi()*pow($r,2)*$h;

    echo "<h1>Area: $area</h1>";
    echo "<h1>Volume: $volume</h1>";
?>