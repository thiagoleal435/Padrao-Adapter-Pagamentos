# Padrao-Adapter-Pagamentos

Exemplo em Java do padrão Adapter para integrar um provedor que implementa `PPay` a um cliente que espera `MPay`, sem alterar o contrato do provedor.

## Estrutura

- `src/main/java/MPay.java`: contrato esperado pelo cliente de pagamento.
- `src/main/java/PPay.java`: contrato disponibilizado pelo provedor.
- `src/main/java/Adapter.java`: implementa `MPay`, recebe um `PPay` e traduz as chamadas entre os contratos.
- `src/main/java/MpayImpl.java`: implementação simples de referência para `MPay`.
- `src/main/java/DemonstracaoPagamento.java`: contém `public static void testPPay(PPay pp)`, que adapta o provedor e exibe dados não sensíveis.
- `src/main/java/Main.java`: executa a demonstração usando um provedor fictício.

O Adapter associa os números do cartão, o nome, o CVV e o valor entre os métodos correspondentes. A validade de `PPay` deve estar no formato `MM/AAAA`; o Adapter a separa para os métodos de `MPay` e, ao alterar mês ou ano, preserva a outra parte. O CVV é convertido entre `Integer` e `Short`; um valor que não caiba em `Short` gera `IllegalArgumentException`. Uma validade ausente ou fora do formato esperado gera `IllegalStateException` quando acessada ou atualizada pelo Adapter.

## Como executar

Execute os comandos na raiz do repositório, com o JDK instalado e `javac`/`java` disponíveis no `PATH`:

```text
javac -d out src/main/java/MPay.java src/main/java/PPay.java src/main/java/MpayImpl.java src/main/java/Adapter.java src/main/java/DemonstracaoPagamento.java src/main/java/Main.java
java -cp out Main
```

O arquivo `.class` é gerado no diretório `out`. A execução chama `DemonstracaoPagamento.testPPay(pp)` com uma implementação `PPay` fictícia. A demonstração exibe titular, validade e valor; não imprime o número do cartão nem o CVV.

## Roteiro reutilizável para exercícios semelhantes

Ao documentar outra solução baseada em um padrão de projeto, adapte este roteiro:

1. **Problema e objetivo:** explique o que precisa ser compatibilizado ou centralizado e qual comportamento o enunciado exige.
2. **Padrão escolhido:** justifique por que o padrão resolve o problema sem complexidade desnecessária.
3. **Responsabilidades:** descreva cada classe, o fluxo dos dados e como os clientes acessam o resultado.
4. **Execução e resultado:** informe dependências, comandos de execução e o que deve ser observado.
5. **Avaliação da resposta inicial:** indique de forma específica o que ficou incompleto, excessivo ou diferente do enunciado.
6. **Melhoria aplicada:** relacione cada ajuste ao requisito atendido e destaque simplicidade e possibilidade de extensão.

### Modelo curto de reflexão

**O que a IA fez e por que não serviu totalmente:** [limitação, excesso, omissão ou divergência em relação ao enunciado].

**Por que meu ajuste melhorou:** [como a alteração atende melhor aos requisitos e mantém a solução simples].

## Prompts para pedir orientação sem receber a solução

Use estes prompts quando quiser aprender e desenvolver a resposta por conta própria. Eles pedem orientação sem solicitar código, solução pronta ou alterações nos arquivos.

### Prompt inicial

> Quero resolver este exercício por conta própria. Não escreva código, não forneça a solução pronta e não altere meus arquivos. Ajude-me a entender o enunciado: quais são os requisitos, quais conceitos devo estudar e que decisões preciso tomar? Faça perguntas orientadoras e dê apenas uma próxima pista por vez. Espere minha tentativa antes de avançar.

### Prompt para avançar uma etapa

> Considerando o que já tentei e o requisito [descreva o requisito], indique somente o próximo passo que devo investigar. Não implemente nem escreva a resposta por mim. Explique como posso verificar se minha própria tentativa está correta e espere meu retorno.

### Prompt para revisar uma tentativa

> Compare minha tentativa com os requisitos do enunciado. Não reescreva o código nem apresente uma solução completa. Aponte primeiro o requisito que ainda não atendi, explique o problema com uma pista e sugira um teste ou pergunta que me ajude a corrigi-lo.

Remova ou adapte esses limites somente se quiser que a IA passe de tutora a implementadora.

## Histórico de commits como documentação

O histórico deve contar, em ordem, como a solução evoluiu. Faça um commit em português para cada etapa implementada, com uma mensagem breve que resuma o conjunto de alterações. Agrupe apenas ajustes correlatos da mesma etapa e não registre passos ainda não implementados.

Antes de finalizar, revise a sequência como uma narrativa e pergunte: **“Quem lê o histórico de commits consegue entender as etapas e as decisões da solução?”** Se não, esclareça as mensagens. Use comentários de linha no GitHub para decisões pontuais e comentários no código apenas quando ajudarem a explicar uma escolha não óbvia.
