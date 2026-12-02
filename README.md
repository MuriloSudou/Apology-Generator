# 🎲 Apology Generator (Gerador de Desculpas)

Aplicação de console desenvolvida em **Java** com o objetivo de praticar e aprofundar conhecimentos na linguagem. O programa gera desculpas aleatórias combinando dinamicamente sujeitos, verbos e contextos armazenados em arquivos de texto externos.

> **Propósito do Projeto:** Projeto individual desenvolvido durante os estudos de Java para fixar conceitos fundamentais como manipulação e leitura de arquivos externos, estruturas de dados, geração de números aleatórios e organização de código em classes.

---

## ⚙️ Como Funciona

O sistema lê três bases de dados em texto simples na raiz do projeto, carrega as opções em memória e sorteia uma combinação diferente a cada execução:

* `sujeitos.txt` — Lista de agentes/sujeitos responsáveis pelo imprevisto[cite: 2].
* `verbos.txt` — Ações ocorridas[cite: 2].
* `contextos.txt` — Situações ou justificativas complementares[cite: 2].

---

## 🛠️ Conceitos e Tecnologias Praticados

* **Java (JDK)** — Linguagem principal do projeto[cite: 2].
* **Leitura de Arquivos (`java.io` / `Scanner`):** Leitura e carregamento dinâmico dos arquivos `.txt`[cite: 2].
* **Coleções (`ArrayList`):** Armazenamento em memória das palavras e frases lidas.
* **Aleatoriedade (`java.util.Random`):** Sorteio dos índices para montar frases variadas.
* **Programação Orientada a Objetos (POO):** Separação de responsabilidades entre a classe principal (`Main.java`) e a classe geradora/manipuladora de dados (`DataGenerator.java`)[cite: 2].

---

## 📂 Estrutura do Projeto

```text
Apology-Generator/
├── src/
│   ├── DataGenerator.java   # Responsável pela leitura dos arquivos e sorteio
│   └── Main.java            # Ponto de entrada e interação via console
├── contextos.txt            # Base de contextos
├── sujeitos.txt             # Base de sujeitos
├── verbos.txt               # Base de verbos
└── LICENSE                  # Licença do projeto
