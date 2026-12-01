# F1 Manager – Gerenciador de Fórmula 1

**Aluno:** Henrique Dantas Leal Ferreira  
**RA:** 22609054

## 1. Descrição

O F1 Manager é uma aplicação Java para gerenciamento de informações de pilotos e equipes de Fórmula 1. O sistema utiliza operações CRUD (cadastro, listagem, busca, edição e exclusão), interface gráfica Java Swing e persistência de dados em arquivos TXT.

## 2. Funcionalidades

### Pilotos
- Cadastrar piloto com nome, número, nacionalidade, equipe e status ativo.
- Listar pilotos em tabela.
- Buscar piloto pelo número.
- Editar os dados de um piloto.
- Excluir piloto selecionado.
- Validar campos obrigatórios e número entre 1 e 99.

### Equipes
- Cadastrar equipe com nome, país, chefe, ano de fundação e títulos.
- Listar equipes em tabela.
- Buscar equipe pelo nome.
- Editar os dados de uma equipe.
- Excluir equipe selecionada.
- Validar campos obrigatórios, ano e quantidade de títulos.

### Persistência
- Os pilotos são armazenados em `dados/pilotos.txt`.
- As equipes são armazenadas em `dados/equipes.txt`.
- Os arquivos e a pasta `dados` são criados automaticamente.
- Os dados são carregados ao iniciar o programa e atualizados após cada operação.

## 3. Como executar

### Requisitos
- JDK instalado (Java 8 ou superior).
- Visual Studio Code com o Extension Pack for Java, ou outra IDE Java.

### Pelo VS Code
1. Extraia o ZIP do projeto.
2. Abra a pasta `F1_Manager_Completo` no VS Code.
3. Abra `src/Main.java`.
4. Clique em **Run** acima do método `main`.
5. A janela F1 Manager será aberta.

### Pelo terminal (na pasta do projeto)
No Windows PowerShell, execute:

```powershell
$arquivos = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $arquivos
java -cp out src.Main
```

## 4. Organização das pastas

```text
F1_Manager_Completo/
├── src/
│   ├── Main.java
│   ├── model/
│   │   ├── Piloto.java
│   │   └── Equipe.java
│   ├── service/
│   │   ├── PilotoService.java
│   │   └── EquipeService.java
│   ├── persistence/
│   │   └── ArquivoTexto.java
│   └── view/
│       └── TelaPrincipal.java
├── dados/
├── README.md
└── .gitignore
```

## 5. Observação

A aplicação trabalha com os módulos de Pilotos e Equipes. Outros módulos, como corridas e circuitos, não fazem parte desta versão.