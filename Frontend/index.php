
<?php
$url = 'http://localhost:3000/listadoPets';
// Manejo de errores
$data = @file_get_contents($url, true);
//JSON to array
$pet = json_decode($data, true);
?>

<html>
    <head>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
        <link rel="icon" href="data:,">
    </head>
<body>
    <table class="table table-dark table-striped">
        <thead>
            <h1>Listado de mascotas</h1>
            <tr>    
                <th>ID</th>
                <th>NAME</th>
                <th>CHIP</th>
                <th>CATEGORY</th>
                <th>BORN</th>
                <th>ADOPT</th>
               
            </tr>
        </thead>
        <tbody>

        <?php if (!empty($pet)): ?>
            <?php foreach ($pet as $p): ?>
                <tr>
                    <td><?php echo $p['id']; ?></td>
                    <td><?php echo $p['name']; ?></td>
                    <td><?php echo $p['chip']; ?></td>
                    <td><?php echo $p['category']; ?></td>
                    <td><?php echo $p['born']; ?></td>
                    <td><?php echo $p['adopt']; ?></td>
                    
                </tr>
            <?php endforeach; ?>
        <?php endif; ?>
        
        </tbody>
    </table>
</body>

</html>