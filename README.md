# Minimização de Estados de um AFD

Trabalho prático de **Linguagens Formais e Autômatos** (UFJF), **Tema 4**: implementação de um código para minimização de estados de um AFD, aplicando o algoritmo apresentado em sala (Aula 07) e usando o framework disponibilizado pelo professor.

**Integrantes:** Guilherme Perissé, João Victor Nicácio, Letícia Quintão Costa

## O que o projeto faz

Recebe um AFD descrito em XML (o formato do próprio framework) e produz um AFD equivalente com o menor número possível de estados, seguindo o procedimento do professor: pré-requisitos, tabela de pares, marcação com listas de dependência, unificação dos estados equivalentes e exclusão dos estados inúteis.

- O framework do professor (pacote `afds`) **não foi alterado**. A única classe nova nesse pacote é `MinimizadorAFD` (`src/afds/MinimizadorAFD.java`).
- Os programas de demonstração e de teste estão na pasta `test/`.

## Requisitos

- **JDK 8 ou superior** (é preciso o `javac`, e não só o JRE). Para conferir: `java -version` e `javac -version`.
- Testado em Windows (PowerShell) com JDK 25 (Temurin) e em Linux com JDK 21. O código também compila com `--release 8`.

## Início rápido

Abra um terminal **na pasta raiz do projeto** (a que contém as pastas `src` e `test`). Isso é importante: os programas leem os XMLs por caminhos relativos como `./test/...`.

> Dica para Windows: abra a pasta no Explorador de Arquivos, clique na barra de endereço, digite `cmd` e aperte Enter. O terminal abre já na pasta certa.

**Passo 1: compilar (uma vez).**

Windows (PowerShell ou cmd):

```
mkdir out
javac -encoding ISO-8859-1 -d out src\afds\*.java test\*.java
```

Linux / macOS:

```
mkdir -p out
javac -encoding ISO-8859-1 -d out src/afds/*.java test/*.java
```

A mensagem `Note: Some input files use unchecked or unsafe operations.` é normal: vem das coleções sem generics do framework original. Se `mkdir out` avisar que a pasta já existe, pode ignorar.

**Passo 2: ver o algoritmo funcionando (exemplo da Aula 07).**

```
java -cp out Minimiza test/minimizacao/aula07.XML saida_aula07
```

(Use barras normais `/` no caminho do XML, inclusive no Windows.) O programa imprime um relatório em 7 seções: o AFD de entrada, os pré-requisitos, a tabela de pares, o passo (c) com as dependências e a propagação, os pares equivalentes, o AFD minimizado e a validação. Para este exemplo, o esperado é `Estados: 6 -> 4`, os pares equivalentes `[(q3,q2), (q5,q4)]` e dois `sim` na validação. O AFD minimizado também é gravado em `saida_aula07.xml`.

**Passo 3: ver a validação.**

```
java -cp out TesteBateria
```

Deve terminar com `RESULTADO: TODOS OS TESTES PASSARAM`.

Os passos 1 a 3 são suficientes para avaliar o trabalho. Os outros programas, descritos abaixo, são complementares.

## Atalho no Windows: `demo.bat`

Na pasta raiz há o arquivo `demo.bat`, um **menu opcional** para quem usa Windows. Dê dois cliques nele (ou digite `demo.bat` no terminal, na pasta raiz) e escolha uma opção pelo número:

| Opção | O que faz |
|---|---|
| 1 | Compila o projeto (na primeira vez ele compila sozinho) |
| 2 | Minimiza o exemplo da Aula 07, passo a passo (a saída é paginada: aperte Espaço para avançar) |
| 3 | Minimiza um AFD com estados inalcançáveis e função parcial |
| 4 | Roda a bateria de testes |
| 5 | Roda o teste com 500 AFDs aleatórios |
| 6 | Roda o teste de entradas inválidas |
| 7 | Minimiza outro XML, cujo caminho você digita |
| 0 | Sai |

Ele só executa os mesmos comandos do "Início rápido". Não é necessário para compilar nem para rodar o projeto.

## Programas disponíveis

| Programa | O que faz | Comando |
|---|---|---|
| `Minimiza` | **Programa principal.** Minimiza o AFD de um XML e mostra o passo a passo | `java -cp out Minimiza <arquivo.XML> [nome-da-saida]` |
| `TesteBateria` | 10 casos de teste, com 4 verificações cada | `java -cp out TesteBateria` |
| `TesteAleatorio` | 500 AFDs aleatórios conferidos automaticamente | `java -cp out TesteAleatorio` |
| `TesteEntradasInvalidas` | Confere que entradas inválidas geram erro claro | `java -cp out TesteEntradasInvalidas` |

