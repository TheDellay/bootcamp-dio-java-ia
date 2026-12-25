# 01 - Conta Bancária

Programa em Java que simula uma conta bancária com cheque especial. A conta guarda o saldo e o limite do cheque especial, que é definido na criação a partir do depósito inicial. Ela oferece operações para consultar saldo e limite, depositar, sacar, pagar boleto e verificar se o cheque especial está em uso. Quando o cheque especial é usado, a conta cobra uma taxa de 20% sobre o valor usado.

## Regras

- O limite do cheque especial é somado ao saldo, então o valor disponível para saque é `saldo + limite`.
- O limite é definido uma única vez, na criação da conta, a partir do depósito inicial.
- Depósito inicial de R$ 500,00 ou menos: limite de R$ 50,00.
- Depósito inicial acima de R$ 500,00: limite de 50% do valor depositado.
- Um saque ou pagamento de boleto só é liberado se o valor for menor ou igual a `saldo + limite`. Caso contrário, nada acontece e o saldo permanece o mesmo.
- Se o saque ou o boleto deixar o saldo negativo, a conta cobra logo em seguida uma taxa de 20% sobre o valor usado do cheque especial (o saldo negativo, sem o sinal).

## Decisões que tomei

O enunciado não define alguns casos, então escolhi um comportamento para cada um:

- **O saldo pode passar do limite por causa da taxa.** Com saldo R$ 100,00 e limite R$ 50,00, um saque de R$ 150,00 é liberado e deixa o saldo em -R$ 50,00. A taxa de 20% (R$ 10,00) leva o saldo a -R$ 60,00, acima do limite. Segui a leitura literal do enunciado, que não proíbe isso.
- **A taxa incide sobre todo o valor usado, a cada operação.** No segundo boleto de uma conta já negativa, os 20% são calculados sobre o saldo negativo inteiro, e não só sobre o valor novo. Isso cobra taxa sobre dívida que já pagou taxa. Mantive essa leitura porque ela segue o texto do enunciado e dispensa um atributo extra para lembrar o que já foi taxado.
- **Só saque e boleto cobram taxa.** O depósito só soma ao saldo, e não há como o cheque especial passar a ser usado por um depósito.
- **Usei `double` para dinheiro.** Serve para o exercício, mas sistemas reais usam `BigDecimal`, por causa de erros de arredondamento.

## O que pratiquei

- Classe com atributos `private` e encapsulamento
- Construtor com parâmetro
- Métodos com e sem retorno (`return` e `void`)
- Condições com `if / else`, `&&`, `||` e `if` aninhado
- Teste de mesa e teste na `Main`, comparando o resultado com a previsão