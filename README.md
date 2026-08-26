# Desafio POO — Modelagem de um Componente iPhone

Projeto desenvolvido como parte do desafio de **Programação Orientada a Objetos (POO)** da [DIO](https://www.dio.me/).

O desafio consiste em modelar e implementar, utilizando **Java**, algumas das principais funcionalidades apresentadas no lançamento do iPhone de 2007.

## Objetivo

Criar uma representação UML e implementar em Java um componente que reúna três funcionalidades principais do iPhone:

* Reprodutor Musical
* Aparelho Telefônico
* Navegador na Internet

O projeto tem como objetivo praticar conceitos de **POO**, principalmente **interfaces, abstração e implementação de métodos**.

## Modelagem UML

---
config:
  theme: redux
---

classDiagram
    direction TB

    class iPhone {
    }

    class App_navegador {
        +exibirPagina()
        +adicionarNovaAba()
        +atualizarPagina()
    }

    class App_telefone {
        +ligar()
        +atender()
        +iniciarCorreioVoz()
    }

    class Player_musical {
        +tocar()
        +pausar()
        +selecionarMusica()
    }

    class ReprodutorMusical {
        <<interface>>
        +tocar()
        +pausar()
        +selecionarMusica()
    }

    class AparelhoTelefonico {
        <<interface>>
        +ligar()
        +atender()
        +iniciarCorreioVoz()
    }

    class NavegadorInternet {
        <<interface>>
        +exibirPagina()
        +adicionarNovaAba()
        +atualizarPagina()
    }

    iPhone -- App_navegador
    iPhone -- App_telefone
    iPhone -- Player_musical

    App_navegador ..|> NavegadorInternet
    App_telefone ..|> AparelhoTelefonico
    Player_musical ..|> ReprodutorMusical


 iPhone:
 
    ReprodutorMusical: 
    + tocar()
    + pausar() 
    + selecionarMusica()
    
    AparelhoTelefonico:
     + ligar()
     + atender() 
     + iniciar...()
    
    NavegadorInternet :
    + exibirPagina()
    + adicionarNovaAba()
    + atualizarPagina()


##  Reprodutor Musical

Interface responsável pelas funcionalidades relacionadas à reprodução de músicas.

Métodos:

```java
void tocar();
void pausar();
void selecionarMusica(String musica);
```

## Aparelho Telefônico

Interface responsável pelas funcionalidades relacionadas às chamadas telefônicas.

Métodos:

```java
void ligar(String numero);
void atender();
void iniciarCorreioVoz();
```

## Navegador na Internet

Interface responsável pelas funcionalidades relacionadas à navegação na internet.

Métodos:

```java
void exibirPagina(String url);
void adicionarNovaAba();
void atualizarPagina();
```

## Tecnologias utilizadas

* **Java**
* **Programação Orientada a Objetos**
* **Interfaces**
* **UML**
* **Git e GitHub**


## Desafio original

Desafio proposto pela DIO:

https://github.com/digitalinnovationone/trilha-java-basico/tree/main/desafios/poo

## OBS:

Projeto desenvolvido para fins de **estudo e prática de Programação Orientada a Objetos em Java**.