Resultados esperados:

- `TesteBateria`: os 10 casos com `[OK]` e, no final, `RESULTADO: TODOS OS TESTES PASSARAM`.
- `TesteAleatorio`: `AFDs gerados: 500 (semente 2026)`, `Casos em que o numero de estados diminuiu: 285`, `Total de estados: 1699 -> 1103` e `RESULTADO: TODOS OS CASOS PASSARAM`.
- `TesteEntradasInvalidas`: 8 casos com `[OK]` e `RESULTADO: TODAS AS ENTRADAS INVALIDAS FORAM REJEITADAS`.

## Usando outro AFD

Crie um XML no mesmo formato dos arquivos de `test/minimizacao/`:

```xml
<AFD>
   <simbolos>
       <elemento valor="a"/>
       <elemento valor="b"/>
   </simbolos>
   <estados>
       <elemento valor="q0"/>
       <elemento valor="q1"/>
   </estados>
   <estadosFinais>
       <elemento valor="q1"/>
   </estadosFinais>
   <funcaoPrograma>
       <elemento origem="q0" destino="q1" simbolo="a"/>
       <elemento origem="q1" destino="q1" simbolo="b"/>
   </funcaoPrograma>
   <estadoInicial valor="q0"/>
</AFD>
```

e rode:

```
java -cp out Minimiza caminho/do/arquivo.XML nome_da_saida
```

O AFD minimizado é gravado em `nome_da_saida.xml`, no mesmo formato.

## Estrutura do projeto

```
.
├── README.md
├── demo.bat                               menu opcional para Windows
├── build.xml, manifest.mf, nbproject/     projeto NetBeans do framework original
├── src/afds/
│   ├── AFD.java, AFN.java, Estado.java, Simbolo.java,
│   │   TransicaoD.java, TransicaoN.java, Conjunto*.java
│   │                                      framework original, sem alterações
│   └── MinimizadorAFD.java                NOVO: algoritmo de minimização
├── test/
│   ├── Principal.java, Teste.java, AFD.XML, AFN01.XML
│   │                                      originais do framework
│   ├── Minimiza.java                      programa principal (relatório passo a passo)
│   ├── TesteBateria.java                  10 casos de teste, com 4 verificações cada
│   ├── TesteAleatorio.java                500 AFDs aleatórios
│   ├── TesteEntradasInvalidas.java        entradas inválidas
│   ├── ComparadorLinguagem.java           verificadores usados pelos testes
│   └── minimizacao/*.XML                  AFDs de teste
└── jflap/                                 AFDs para conferir no JFLAP
```

Os programas de `test/` ficam no pacote padrão (sem `package`), como o `Principal` original do framework. Os arquivos do NetBeans (`build.xml`, `nbproject`) são os do framework original, mas o fluxo testado de compilação e execução é o de linha de comando descrito acima.

## Como o código segue o algoritmo da Aula 07

Cada etapa do procedimento do professor corresponde a um método de `MinimizadorAFD`:

| Aula 07 | Método |
|---|---|
| Pré-requisito (a): o AFD é determinístico | construtor `MinimizadorAFD(AFD)` (`carregarTransicoes`) |
| Pré-requisito (b): sem estados inatingíveis | `removerInalcancaveis` |
| Pré-requisito (c): função programa total (estado `d`) | `completarFuncao` |
| (a) Tabela de pares | `construirTabelaDePares` |
| (b) Marcar os pares final × não final | `marcarTriviais` |
| (c) Marcar os não equivalentes, com listas de dependência e propagação | `marcarNaoEquivalentes` e `marcar` |
| (d) Unificar os estados equivalentes | `unificar` |
| (e) Excluir os estados inúteis | `excluirInuteis` |
| Devolver um AFD do framework | `construirAFD` |

O método público `minimizar()` executa tudo isso em sequência e devolve um `AFD` novo (o original não é alterado).

Decisões de implementação:

- **Estado inútil** é aquele do qual não se alcança nenhum estado final. O estado `d` criado para completar a função cai nessa definição e é removido no fim. Por isso o AFD minimizado pode ter função programa parcial, o que o framework aceita.
- O estado criado para completar a função se chama `d`; se esse nome já existir, usa `d1`, `d2`...
- Estados unificados são nomeados juntando os nomes dos membros com vírgula, como no slide (`q2,q3`).
- O estado inicial é sempre mantido. Se a linguagem for vazia, o resultado é um único estado não final.
- Internamente o algoritmo trabalha com tabelas simples (índices e matriz de transições) copiadas do `AFD`, e só volta para as classes do framework na hora de devolver o resultado. O motivo é que as coleções do framework não comparam elementos por valor e permitem duplicatas.
- Existe uma verificação interna no passo (d): estados considerados equivalentes precisam ter a mesma finalidade e as mesmas transições. Se não tiverem, o programa lança `IllegalStateException` em vez de devolver um AFD errado.

