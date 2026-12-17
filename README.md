# Escudos Android — Lote 10 📱🛡️

Décimo lote dos programas rodando no **Android Studio**, num app só.
Este lote protege a **rede e a casa digital** — e fecha **100 programas**
nos lotes Android (10 lotes × 10).

Este lote usa `applicationId` próprio (`com.luciano.escudos10`), então
instala **sem substituir** os lotes anteriores no mesmo aparelho.

## Como testar no seu Linux (passo a passo, sem pressa)

1. Abra o **Android Studio** que você já instalou.
2. **File > New > Project from Version Control**
3. Cole o link de um lote, por exemplo o lote 1:
   `https://github.com/Luciano47/android-lote1-escudos`
4. Clique **Clone** e **espere o Sync terminar** (barra embaixo da tela;
   na primeira vez demora, é normal).
5. Em cima, escolha o aparelho: **emulador** ou seu **celular**
   (celular precisa de depuração USB ligada).
6. Clique no **Run ▶** verde.
7. **Deu certo** quando abre a tela "Escudos Android - Lote 1" com a lista
   dos 10 programas e "Mosca Imune ativa".
8. **Deu erro?** Não apague nada: tire foto da aba **Build** (embaixo,
   texto vermelho) e mande aqui — a gente acha e conserta juntos.
   Um lote por vez: só passe pro próximo depois que um rodar.

## Programas neste lote (10 + Mosca)
1. Escudo DNS — só DNS conhecido (1.1.1.1, 8.8.8.8, 9.9.9.9); estranho alerta
2. Escudo VPN — banco/Pix em rede pública só com VPN
3. Escudo Câmera da Casa — senha forte, só o dono, firmware oficial
4. Escudo USB — pendrive desconhecido bloqueado; só carregar libera
5. Escudo Extensão — loja oficial, permissão mínima, conhecida
6. Escudo Link Compartilhado — arquivo sensível só pra pessoa certa, com prazo
7. Escudo Recuperação de Conta — só conhecido confirmado fora do e-mail; desconhecido recusar
8. Escudo Alerta de Invasão — 3 sinais: crítico, bloquear agora
9. Revisão Mensal de Segurança — revisar contas e aparelhos a cada 30 dias
10. Contagem Final — 10 lotes × 10 = 100 programas

🪰 **Mosca Imune sempre ativa** — cabeça, corpo e asas com assinatura
SHA-256; ovo-armadilha eclode na hora e trava quem tentar infectar.

## Prova
`teste/Testar100.java` — **100/100** verificações (10 por programa),
rodadas em Java puro antes da publicação. O teste no Android Studio
é o Run no aparelho/emulador — se der erro, mande a foto da aba Build.

## Aberto para estudantes e universidades
Estudantes e universidades podem usar, estudar e melhorar este projeto.
Licença **MIT** — Copyright (c) 2026 Luciano Alves Bucci.
