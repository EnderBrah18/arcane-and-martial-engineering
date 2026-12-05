# Estado de desenvolvimento

Atualizado em 2026-12-05.

## Concluído
- Escopo inicial e estrutura conceitual dos três pilares.
- Roadmap geral preliminar com 104 sistemas e 12 eras.
- Energy Framework 1.0.0 concluída em repositório separado, com limitação conhecida: teste real com dois clientes ainda não validado.
- Inicialização documental do repositório AME.

- Foundation A integrada (PR #2): Java/Gradle/NeoForge, CI, JAR experimental e 7/7 testes manuais aprovados.
- Build de referência: 47480756855; commit 23cc9fc4a5c1daef241f013d6141978094b21b5d.

- Foundation B integrada (PR #3, merge 4cccfa8dc9f39a71b37c050896ee339b90baee73). CI 47530812523 no commit 13f4d7f74d9e542deb4a980ebcfcd3dcd98a7c03: 6 testes unitários e 2 GameTests aprovados; usuário confirmou 14/14 testes manuais. Artefato 15936844050. Morte, respawn, regeneração, balanceamento e sincronização cliente fora do escopo.

- Foundation C concluída. O proprietário validou o JAR do commit `4bf4d43263c7f901f5ca20545ec682777a575fab` (Actions 47535285125, artefato 15939326314). O CI aprovou 15 testes unitários e 4 GameTests.

## Em planejamento
- W-01 — História Natural do Mundo.
- Especificações detalhadas dos três pilares.
- APIs adicionais, integrações e cronograma de implementação.

## Não iniciado
- Implementação W-01...W-30, I-01...I-33, M-01...M-41.
- Validação multiplayer ampliada.

Não confundir versão da Energy Framework com versão do AME.

## Pesquisa — 0.1.2 aprovada pelo proprietário
- Protótipo da Mesa de Pesquisa e do Caderno de Campo com progresso persistente. Distribuição por estruturas e Despertar jogável são etapas posteriores.
