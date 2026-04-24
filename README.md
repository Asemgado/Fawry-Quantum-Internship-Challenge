# Quantum Car Factory

Fawry Internship Quantum Car Factroy Challenge

## Project Layout

```text
QuantumCarFactroy/
├── Demo.java              (scripted demo entry point)
├── InteractiveDemo.java   (interactive menu entry point)
├── engine/
│   ├── Engine.java
│   ├── EngineType.java
│   ├── GasolineEngine.java
│   ├── ElectronicEngine.java
│   └── MixedHybridEngine.java
└── car/
    ├── Car.java
    └── CarFactory.java
```

Dependency direction is one-way: entry points → `car` → `engine`.

## Running

Open a terminal in the `QuantumCarFactroy/` directory. Pick one of the two entry points:

**Scripted demo** — try all functionality of the Quantum Car Factory:

```sh
javac Demo.java
java Demo
```

**Interactive factory** — a menu-driven CLI where you can add cars (picking the engine type), operate them (start, accelerate, brake, stop, replace engine), list the factory, and delete cars:

```sh
javac InteractiveDemo.java
java InteractiveDemo
```
