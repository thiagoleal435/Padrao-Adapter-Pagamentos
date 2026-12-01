# Padrao-Adapter-Pagamentos

Exemplo em Java do padrão Adapter para manter o código legado que usa `MPay` compatível com um novo fornecedor que aceita somente `PPay`.

## Problema e objetivo

O site de comércio eletrônico já está integrado ao MercadoPapo por meio do contrato `MPay`. Ao trocar o fornecedor pelo PayPal, que exige `PPay`, alterar as cerca de 100 classes legadas que dependem de `MPay` aumentaria o risco para o sistema em produção. Como também não é possível modificar o código do fornecedor, o Adapter faz a tradução entre as interfaces.

## Estrutura

- `src/main/java/MPay.java`: contrato de pagamento usado pelo sistema existente.
- `src/main/java/PPay.java`: contrato exigido pelo novo fornecedor.
- `src/main/java/Adapter.java`: implementa `PPay`, envolve um `MPay` e traduz os métodos entre os contratos.
- `src/main/java/MpayImpl.java`: implementação simples de referência para o contrato legado `MPay`.
- `src/main/java/DemonstracaoPagamento.java`: contém `public static void testPPay(PPay pp)`, que imprime os cinco campos pedidos no enunciado.
- `src/main/java/Main.java`: cria dados fictícios `MPay`, os adapta para `PPay` e executa a demonstração.

O Adapter implementa a interface esperada pelo novo fornecedor, mas delega as operações ao objeto legado. Assim, os consumidores existentes continuam usando `MPay` e a integração pode receber `PPay`, sem alterar nenhum dos contratos. A validade `MM/AAAA` é dividida em mês e ano; o CVV é convertido entre `Short` e `Integer`, com rejeição explícita de valores que não caibam no tipo legado.

## Como executar

Execute os comandos na raiz do repositório, com o JDK instalado e `javac`/`java` disponíveis no `PATH`:

```text
javac -d out src/main/java/MPay.java src/main/java/PPay.java src/main/java/MpayImpl.java src/main/java/Adapter.java src/main/java/DemonstracaoPagamento.java src/main/java/Main.java
java -cp out Main
```

A demonstração usa apenas dados fictícios. A saída esperada é:

```text
Cliente de exemplo
0000000000000000
12/2030
123
49.9
```

## Roteiro reutilizável para exercícios semelhantes

Ao documentar outra solução baseada em um padrão de projeto, adapte este roteiro:

1. **Problema e objetivo:** explique o que se repete ou precisa ser centralizado e qual comportamento o enunciado exige.
2. **Padrão escolhido:** justifique por que o padrão resolve o problema sem adicionar complexidade desnecessária.
3. **Responsabilidades:** descreva cada classe, o ciclo de vida dos dados e como os clientes acessam o resultado.
4. **Execução e resultado:** informe dependências, comandos de execução e o que deve ser observado.
5. **Avaliação da resposta inicial:** indique de forma específica o que ficou incompleto, excessivo ou diferente do enunciado.
6. **Melhoria aplicada:** relacione cada ajuste ao requisito atendido, destacando simplicidade e possibilidade de acesso ou extensão.

### Modelo curto de reflexão

**O que a IA fez e por que não serviu totalmente:** [limitação, excesso, omissão ou ajuste necessário em relação ao enunciado].

**Por que meu ajuste melhorou:** [como a alteração atende melhor ao padrão pedido, aos requisitos e à simplicidade].

## Prompts para pedir orientação sem receber a solução

Se o objetivo é aprender e desenvolver a resposta por conta própria, formule o pedido como uma solicitação de orientação. Diga explicitamente para a IA não escrever o programa, não entregar a resposta final e não alterar os arquivos.

### Prompt inicial

> Quero resolver este exercício por conta própria. Não escreva código, não forneça a solução pronta e não altere meus arquivos. Ajude-me a entender o enunciado: quais são os requisitos, quais conceitos devo estudar e que decisões preciso tomar? Faça perguntas orientadoras e dê apenas uma próxima pista por vez. Espere minha tentativa antes de avançar.

### Prompt para avançar uma etapa

> Considerando o que já tentei e o requisito [descreva o requisito], indique somente o próximo passo que devo investigar. Não implemente nem escreva a resposta por mim. Explique como posso verificar se minha própria tentativa está correta e espere meu retorno.

### Prompt para revisar uma tentativa

> Compare minha tentativa com os requisitos do enunciado. Não reescreva o código nem apresente uma solução completa. Aponte primeiro o requisito que ainda não atendi, explique o problema com uma pista e sugira um teste ou pergunta que me ajude a corrigi-lo.

Remova ou adapte esses limites somente se quiser que a IA passe de tutora a implementadora.

## Histórico de commits como documentação

O histórico do repositório deve contar, em ordem, como a solução evoluiu. Antes de finalizar, pergunte: **“Quem lê o histórico de commits consegue entender as etapas e as decisões da solução?”** Se a resposta for não, esclareça as mensagens.

- Faça um commit em português para cada etapa implementada; não registre etapas ainda não implementadas.
- Mantenha cada commit curto e agrupe apenas ajustes correlatos.
- Escreva mensagens que resumam o conjunto de alterações e revelem a progressão da solução.
- Use comentários de linha no GitHub para explicar decisões pontuais e comentários no código quando ajudarem a entender uma escolha não óbvia.
- Revise a sequência de mensagens como uma narrativa: cada passo deve fazer sentido em relação ao problema.

Exemplo de sequência para este exercício:

1. `Adiciona os contratos dos provedores de pagamento`
2. `Adapta MPay legado para a interface PPay`
3. `Demonstra o pagamento com dados fictícios`
4. `Documenta o problema e a estrutura da solução`
