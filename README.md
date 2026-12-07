# Sistema de Gestão e Controle de Estoque

Simula um controle de estoque básico de qualquer comércio. Feito em Java 27, funciona via console e é o meu primeiro projeto.

## Funcionalidades

Menu com 6 opções:

1. Cadastrar produto
2. Listar produtos
3. Repor estoque
4. Vender
5. Relatório de vendas, com faturamento total
6. Sair

## Tecnologias

- Java 27
- JUnit 5
- IntelliJ IDEA

## Estrutura do projeto

- `model`: classes `Produto` e `Venda`
- `service`: `LojaService`, que integra as funcionalidades
- `app`: classe `Main`, onde o usuário interage com o menu
- `test`: testes que validam as funcionalidades

```
src/
  app/Main.java
  model/Produto.java, Venda.java
  service/LojaService.java
test/
  model/
  service/
```

## Regras de negócio

- O `Produto` valida os dados no construtor e lança exceção se forem inválidos.
- Não é possível cadastrar dois produtos com o mesmo código.
- Não é possível vender mais do que o estoque disponível.
- A venda calcula o valor total e não mexe no estoque diretamente; quem coordena é a `LojaService`.
- Os erros são exceções, capturadas na `Main` com `try/catch`, e o programa não quebra com entradas inválidas.

## Como executar

### Pelo IntelliJ IDEA

1. Clone o repositório: `git clone https://github.com/cabralfabio/-sistema-controle-estoque`
2. Abra a pasta do projeto no IntelliJ IDEA.
3. Em File > Project Structure > Project, confira se o SDK é o Java 27.
4. Em Modules, marque `src` como Sources e `test` como Tests. A configuração do IntelliJ (`.idea` e `.iml`) não vai para o repositório, então esse passo é necessário depois de clonar.
5. Abra `src/app/Main.java`.
6. Clique no ícone verde ao lado do `main` e escolha Run.
7. Use o menu no console digitando o número da opção.

### Pelo terminal

Na pasta raiz do projeto:

```
javac -d out src/model/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

## Como rodar os testes

Os testes usam JUnit 5. Se a biblioteca não estiver configurada, adicione em File > Project Structure > Libraries > + > From Maven, com `org.junit.jupiter:junit-jupiter:5.10.2`.

Depois, no IntelliJ, clique com o botão direito na pasta `test` e escolha Run 'All Tests'.

## Melhorias futuras

- Alerta de estoque baixo na listagem de produtos.
- Uma função `lerInteiro` que repete a pergunta até vir um número válido, para o usuário não perder o cadastro inteiro por um erro de digitação.
- Remover produto e cancelar venda (devolvendo o estoque).
- Salvar os dados em arquivo, para não perder tudo ao fechar o programa.
- Venda com vários itens (um carrinho), em vez de um produto por venda.

## Autor

Fabio Cabral - [GitHub](https://github.com/cabralfabio)