## Testes e validação

`TesteBateria` roda 10 AFDs (arquivos em `test/AFD.XML` e `test/minimizacao/`) e, para cada um, confere:

1. O número de estados do resultado (valor esperado calculado à mão).
2. Que o original e o minimizado aceitam as mesmas palavras (todas as palavras até um tamanho limite).
3. Que o resultado é mínimo: todos os estados são alcançáveis, nenhum é inútil e todo par de estados é distinguível por alguma palavra.
4. Que minimizar o resultado de novo não muda nada.

| Arquivo | O que testa | Estados |
|---|---|---|
| `aula07.XML` | exemplo do professor | 6 → 4 |
| `AFD.XML` | função parcial (cria e remove o `d`) | 3 → 3 |
| `inalcancaveis.XML` | estados inalcançáveis e função parcial | 4 → 2 |
| `colisao_d.XML` | já existe um estado chamado `d` | 2 → 2 |
| `inuteis.XML` | estados inúteis que se unificam | 4 → 2 |
| `vazia.XML` | linguagem vazia | 2 → 1 |
| `sem_equivalentes.XML` | já é mínimo, sem pares equivalentes | 3 → 3 |
| `varios_pares.XML` | três pares equivalentes | 6 → 3 |
| `ja_minimo.XML` | resultado da Aula 07 usado como entrada | 4 → 4 |
| `todos_finais.XML` | todos os estados finais (equivalência transitiva) | 3 → 1 |

A bateria também confere que os próprios verificadores sabem detectar erros (compara dois AFDs de linguagens diferentes e um AFD que não é mínimo).

`TesteAleatorio` gera 500 AFDs aleatórios (com estados inalcançáveis, inúteis, transições faltando e estados equivalentes), com semente fixa para ser reproduzível, e confere cada resultado. Aqui a comparação das linguagens é exata (percorre os pares de estados dos dois AFDs, sem limite de tamanho de palavra).

`TesteEntradasInvalidas` confere que 8 tipos de entrada inválida (AFD nulo, sem estado inicial, estado inicial ou final inexistente, não determinismo, símbolo fora do alfabeto, transição com origem ou destino inexistente) são rejeitados com uma mensagem clara.

## Conferência com o JFLAP

A pasta `jflap/` tem dois AFDs gerados a partir dos XMLs de teste: `aula07.jff` e `varios_pares.jff`. Abra-os no JFLAP (File → Open) e use Convert → Minimize DFA.

Os resultados conferidos manualmente foram:

- `aula07.jff`: 4 estados, com os grupos {q0}, {q1}, {q2,q3} e {q4,q5}, os mesmos do nosso resultado.
- `varios_pares.jff`: 3 estados, com os grupos {s00,s01}, {s10,s11} e {s20,s21}.

O JFLAP usa um método diferente (divisão de grupos em árvore), e o resultado coincide com o da tabela de pares.

## Limitações conhecidas

- Cada símbolo do alfabeto tem **um caractere** (é como o framework lê o XML).
- Evite os caracteres `<`, `>`, `&` e `"` nos nomes dos estados, porque o framework não faz o escape no XML.
- Se um AFD já tiver um estado com vírgula no nome (por exemplo `q2,q3`) e também os estados `q2` e `q3` que se unificam, os nomes podem coincidir no resultado. Esse caso não é tratado.
- Os métodos públicos das etapas intermediárias (`prepararEntrada`, `montarTabela`, `marcarNaoEquivalentes` etc.) existem para a demonstração passo a passo e devem ser chamados nessa ordem. Para uso normal, basta `minimizar()`.
- Depois de `minimizar()`, o objeto `MinimizadorAFD` passa a descrever o AFD minimizado, então cada objeto serve para uma minimização.

## Problemas comuns

- **Erro de arquivo XML não encontrado:** o comando foi executado fora da pasta raiz do projeto.
- **`javac` não é reconhecido:** instale um JDK (não apenas o JRE) e confira com `javac -version`.
- **`UnsupportedClassVersionError`:** o `java` usado para executar é mais antigo que o `javac` usado para compilar. Use o mesmo JDK nos dois (ou, com JDK 9 ou superior, compile com `javac --release 8 -encoding ISO-8859-1 -d out src/afds/*.java test/*.java`).
- **Arquivos `saida_*.xml` na pasta raiz:** são gerados pelos programas e podem ser apagados.