# Casa Inteligente

Simulação de uma casa inteligente em Java, feita para praticar três padrões de projeto: **Composite**, **Observer** e **Command**. O projeto usa apenas Java puro, sem bibliotecas externas, e compila e roda com `javac` e `java`.

## Padrões utilizados

| Padrão | Pacote | Para que serve |
|---|---|---|
| Composite | `composite` | Trata dispositivos e grupos (cômodo, andar, casa) da mesma forma |
| Observer | `observer` | Avisa painel, log e alerta quando um dispositivo liga ou desliga |
| Command | `command` | Controle remoto com botões, desfazer e refazer |

## Estrutura

```
casa-inteligente/
├── saida.txt                saída completa do main
└── src/
    ├── Main.java
    ├── composite/           ElementoCasa, Dispositivo, Lampada, Televisao,
    │                        ArCondicionado, Grupo
    ├── observer/            ObservadorCasa, PainelConsumo, LogEventos,
    │                        AlertaConsumo
    └── command/             Comando, LigarComando, DesligarComando,
                             AjustarTemperaturaComando, MacroComando,
                             ControleRemoto
```

## Como funciona

### Parte 1: Composite

- `ElementoCasa` é a interface comum: `ligar()`, `desligar()`, `consumoWatts()`, `exibir(nivel)`, `inscreverEmTodos(o)` e `dispositivos()`.
- `Dispositivo` é a folha. Começa desligado e consome 0 W enquanto estiver desligado.
- `Lampada` (10 W), `Televisao` (100 W) e `ArCondicionado` (1200 W, começa a 24 °C) só informam a potência ao construtor da superclasse.
- `Grupo` guarda uma lista de `ElementoCasa`, soma o consumo dos filhos e repassa `ligar()` e `desligar()` a eles.
- Um grupo não pode ser adicionado dentro de si mesmo: `adicionar` lança `IllegalArgumentException`.

Árvore da casa:

```
Casa
├── Térreo
│   ├── Sala     (Lâmpada da sala, TV da sala)
│   └── Cozinha  (Lâmpada da cozinha)
└── Andar superior
    └── Quarto   (Lâmpada do quarto, Ar do quarto)
```

Com tudo ligado, o consumo é de 1330 W.

### Parte 2: Observer

- Todo `Dispositivo` mantém uma lista de `ObservadorCasa` (`inscrever` e `cancelar`).
- O aviso só é enviado quando o estado **muda de verdade**: ligar algo que já está ligado não gera aviso.
- `casa.inscreverEmTodos(o)` inscreve um observador em todos os dispositivos da árvore.
- Observadores:
    - `PainelConsumo`: imprime `Painel: consumo total = X W` a cada aviso.
    - `LogEventos`: guarda cada evento como texto (`Lâmpada da sala: ligado`) e lista tudo em `imprimir()`.
    - `AlertaConsumo`: imprime o alerta apenas no momento em que o consumo **cruza** o limite, e não a cada aviso enquanto continua acima.

### Parte 3: Command

- `LigarComando` e `DesligarComando` funcionam com qualquer `ElementoCasa` (dispositivo, cômodo, andar ou casa). Antes de executar, guardam o estado de cada dispositivo, para que `desfazer()` volte **exatamente** ao estado anterior.
- `AjustarTemperaturaComando` troca a temperatura do ar e, ao desfazer, volta à anterior.
- `MacroComando` executa uma lista de comandos na ordem e desfaz na ordem inversa.
- `ControleRemoto` tem seis botões (0 a 5), uma pilha de desfazer e uma de refazer. Pressionar um botão novo esvazia a pilha de refazer. Botão vazio ou pilha vazia imprime um aviso, sem lançar exceção.

### Parte 4: Integração

A `Main` monta a casa, inscreve os três observadores (limite de 1000 W) e configura o controle:

| Botão | Comando |
|---|---|
| 0 | Ligar a sala |
| 1 | Ligar a lâmpada da cozinha |
| 2 | Cena "Boa noite" |
| 3 | Ajustar o ar para 18 °C |

A cena "Boa noite" desliga o térreo, desliga a lâmpada do quarto, ajusta o ar para 22 °C e liga o ar.

Depois executa um roteiro de 11 passos e imprime o consumo ao fim de cada um:

| Passo | Ação | Consumo esperado |
|---|---|---|
| 1 | Início | 0 W |
| 2 | `pressionar(0)` | 110 W |
| 3 | `pressionar(1)` | 120 W |
| 4 | `pressionar(2)` | 1200 W (alerta dispara) |
| 5 | `desfazer()` | 120 W |
| 6 | `refazer()` | 1200 W (alerta dispara de novo) |
| 7 | `pressionar(3)` | 1200 W |
| 8 | `desfazer()` | 1200 W |
| 9 | `desfazer()` | 120 W |
| 10 | `desfazer()` duas vezes | 0 W |
| 11 | `desfazer()` | 0 W (aviso: nada para desfazer) |

No fim, `log.imprimir()` lista todos os eventos registrados.

## Como compilar e executar

Requisito: JDK 21 (ou compatível). Na pasta que contém `src`:

```bash
javac -encoding UTF-8 -d out src/Main.java src/composite/*.java src/observer/*.java src/command/*.java
java -Dfile.encoding=UTF-8 -cp out Main
```

Para gerar o arquivo de saída:

```bash
java -Dfile.encoding=UTF-8 -cp out Main > saida.txt
```

> No `cmd` do Windows, use `\` nos caminhos (`src\Main.java`). No Git Bash, use `/`.
