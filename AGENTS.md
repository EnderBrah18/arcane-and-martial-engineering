# Diretrizes permanentes — Arcane and Martial Engineering

## Identidade e escopo
- AME é um mod independente de Minecraft Java 1.21.1, NeoForge e Java 21; mod ID proposto: `arcane_martial_engineering`.
- Fonte de verdade do planejamento: `ROADMAP.md`. Manter os identificadores W-01…W-30, I-01…I-33 e M-01…M-41 estáveis.
- Três pilares: O Mundo (ecologia, biodiversidade, recursos e exploração), O Indivíduo (Corpo, Alma, Origem, Mana, Aura e cultivação), A Manipulação (magia, pesquisa, alquimia, rituais e engenharia).
- O mundo deve ser interessante mesmo para jogadores que não usem magia ou se estabeleçam em uma base fixa.
- Evitar classes forçadas, progressão linear única e máquinas obrigatórias para começar o mod.
- Diferenciar fatos dos volumes III–V de Esperanza de adaptações de gameplay ainda propostas; **não inventar cânone nem reescrever lore** sem aprovação expressa.
- Origem não é uma classe, barra de energia ou elemento sorteado: é uma expressão da identidade que amadurece com a Alma.
- As Energias Divina, Demoníaca e Primordial não são consumíveis diretamente manipuláveis por mortais.
- Mythweaver e outros mods são integrações/expansões planejadas, não dependências automáticas.

## Regra de trabalho
- Antes de implementar uma etapa, conferir `ROADMAP.md`, `docs/development/decisions.md`, dependências e eventuais especificações aprovadas.
- O roadmap **não é autorização** para implementar todos os sistemas. Trabalhar apenas no escopo expressamente solicitado.
- Não marcar como implementado, testado ou aprovado aquilo que ainda é proposta.
- Descrever ambiguidades e decisões importantes antes de transformar sugestões em regras canônicas.
- Preferir desenvolvimento incremental, branches e pull requests revisáveis; não fazer merge automático sem aprovação.
- Nunca introduzir dependência forte de uma API planejada sem verificar versão, disponibilidade, compatibilidade e necessidade real.

## Desenvolvimento remoto e validação
- O usuário não precisa instalar JDK localmente. Compilar e testar em Codex/ambiente remoto e GitHub Actions.
- Quando existir código Java, usar Gradle Wrapper versionado, Java 21 e tarefas automatizadas para build, testes unitários e GameTests pertinentes.
- Ao configurar o CI, exigir falha explícita para testes ausentes, build falho ou artefatos esperados não produzidos.
- Produzir JAR de produção distinto de qualquer Testmod; nunca distribuir classes de teste no JAR principal.
- Validar persistência, compatibilidade, autoridade do servidor, sincronização e regressões sempre que o sistema exigir.
- O usuário fará testes manuais no Minecraft com JAR aprovado pelo CI.
- Não declarar testes manuais, desempenho real ou multiplayer com dois clientes como validados sem evidência.
- Evitar simulação cara de chunks descarregados; prever controle de geração, limites de spawn e configurações.

## Higiene do repositório
- Não commitar `.gradle/`, `build/`, arquivos de mundo, caches, segredos, credenciais ou lore privada não autorizada.
- Manter `README.md`, `CHANGELOG.md`, `docs/development/progress.md` e `docs/development/decisions.md` atualizados conforme mudanças aprovadas.
- Para alterações relevantes, informar o que mudou, o que foi testado, o que falta validar, limitações e impactos no roadmap.

## Reutilização de APIs e referências externas

- Antes de criar infraestrutura, consulte o acervo compartilhado de referências e verifique os recursos nativos do Minecraft e do NeoForge.
- Avalie versão, licença, manutenção e dependências transitivas dos candidatos. Registre o que foi consultado, adotado e a função de cada dependência.
- Uma referência no acervo não é autorização para adicionar o JAR, copiar código, alterar o original ou incorporar uma biblioteca à distribuição.
- Fixe versões adotadas e resolva-as de modo reproduzível no Gradle, preferindo Maven oficial. O CI não pode depender de caminhos do computador do proprietário.
- Mantenha as APIs próprias separadas das regras de conteúdo. Prefira adaptadores opcionais para integrações externas.
