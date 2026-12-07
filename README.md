# Sistema de Gestao e Controle de Estoque

Simula um controle de estoque basico de qualquer comercio. Feito em Java 25 LTS, funciona via console e e o meu primeiro projeto.

## Funcionalidades

Menu com 6 opcoes:

1. Cadastrar produto
2. Listar produtos
3. Repor estoque
4. Vender
5. Relatorio de vendas, com faturamento total
6. Sair

## Tecnologias

- Java 25 LTS
- JUnit 5
- IntelliJ IDEA

## Estrutura do projeto

- `model`: classes `Produto` e `Venda`
- `service`: `LojaService`, que integra as funcionalidades
- `app`: classe `Main`, onde o usuario interage com o menu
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

## Regras de negocio

- O `Produto` valida os dados no construtor e lanca excecao se forem invalidos.
- Nao e possivel cadastrar dois produtos com o mesmo codigo.
- Nao e possivel vender mais do que o estoque disponivel.
- A venda calcula o valor total e nao mexe no estoque diretamente; quem coordena e a `LojaService`.
- Os erros sao excecoes, capturadas na `Main` com `try/catch`, e o programa nao quebra com entradas invalidas.

## Como executar

### Pelo IntelliJ IDEA

1. Clone o repositorio: `git clone https://github.com/cabralfabio/-sistema-controle-estoque`
2. Abra a pasta do projeto no IntelliJ IDEA.
3. Confira em File > Project Structure se o SDK e o Java 25.
4. Abra `src/app/Main.java`.
5. Clique no icone verde ao lado do `main` e escolha Run.
6. Use o menu no console digitando o numero da opcao.

### Pelo terminal

Na pasta raiz do projeto:

```
javac -d out src/model/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

## Como rodar os testes

No IntelliJ, clique com o botao direito na pasta `test` e escolha Run 'All Tests'.

## Melhorias futuras

- Alerta de estoque baixo na listagem de produtos.
- Uma função `lerInteiro` que repete a pergunta até vir um número válido, para o usuário não perder o cadastro inteiro por um erro de digitação.
- Remover produto e cancelar venda (devolvendo o estoque).
- Salvar os dados em arquivo, para não perder tudo ao fechar o programa.
- Venda com vários itens (um carrinho), em vez de um produto por venda.

## Autor

Fabio Cabral - [GitHub](https://github.com/cabralfabio)
