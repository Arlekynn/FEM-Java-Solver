# 🌡️ 2D Heat Transfer FEM Solver

[![English](https://img.shields.io/badge/Language-English-blue)](#english-version)
[![Polski](https://img.shields.io/badge/Język-Polski-red)](#wersja-polska)

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-Clean%20Code-success?style=for-the-badge)

![Heat Transfer Simulation GIF](heat_transfer_simulation.gif)

---

## English Version

### 📖 About the Project
A custom, highly efficient 2D heat transfer simulator built from scratch using the **Finite Element Method (FEM)**. This project focuses on solving partial differential equations related to heat conduction, while strictly adhering to software engineering best practices, memory optimization, and SOLID principles.

### 🚀 Key Features
* **Dynamic Meshing:** Adaptive algorithms independent of hardcoded constraints, capable of handling varying grid sizes and boundary conditions.
* **Numerical Integration:** Implemented Gauss quadrature with dynamic integration scheme selection (from 1 up to 5 points).
* **Visual Output:** Built-in rendering engine generating temperature heatmaps (.png frames) using the HSB color model, ready for animation compilation.
* **Memory Efficiency:** Local matrices (H, C) and vectors (P) are computed on-the-fly and immediately aggregated into the global system, minimizing the RAM footprint even for high-density meshes.
* **Clean Architecture:** Strict separation between geometric modeling and the numerical engine.
* **Dependency Injection:** The simulation engine is decoupled from the underlying mathematical library using the Adapter pattern, allowing seamless swapping of math engines.

### 🛠️ Tech Stack
* **Language:** Java
* **Build Tool:** Maven
* **Math Library:** EJML (Efficient Java Matrix Library) - injected via a custom adapter.

### ⚙️ Getting Started
1. Clone the repository:

```bash
   git clone [https://github.com/](https://github.com/)Arlekynn/FEM-Java-Solver.git
```
2. Navigate to the project directory:

```bash
   cd FEM-Java-Solver
```
3. Build and run the project using Maven:
```bash
   mvn clean compile exec:java -Dexec.mainClass="pl.mamcarz.fem.Main"
```
(Ensure test_case.csv is present in the root directory or adjust the path in the code)

4. Check the results:
   Simulation frames will be generated in the /out_frames directory.



# 🌡️ 2D Heat Transfer FEM Solver

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![EJML](https://img.shields.io/badge/Math-EJML-blue?style=for-the-badge)
![Architecture](https://img.shields.io/badge/Architecture-Clean%20Code-success?style=for-the-badge)

![Symulacja przepływu ciepła](heat_transfer_simulation.gif)

---

### 📖 O projekcie
Wydajny, autorski symulator przepływu ciepła w przestrzeni 2D oparty na **Metodzie Elementów Skończonych (MES/FEM)**. Projekt rozwiązuje równania różniczkowe przewodnictwa cieplnego, kładąc jednocześnie ogromny nacisk na inżynierię oprogramowania, optymalizację pamięci oraz zasady SOLID.

### 🚀 Główne cechy
* **Dynamiczna siatka:** Brak "magicznych liczb" – algorytmy automatycznie dopasowują się do topologii i rozmiaru siatki wejściowej oraz warunków brzegowych.
* **Całkowanie numeryczne:** Zaimplementowana kwadratura Gaussa z możliwością dynamicznego wyboru schematu całkowania (od 1 do 5 punktów).
* **Renderowanie wyników:** Wbudowany moduł generujący klatki z mapami ciepła (heatmap) w formacie `.png` z wykorzystaniem modelu kolorów HSB.
* **Optymalizacja pamięci RAM:** Macierze lokalne (H, C) są wyliczane w locie i natychmiast agregowane do układu globalnego. Eliminuje to problem przepełnienia pamięci przy bardzo gęstych siatkach.
* **Czysta Architektura:** Całkowite odseparowanie modelu geometrycznego od silnika numerycznego.
* **Wstrzykiwanie Zależności (Adapter):** Silnik symulacji nie jest uzależniony od konkretnej biblioteki matematycznej. Zależność jest wstrzykiwana przez interfejs `EquationSolver`, co pozwala na błyskawiczną zmianę biblioteki obliczeniowej.

### 🛠️ Technologie
* **Język:** Java
* **Zarządzanie projektem:** Maven
* **Biblioteka matematyczna:** EJML (Efficient Java Matrix Library) - podpięta za pomocą własnego adaptera.

### ⚙️ Uruchomienie lokalne

**1. Sklonuj repozytorium:**
```bash
git clone [https://github.com/](https://github.com/)Arlekynn/FEM-Java-Solver.git
```
2. Przejdź do folderu projektu:

```Bash
cd FEM-Java-Solver
```

3. Zbuduj i uruchom projekt korzystając z Mavena:
```Bash
   mvn clean compile exec:java -Dexec.mainClass="pl.mamcarz.fem.Main"
```

(Upewnij się, że plik test_case.csv znajduje się w głównym katalogu)

4. Sprawdź wyniki:
   Wygenerowane klatki symulacji pojawią się w folderze /out_frames.