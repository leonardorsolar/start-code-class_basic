# Python

# ✅ Como executar um código Python

> Python é uma linguagem interpretada, ou seja, **não precisa ser compilada**.

---

## 🐍 Passos para executar:

Verifique o caminho do projeto.

Clique com o botão direito na pasta python e peça para abrir o terminal

### 1. Verifique se o Python está instalado:

No terminal ou prompt de comando, digite:

```bash
python --version
```

ou

```bash
python3 --version
```

---

### 2. Execute o código:

```bash
python main.py
```

> ou, em alguns sistemas:

```bash
python3 main.py
```

# JavaScript

# ✅ Como executar um código JavaScript (Node.js)

> JavaScript também é uma linguagem interpretada. Usaremos o **Node.js** para executá-lo no terminal.

---

## 🚀 Passos para executar:

Verifique o caminho do projeto.

Clique com o botão direito na pasta do projeto e escolha **“Abrir no terminal”**.

---

### 1. Verifique se o Node.js está instalado:

No terminal, digite:

```bash
node --version
```

---

### 2. Execute o código:

Certifique-se de que o arquivo se chama `index.js` (ou outro nome que você usou).

No terminal, execute:

```bash
node index.js
```

> Isso irá interpretar e rodar o código JavaScript com o Node.js.

Aqui está o seu tutorial ajustado e organizado com explicações **claras e objetivas** para TypeScript, incluindo o que é `npm`, `npx`, e `tsc`:

---

# TypeScript

# ✅ Como executar um código TypeScript com Node.js

> TypeScript é um superconjunto do JavaScript com tipagem estática. Ele **precisa ser compilado** para JavaScript usando o `tsc`, ou pode ser executado diretamente com `ts-node`.

---

## 🚀 Passos para executar

Verifique o caminho do projeto.

Clique com o botão direito na pasta do projeto e escolha **“Abrir no terminal”**.

---

### 1. Verifique se o Node.js está instalado

No terminal, digite:

```bash
node --version
```

Se aparecer algo como `v18.19.1`, o Node.js está instalado corretamente.

---

### 2. Instale as dependências

No terminal, digite:

```bash
npm install
```

> 🛠️ **O que é `npm`?** > `npm` (Node Package Manager) é o gerenciador de pacotes do Node.js. Ele instala bibliotecas e ferramentas usadas no projeto, como o `ts-node` e o próprio TypeScript.

---

### 3. Execute o código TypeScript

Certifique-se de que o arquivo se chama `index.ts` (ou outro nome que você usou).

#### ✅ Opção 1: Usando `ts-node` (execução direta)

```bash
npm run dev
```

ou
```bash
npx ts-node index.ts
```

> `npx` executa ferramentas diretamente sem instalá-las globalmente.
> `ts-node` permite rodar arquivos `.ts` sem precisar compilar manualmente.

---

#### ✅ Opção 2: Compilar e rodar manualmente

1. Compile:

```bash
tsc index.ts
```

> Isso irá gerar o arquivo `index.js`.

2. Execute:

```bash
node index.js
```

---

# Java

---

# ✅ Como compilar e executar um código Java

> Java é uma linguagem compilada que gera bytecode executado pela JVM (Java Virtual Machine).

---

## 🚀 Passos para executar

Verifique o caminho do projeto.

Clique com o botão direito na pasta do projeto e escolha **“Abrir no terminal”**.

---

### 1. Verifique se o Java está instalado

No terminal, digite:

```bash
java -version
```

Se aparecer a versão do Java (ex: `java version "17.0.7"`), está tudo certo.

---

### 2. Compile o código-fonte Java

Certifique-se que seus arquivos `.java` estejam na mesma pasta (ou configure pacotes adequadamente).

No terminal, execute:

```bash
javac *.java
```

> Isso irá gerar arquivos `.class` (bytecode compilado).

---

### 3. Execute o programa

Identifique a classe que contém o método `main` (ex: `Main`).

No terminal, execute:

```bash
java Main
```

Em Java, se as classes estiverem no mesmo pacote (mesma pasta e sem declaração de package), não é preciso importar uma classe para usar a outra.

Ou seja, o compilador já encontra as classes no mesmo local.

-   Para projetos maiores, considere usar ferramentas como Maven ou Gradle.
