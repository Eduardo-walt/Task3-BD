import csv

input_file = "../data/resultados.txt"
output_file = "../data/resultados.csv"

rows = []

size = None
threads = None
seq = None
exec_t = None
streams = None
atomic = None

# LECTURA EN UTF-16 (CLAVE)
with open(input_file, "r", encoding="utf-16") as f:
    for line in f:
        line = line.strip()

        if line.startswith("Matrix size:"):
            size = int(line.split(":")[1].split("x")[0].strip())

        elif line.startswith("Threads:"):
            threads = int(line.split(":")[1].strip())

        elif line.startswith("Sequential:"):
            seq = float(line.split(":")[1].replace("ms", "").strip())

        elif line.startswith("Executor:") and "speedup" not in line:
            exec_t = float(line.split(":")[1].replace("ms", "").strip())

        elif line.startswith("Streams:") and "speedup" not in line:
            streams = float(line.split(":")[1].replace("ms", "").strip())

        elif line.startswith("Atomic:") and "speedup" not in line:
            atomic = float(line.split(":")[1].replace("ms", "").strip())

        # Cuando ya tenemos los 4 tiempos → guardamos fila
        if seq is not None and exec_t is not None and streams is not None and atomic is not None:
            rows.append([size, threads, seq, exec_t, streams, atomic])
            seq = exec_t = streams = atomic = None

# Escribir CSV
with open(output_file, "w", newline="") as csvfile:
    writer = csv.writer(csvfile)
    writer.writerow(["size", "threads", "seq", "exec", "streams", "atomic"])
    writer.writerows(rows)

print("CSV generado correctamente:", output_file)
print("Filas:", len(rows))
