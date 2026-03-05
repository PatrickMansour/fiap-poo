# FiapRide - Simulação de Aviões

## Descrição do Projeto

FiapRide é um projeto simples em Java que simula o comportamento básico de aviões. O projeto demonstra conceitos de Programação Orientada a Objetos (POO), como criação de classes, atributos, construtores e métodos. Ele representa um sistema de gerenciamento de aviões, onde é possível criar instâncias de aviões com diferentes características e executar operações como abertura de portas, decolagem e aterrissagem.

## Estrutura do Projeto

O projeto é organizado da seguinte forma:

- `src/br/com/fiapride/model/Aviao.java`: Classe que representa um avião.
- `src/br/com/fiapride/main/SistemaPrincipal.java`: Classe principal que demonstra o uso da classe Aviao.
- `bin/`: Diretório com os arquivos compilados (.class).
- `lib/`: Diretório para bibliotecas externas (atualmente vazio).

## Classe Aviao

A classe `Aviao` modela um avião com as seguintes características e comportamentos:

### Atributos
- `cor` (String): Cor do avião.
- `material` (String): Material de construção do avião.
- `numAsas` (int): Número de asas do avião.
- `altitude` (double): Altitude atual do avião em metros.
- `portasAbertas` (boolean): Indica se as portas estão abertas (true) ou fechadas (false).

### Construtor
```java
public Aviao(String cor, String material, int numAsas)
```
- Inicializa um novo avião com a cor, material e número de asas especificados.
- A altitude é definida como 0 (no solo) e as portas são fechadas por padrão.

### Métodos

#### `aberturaPortas()`
- Verifica se o avião está no solo (altitude == 0).
- Se estiver no solo, imprime "Portas abertas. Alt" (nota: parece haver um erro de digitação no código, provavelmente deveria ser "Portas abertas. Altitude: 0 metros.").
- Se estiver no ar, imprime "Portas fechadas. Altitude: X metros." onde X é a altitude atual.

#### `decolagem()`
- Verifica se o avião está no solo (altitude == 0) e as portas estão fechadas (portasAbertas == false).
- Se as condições forem atendidas, define a altitude para 10000 metros e imprime "Decolando... Altitude atual: 10000 metros."
- Caso contrário, imprime "Já está no ar. Altitude atual: X metros."

#### `aterrissagem()`
- Verifica se o avião está no ar (altitude > 0) e as portas estão fechadas.
- Se as condições forem atendidas, define a altitude para 0 e imprime "Aterrissando... Altitude atual: 0 metros."
- Caso contrário, imprime "Já está no solo. Altitude atual: 0 metros."

## Classe SistemaPrincipal

A classe `SistemaPrincipal` contém o método `main` que demonstra o uso da classe `Aviao`. Ela cria duas instâncias de aviões:

1. `meuAviao`: Um avião branco feito de fibra de carbono com 4 asas.
2. `aviaoDaGol`: Um avião laranja feito de fibra de carbono com 2 asas.

Para cada avião, o programa:
- Exibe as características (cor, material, número de asas).
- Chama o método `aberturaPortas()`.
- Chama o método `decolagem()`.
- Chama o método `aterrissagem()`.

## Como Compilar e Executar

### Pré-requisitos
- Java Development Kit (JDK) instalado (versão 8 ou superior).
- Variável de ambiente `JAVA_HOME` configurada.

### Compilação
Para compilar o projeto, execute o seguinte comando no diretório raiz do projeto:

```
javac -d bin src/br/com/fiapride/model/*.java src/br/com/fiapride/main/*.java
```

Este comando compila as classes e coloca os arquivos .class no diretório `bin`.

### Execução
Para executar o programa, use o comando:

```
java -cp bin br.com.fiapride.main.SistemaPrincipal
```

## Exemplo de Saída

```
Meu aviao é: Branco
Meu aviao é feito de: Fibra de Carbono
Meu aviao tem: 4 asas
Conferindo portas do meu aviao:
Portas abertas. Alt
Decolando meu aviao...
Decolando... Altitude atual: 10000.0 metros.
Aterrissando meu aviao...
Aterrissando... Altitude atual: 0.0 metros.

O aviao da Gol é: Laranja
O aviao da Gol é feito de: Fibra de Carbono
O aviao da Gol tem: 2 asas
Conferindo portas do aviao da Gol:
Portas abertas. Alt
Decolando o aviao da Gol...
Decolando... Altitude atual: 10000.0 metros.
Aterrissando o aviao da Gol...
Aterrissando... Altitude atual: 0.0 metros.
```