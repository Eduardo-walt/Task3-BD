$sizes = @(100, 300, 500, 800, 1000, 2000, 3000)
$threads = @(2, 4, 8, 12)

foreach ($n in $sizes) {
    foreach ($t in $threads) {
        Write-Host "=== Ejecutando n=$n con $t hilos ==="
        
        # Repite 3 veces para mayor precisión
        for ($i = 1; $i -le 3; $i++) {
            Write-Host "  - Repetición $i"
            mvn -q exec:java "-Dexec.args=$n $t"
        }
        
        Write-Host ""
    }
}
