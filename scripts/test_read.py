with open("../data/resultados.txt", "r", encoding="latin-1") as f:
    for i in range(20):
        print(repr(f.readline()))
