# Trabalho de Programação Orientada a Objetos

Projeto acadêmico em Java desenvolvido para praticar os conceitos de programação orientada a objetos. O código organiza o cadastro de clientes e equipamentos, o controle de locações e as validações relacionadas ao empréstimo.

## Funcionalidades implementadas

- Cadastro e consulta de clientes e equipamentos.
- Consulta de equipamentos disponíveis.
- Registro de locações com validações de prazo e disponibilidade.
- Devolução de equipamentos com cálculo de multa por atraso.
- Interface gráfica baseada em Swing.

## Tecnologias

- Java
- Swing (interface gráfica)
- 
## Uso de inteligência artificial

Somente este arquivo README.md foi escrito com auxílio de inteligência artificial. O código-fonte do projeto não foi escrito por IA, mas sim integralmente pelos alunos envolvidos.

## Estrutura do projeto

A árvore abaixo destaca os arquivos-fonte Java presentes no repositório:

```text
Trabalho_POO/
├── README.md
└── src/
    ├── Main.java
    ├── equipamentos/
    │   ├── Equipamento.java
    │   ├── EquipamentoIluminacao.java
    │   ├── EquipamentoProjecao.java
    │   └── EquipamentoSom.java
    ├── interfaceGrafica/
    │   └── TelaInterface.java
    ├── locacao/
    │   ├── Locacao.java
    │   ├── LocacaoException.java
    │   ├── ValidaDias.java
    │   ├── ValidaEquipamentoDisponivel.java
    │   └── ValidaLocacaoFeita.java
    └── trabalho/
        ├── Cadastro.java
        ├── Cliente.java
        └── GUI.java
```

Os arquivos compilados `.class` também estão presentes em `src/`, junto dos fontes correspondentes.

## Organização dos pacotes

| Pacote / arquivo | Responsabilidade |
| --- | --- |
| `equipamentos` | Modelagem de equipamentos e tipos específicos de equipamento. |
| `locacao` | Registro e encerramento de locações, exceções e regras de validação. |
| `trabalho` | Cadastro de clientes e equipamentos e menu textual. |
| `interfaceGrafica` | Tela da aplicação gráfica. |
| `Main.java` | Inicialização e preparação de dados de exemplo. |

## Autores

- Renato Silva Araújo Rosário — matrícula não informada
- Nicolas Garcia de Souza Rodrigues — 12421BCC019

## Contexto acadêmico

Trabalho da disciplina de Programação Orientada a Objetos (POO), na Universidade Federal de Uberlândia (UFU).
