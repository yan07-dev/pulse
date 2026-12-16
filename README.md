<div align="center">

# 💓 Pulse

**A lightweight system monitor for Windows, written in pure Java.**

Keep an eye on your machine's vital signs: CPU, RAM, disk and GPU, refreshed in real time.

![Java](https://img.shields.io/badge/Java-14%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Platform](https://img.shields.io/badge/Platform-Windows-0078D6?style=for-the-badge&logo=windows&logoColor=white)
![Status](https://img.shields.io/badge/Status-In%20development-yellow?style=for-the-badge)
![Dependencies](https://img.shields.io/badge/Dependencies-none-brightgreen?style=for-the-badge)

</div>

---

## 📖 About

**Pulse** is a desktop application that monitors your computer's hardware usage live.
It started as a learning project to get better at Java and object-oriented design. Each hardware component is modelled as its own class, and they all share a common contract.

The first version runs in the **console**. A **graphical interface** will be added later.

---

## ✨ Features & progress

| Component | Metric | Status |
|:---:|---|:---:|
| 🧠 **CPU** | Usage in % | ✅ Done |
| 🧮 **RAM** | Usage in % + used / total in GB | ✅ Done |
| 💾 **Disk** | Used space in % | 🚧 In progress |
| 🎮 **GPU** | Usage in % | ⏳ Planned |

### 🗺️ Roadmap

- [x] Project structure & abstract component model
- [x] CPU usage monitoring
- [x] RAM usage monitoring (percentage + GB)
- [x] Real-time refresh loop (every second)
- [x] Rounded, readable output
- [ ] Disk space monitoring
- [ ] Support for multiple drives (`C:`, `D:`, …)
- [ ] GPU usage monitoring
- [ ] Cleaner console formatting
- [ ] Graphical user interface (JavaFX)
- [ ] Charts & usage history
- [ ] Windows installer (`.exe`)

---

## 🖥️ Preview

Current console output:

```text
-----------PULSE-----------
CPU : 13.0 %
RAM : 55.2 %
RAM : 14.2 Go / 31.7 Go
-----------PULSE-----------
CPU : 8.2 %
RAM : 55.2 %
RAM : 14.2 Go / 31.7 Go
```

---

## 🏗️ Architecture

Each component extends a common abstract class, `Composants`. It requires every component to report a usage percentage.

```mermaid
classDiagram
    class Composants {
        <<abstract>>
        -String nom
        +getNom() String
        +getPourcentage()* double
    }
    class Cpu {
        +getPourcentage() double
    }
    class Ram {
        +getPourcentage() double
        +sizeRAM() String
    }
    class Disk {
        +getPourcentage() double
    }
    class Gpu {
        +getPourcentage() double
    }
    class Moniteur {
        +main(String[] args)$
    }

    Composants <|-- Cpu
    Composants <|-- Ram
    Composants <|-- Disk
    Composants <|-- Gpu
    Moniteur ..> Composants : uses
```

```text
src/
└── fr/yandev/pulse/
    ├── Composants.java   # Abstract base class (shared contract)
    ├── Cpu.java          # Processor usage
    ├── Ram.java          # Memory usage
    ├── Disk.java         # Disk usage
    ├── Gpu.java          # Graphics card usage
    └── Moniteur.java     # Entry point & refresh loop
```

### 🔧 Tech stack

- **Java**: no external dependencies so far
- `com.sun.management.OperatingSystemMXBean`: CPU and memory metrics
- `java.io.File`: disk space (in progress)

---

## 🚀 Getting started

### Prerequisites

- **Windows**
- **JDK 14 or newer** (check with `java -version`)

### Run it

Clone the repository:

```powershell
git clone <your-repo-url>
cd PulseJava
```

Compile:

```powershell
javac -d bin src/fr/yandev/pulse/*.java
```

Run:

```powershell
java -cp bin fr.yandev.pulse.Moniteur
```

Press **`Ctrl + C`** to stop the monitor.

> 💡 With **VS Code** and the *Extension Pack for Java*, just open `Moniteur.java` and click **Run**.

---

## 📚 What I'm learning with this project

- Abstract classes, inheritance & `@Override`
- Reading the official Java documentation
- Type casting (objects and numbers), and the integer division trap
- `static` methods and `final` fields
- Exceptions (`InterruptedException`)
- Number rounding with `BigDecimal`

---

<div align="center">

Made with ☕ and Java

</div>
