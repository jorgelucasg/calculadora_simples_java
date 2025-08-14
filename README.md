# Calculadora Java

Este é um projeto de uma calculadora simples desenvolvida em **Java**, utilizando **Swing** para a interface gráfica e **JUnit 5** para testes unitários.

---

## 📜 Funcionalidades
- Operações matemáticas básicas:
  - ➕ Soma
  - ➖ Subtração
  - ✖️ Multiplicação
  - ➗ Divisão
- Teclado numérico integrado
- Botões arredondados e interface intuitiva
- Tratamento de erros (divisão por zero, entradas inválidas)
- Layout semelhante a calculadoras físicas

---

## 📂 Estrutura de Arquivos
```
Calculadora.java                 # Lógica das operações matemáticas
CalculadoraApp.java              # Interface gráfica (Swing)
CalculadoraTest.java             # Testes unitários (JUnit 5)
junit-platform-console-standalone-1.9.1.jar  # Biblioteca para execução dos testes
```

---

## ▶️ Como Compilar e Executar

### 1️⃣ Compilar
**Windows**
```bash
javac -cp .;junit-platform-console-standalone-1.9.1.jar *.java
```

**Linux/Mac**
```bash
javac -cp .:junit-platform-console-standalone-1.9.1.jar *.java
```

---

### 2️⃣ Executar a Calculadora
```bash
java CalculadoraApp
```

---

### 3️⃣ Executar os Testes Unitários
```bash
java -jar junit-platform-console-standalone-1.9.1.jar --class-path . --scan-class-path
```

---

## 📸 Exemplo da Interface
*(adicione uma captura de tela da aplicação aqui)*

---

## 🛠 Tecnologias Utilizadas
- Java 8+
- Swing (GUI)
- JUnit 5 (Testes)

---

## 👤 Autor
Desenvolvido por **Jorge Lucas G. Borges**
