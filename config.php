<?php
$host = "localhost";
$user = "root";
$password = "";
$database = "барилгачид_db";

$conn = mysqli_connect($host, $user, $password, $database);

if (!$conn) {
    die("Холболт амжилтгүй: " . mysqli_connect_error());
}

session_start();
?>