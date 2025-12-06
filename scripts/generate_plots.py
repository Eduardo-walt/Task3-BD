import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

df = pd.read_csv("../data/resultados.csv")

# create plot folder
import os
os.makedirs("../plots", exist_ok=True)

# tiempo vs tamaño
def plot_time_vs_size():
    plt.figure(figsize=(10,6))
    for col in ["seq", "exec", "streams", "atomic"]:
        subset = df.groupby("size")[col].mean()
        plt.plot(subset.index, subset.values, marker="o", label=col)

    plt.xlabel("Matrix size (n x n)")
    plt.ylabel("Tiempo (ms)")
    plt.title("Tiempo promedio por tamaño")
    plt.legend()
    plt.grid(True)
    plt.savefig("../plots/tiempo_vs_tamaño.png")
    plt.close()

# speedup vs hilos
def plot_speedup_vs_threads():
    df2 = df.copy()
    df2["speedup_exec"] = df2["seq"] / df2["exec"]
    df2["speedup_streams"] = df2["seq"] / df2["streams"]
    df2["speedup_atomic"] = df2["seq"] / df2["atomic"]

    plt.figure(figsize=(10,6))
    for col in ["speedup_exec", "speedup_streams", "speedup_atomic"]:
        subset = df2.groupby("threads")[col].mean()
        plt.plot(subset.index, subset.values, marker="o", label=col)

    plt.xlabel("Threads")
    plt.ylabel("Speedup")
    plt.title("Speedup promedio por número de hilos")
    plt.legend()
    plt.grid(True)
    plt.savefig("../plots/speedup_vs_threads.png")
    plt.close()

# eficiencia vs hilos
def plot_efficiency():
    df2 = df.copy()
    df2["eff_exec"] = (df2["seq"] / df2["exec"]) / df2["threads"]
    df2["eff_streams"] = (df2["seq"] / df2["streams"]) / df2["threads"]
    df2["eff_atomic"] = (df2["seq"] / df2["atomic"]) / df2["threads"]

    plt.figure(figsize=(10,6))
    for col in ["eff_exec", "eff_streams", "eff_atomic"]:
        subset = df2.groupby("threads")[col].mean()
        plt.plot(subset.index, subset.values, marker="o", label=col)

    plt.xlabel("Threads")
    plt.ylabel("Eficiencia")
    plt.title("Eficiencia por número de hilos")
    plt.legend()
    plt.grid(True)
    plt.savefig("../plots/eficiencia_vs_threads.png")
    plt.close()

plot_time_vs_size()
plot_speedup_vs_threads()
plot_efficiency()

print("Gráficas generadas en /plots")
