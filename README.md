# Arcane and Martial Engineering

Repositório privado de planejamento e desenvolvimento do AME, mod de fantasia sistêmica baseado no universo de Esperanza.

- **Minecraft:** Java Edition 1.21.1
- **Mod loader:** NeoForge
- **Linguagem:** Java 21
- **Mod ID:** `arcane_martial_engineering`
- **Estado:** 0.1.0 Foundation A integrada e validada; Foundation B integrada e validada; Foundation C implementada e validada pelo proprietário.

A Foundation A contém a infraestrutura Java/NeoForge, Gradle Wrapper e CI. Build de referência: Actions 47480756855; sete testes manuais aprovados pelo usuário. O roadmap é uma proposta versionada, não uma promessa de implementação ou datas.

## Princípios

- Mundo vivo: biodiversidade, geologia, flora, fauna, biomas e fenômenos energéticos desde o início do jogo.
- Progressão nômade e sedentária sem obrigação de construir uma base.
- Três pilares: **O Mundo**, **O Indivíduo** e **A Manipulação**.
- Lore fundamentada nos volumes III–V de *Livro de Contos e Mitos*.
- Arquitetura modular e APIs reutilizáveis.

## Referências

- `ROADMAP.md`: planejamento central.
- `AGENTS.md`: diretrizes para assistentes de programação e Codex.
- `docs/`: design, cosmologia de referência, arquitetura e acompanhamento.

Nenhum conteúdo privado dos volumes deve ser modificado ou publicado sem decisão explícita do projeto.

Foundation B integrada (PR #3, merge 4cccfa8dc9f39a71b37c050896ee339b90baee73). CI 47530812523 no commit 13f4d7f74d9e542deb4a980ebcfcd3dcd98a7c03: 6 testes unitários e 2 GameTests aprovados; usuário confirmou 14/14 testes manuais. Artefato 15936844050. Morte, respawn, regeneração, balanceamento e sincronização cliente fora do escopo.

## Foundation C
A versão 0.1.0 inclui a criação individual, a ficha de consulta e a integração com reservatórios. Consulte [a especificação](docs/development/foundation-c.md) e [o roteiro manual](docs/development/foundation-c-testing.md).

O protótipo de pesquisa apresenta a nova moldura da criação, o Caderno de Campo com capítulos e a Mesa de Pesquisa com visual temporário. Consulte [o roteiro de validação](docs/development/research-journal.md).
