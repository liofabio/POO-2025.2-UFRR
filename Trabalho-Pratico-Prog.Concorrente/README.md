# Relatório – Trabalho Prático 1
Relatório do trabalho prático 1 oferecido na disciplina de **Programação Orientada a Objetos** em Java,
pelo professor **Jean Bertrand** na **Universidade Federal de Roraima**, em 2025.2.

<p align="justify">O intuito geral do trabalho é implementar e praticar conceitos de programação concorrente e tratamento de exceções, macanismos essenciais na programação para
gerenciar erros e eventos inesperados durante a execução de um programa, permitindo que ele continue funcionando em vez de "travar".

Foram abordados os temas: *race condition*, *try*, *catch*, *finally*, *synchronized*, *mutex* e *wait/notify*.

---

## Parte 1: *Race Condition* e Overbooking
Condição de corrida onde 7 agentes tentam comprar passagens ao mesmo tempo.  

<img width="616" height="354" alt="Parte1" src="https://github.com/user-attachments/assets/d80a3931-ca2b-4859-a0c4-30edf88cdad2" />

## Parte 2: Solução do *Race Condition*
Implementação do *synchronized* para solucionar o overbooking (venda excessiva de assentos). 

<img width="613" height="431" alt="Parte2" src="https://github.com/user-attachments/assets/b8020305-f1fe-482a-bc69-6323cb8404b2" />

## Parte 3: Implementação da thread Cancelamento
Implementação de uma thread para simular cancelamentos e dos métodos *notify* e *notifyAll*, juntamente com o *wait*.  

<img width="693" height="384" alt="Parte3" src="https://github.com/user-attachments/assets/1188af7b-2d91-412e-a9bb-9fe6f9f768ad" />

## Parte 4: Controle de Fluxo
Implementação de um semáforo através da biblioteca *java.util.concurrent*, limitando a quantidade de threads que podem entrar imendiatamente.  

<img width="580" height="655" alt="Parte4" src="https://github.com/user-attachments/assets/40d40cad-455a-4725-89aa-523f267d1450" />

---

**1. Como o *synchronized* resolveu a inconsistência de dados?**  
A inconsistência de dados vista na Parte 1, ocorria devido a um problema chamado *Race Condition*, onde em um cenário considerado caótico,
a operação de venda não era atômica, ou seja, não seriam indivísiveis e os dados seriam diferentes dependendo da perspectiva, causando erros operacionais e logísticos.
O *synchronized* cria um exclusão mutua, funcionando como uma chve única para aquele código de bloco.  

Se um agente 2 tentar comprar um assento (no conxtexto do trabalho) e um agente 1 já estiver "lá dentro" efetuando a compra, o bloco *synchronized* bloqueia a entrada dele
e o coloca na fila, até que o agente 1 termine tudo, liberando o espaço para o próximo.

**2. Como o *wait/notify* economiza CPU evitando *busy-waiting*?**  
O método *wait* altera o estado da thread. Quando o código chama esse método, a thread não usa a CPU, sendo removida da fila de execução e colocada no estado *waiting* (esperando para ser chamada).  

Enquanto está nesse estado, a thread consume 0% da CPU, sendo ativida somente por eventos com o método *notify* ou *notifyAll*. Isso evita a verificação ininterrupta de uma thread (*busy-waiting*),
poupando energia e ciclos da CPU.
