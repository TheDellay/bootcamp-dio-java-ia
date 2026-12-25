# 02 - Funções do Carro

Programa em Java que simula as funções de um carro: ligar, desligar, acelerar, diminuir a velocidade, virar à esquerda ou à direita, verificar a velocidade e trocar de marcha. O carro guarda se está ligado, a marcha atual e a velocidade, e nasce desligado, em ponto morto e parado. Cada marcha tem uma faixa de velocidade própria, e a troca só pode ir para a marcha imediatamente acima ou abaixo, sem pular nenhuma.

## Regras

- O carro nasce desligado, em ponto morto (marcha 0) e com velocidade 0.
- Carro desligado não executa nenhuma função, exceto ser ligado.
- O carro só pode ser desligado em ponto morto e com velocidade 0.
- Acelerar soma 1 km/h e diminuir subtrai 1 km/h. A velocidade fica entre 0 e 120 km/h.
- Cada marcha tem uma faixa de velocidade: 1ª de 0 a 20, 2ª de 21 a 40, e assim até a 6ª, de 101 a 120. Ao chegar no limite da faixa, o carro só acelera mais depois de trocar para a marcha seguinte.
- Em ponto morto o carro não acelera.
- O carro só vira à esquerda ou à direita com velocidade de no mínimo 1 km/h e no máximo 40 km/h.
- A troca de marcha só vai para a marcha imediatamente acima ou abaixo, sem pular nenhuma. O carro tem 6 marchas, mais o ponto morto.

## Decisões que tomei

O enunciado não define alguns casos, então escolhi um comportamento para cada um:

- **Subir de marcha só no teto da faixa atual.** O carro só sobe de marcha quando a velocidade é igual ao teto da marcha em que está (`marcha * 20`). Sem isso, ele ficaria preso: na 1ª marcha o máximo é 20 km/h, e o piso da 2ª é 21 km/h, então a velocidade nunca chegaria lá sem trocar antes. Logo depois de subir, o carro fica no teto da marcha anterior, abaixo da faixa da nova (por exemplo, 20 km/h na 2ª marcha), até o próximo `acelerar`.
- **Descer de marcha só se a velocidade já couber na marcha nova.** A velocidade precisa ser menor ou igual ao teto da marcha nova. Com o carro na 3ª marcha a 60 km/h, a troca para a 2ª é negada, e é preciso diminuir a velocidade antes. A troca de marcha nunca altera a velocidade, porque o enunciado só permite mudá-la de 1 em 1 km/h, em `acelerar` e `desacelerar`.
- **Ponto morto só com o carro parado.** Como o teto do ponto morto é 0, o carro só entra em ponto morto, e só sai dele para a 1ª marcha, com velocidade 0.
- **Direção inválida não faz o carro virar.** O método `virar` só aceita `"esquerda"` e `"direita"`, escritas em minúsculas. Qualquer outro texto imprime um aviso de direção inválida, e o carro não vira.
- **O carro não guarda a direção.** Virar só imprime uma mensagem, porque o enunciado não pede que a direção fique armazenada.
- **Consultar a velocidade funciona com o carro desligado.** O método só lê o valor, e um carro desligado sempre está parado, então ele devolve 0.

## O que pratiquei

- Classe com atributos `private` e construtor sem parâmetro
- Atributos `boolean` e `int`, e métodos com e sem retorno
- Condições com `&&`, `||` e parênteses, incluindo a ordem em que o Java resolve cada operador
- `if / else if / else` e comparação de textos com `equals`
- Variável local dentro de um método (o `piso` do `desacelerar`)
- Parâmetro com o mesmo nome de um atributo, e o problema que isso causa
- Teste de mesa e teste na `Main`, comparando o resultado com a previsão