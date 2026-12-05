# Arcane and Martial Engineering — Roadmap Geral

**Revisão:** 1.0 preliminar | **Estado:** Foundations A, B e C validadas

## 1. Identidade e escopo
AME é um mod de fantasia sistêmica baseado em Esperanza: biodiversidade, exploração, cultivação, magia e engenharia. Minecraft Java 1.21.1, NeoForge, Java 21. Mod ID: `arcane_martial_engineering`. Repositório independente privado e distribuição JAR planejados. Mythweaver permanece uma expansão candidata, com sua incorporação ou separação ainda em avaliação.

O mundo deve ser interessante mesmo para quem nunca pratica magia. A progressão nômade e sedentária são igualmente válidas; bases oferecem escala e automação, não acesso obrigatório ao mod.

## 2. Fundamentação narrativa
- Volume III: Triângulo Cosmológico — Divina, Demoníaca, Primordial.
- Volume IV: Triângulo Vital — Alma, Mana, Aura.
- Volume V: Triângulo da Identidade — Alma, Corpo, Origem.
- Cenário proposto: posterior ao Clarão Branco, acontecimento histórico que democratizou o acesso às vertentes energéticas.
- Mana integra a natureza; Aura manifesta a vitalidade e presença; Alma é identidade e âncora, não combustível convencional; Corpo sustenta manifestações; Origem direciona sua expressão e amadurece com a identidade.
- Mortais não canalizam diretamente Energias Fundamentais puras. O end game explora interações mediadas, não combustíveis superiores.
- Desequilíbrios extremos têm consequências. Lore explica mecânicas e mecânicas demonstram lore.

## 3. Dependências
| API | Estado | Introdução prevista |
|---|---|---|
| Energy Framework | 1.0.0 concluída | 0.1.0 |
| World API | Planejada | 0.5.0 |
| Entity Framework | Planejada | 0.7.0 |
| Structure Framework | Planejada | 0.16.0 |
| Contract API | Planejada | 0.35.0 |
| Equipment Framework | Em avaliação | 0.31.0 |
| Impossible Geometry | Em avaliação | 0.43.0 |

APIs genéricas com roadmaps independentes; desenvolver conforme necessidades reais do AME. Não confundir integração opcional com dependência obrigatória.

## 4. Game Design — 104 sistemas

### I — O Mundo (30 sistemas)
Explorar, observar e descobrir. Responsável pela normalidade fantástica: fauna, flora, minérios, biomas, ecologia e fenômenos. Deve popular também dimensões vanilla sem World Layers. Nem todo organismo ou material precisa ser mágico. APIs: World, Entity, Energy e Structure.


| ID | Sistema | Escopo |
|---|---|---|
| W-01 | História natural | Origem e desenvolvimento da natureza após o Clarão Branco |
| W-02 | Leis naturais | Relações entre matéria, vida e energia |
| W-03 | Geologia | Rochas e formações geológicas |
| W-04 | Mineralogia | Minérios, metais, cristais e propriedades |
| W-05 | Botânica | Árvores, flores, frutos e vegetação |
| W-06 | Micologia | Fungos e decomposição |
| W-07 | Zoologia | Animais, insetos, monstros e criaturas naturais |
| W-08 | Taxonomia | Classificação biológica e energética |
| W-09 | Biomas | Ambientes naturais distintos |
| W-10 | Habitats | Distribuição e condições das espécies |
| W-11 | Ecologia | Cadeias alimentares e relações ecológicas |
| W-12 | Comportamento animal | Grupos, territórios, alimentação e reprodução |
| W-13 | Ecossistemas aquáticos | Rios, lagos e oceanos |
| W-14 | Ecossistemas subterrâneos | Organismos cavernícolas e ambientes profundos |
| W-15 | Mana ambiental | Concentração, circulação e disponibilidade |
| W-16 | Linhas de Ley | Correntes e veias energéticas |
| W-17 | Fontes Vernas | Concentrações naturais de Mana |
| W-18 | Cristalização | Formação, crescimento e dissolução |
| W-19 | Adaptação energética | Influência energética sobre organismos |
| W-20 | Fenômenos naturais | Eventos ambientais e biológicos |
| W-21 | Fenômenos cosmológicos | Estagnação, mutação e Marés Negras |
| W-22 | Exploração | Descoberta de ambientes, espécies e recursos |
| W-23 | Sobrevivência nômade | Recursos portáteis e progressão sem base |
| W-24 | Domesticação | Interação, criação e manejo |
| W-25 | Agricultura e cultivo | Reprodução e cultivo vegetal |
| W-26 | Pesquisa de campo | Observação, coleta e documentação |
| W-27 | Ecossistemas artificiais | Ambientes controlados |
| W-28 | Exploração avançada | Habitats raros e fenômenos de end game |
| W-29 | Integração ambiental | Biomas vanilla, dimensões e mods |
| W-30 | Desempenho ecológico | Geração e simulação otimizada |

### II — O Indivíduo (33 sistemas)
Compreender, desenvolver e superar. Progressão sem classes fixas ou base obrigatória. APIs: Entity e Energy.

| ID | Sistema | Escopo |
|---|---|---|
| I-01 | Triângulo Vital | Alma, Mana e Aura |
| I-02 | Triângulo da Identidade | Corpo, Alma e Origem |
| I-03 | Fisiologia | Características físicas |
| I-04 | Alma | Identidade, integridade e ancoragem |
| I-05 | Corpo | Resistência e sustentação |
| I-06 | Origem | Direção das manifestações |
| I-07 | Mana individual | Absorção, armazenamento e manipulação |
| I-08 | Aura | Presença e vitalidade |
| I-09 | Circulação energética | Distribuição interna |
| I-10 | Regeneração | Recuperação natural e assistida |
| I-11 | Percepção energética | Perceber e interpretar energia |
| I-12 | Talentos | Aptidões individuais |
| I-13 | Condições especiais | Particularidades fisiológicas |
| I-14 | Anti-Mana | Anulação metafísica e consequências |
| I-15 | Cristalização interna | Acúmulo e riscos fisiológicos |
| I-16 | Cultivação | Desenvolvimento consciente |
| I-17 | Meditação | Circulação, recuperação e compreensão |
| I-18 | Fortalecimento corporal | Desenvolvimento físico e energético |
| I-19 | Artes marciais | Técnicas e estilos de combate |
| I-20 | Manifestação de Aura | Reforço, projeção e controle |
| I-21 | Domínio energético | Potência, precisão e eficiência |
| I-22 | Formação da Origem | Identidade em desenvolvimento |
| I-23 | Primeira Abertura | Compreensão consciente da Origem |
| I-24 | Expressão da Origem | Influência sobre técnicas |
| I-25 | Limites individuais | Gargalos e sobrecargas |
| I-26 | Danos espirituais | Fragmentação da Alma |
| I-27 | Recuperação espiritual | Tratamento e estabilização |
| I-28 | Morte e renascimento | Adaptação ao respawn |
| I-29 | Desenvolvimento de criaturas | Evolução energética de NPCs |
| I-30 | Técnicas pessoais | Manifestações próprias |
| I-31 | Fronteira Mortal | Limites existenciais avançados |
| I-32 | Interface individual | HUD e percepção |
| I-33 | Balanceamento | Progressão, riscos e diversidade |

### III — A Manipulação (41 sistemas)
Experimentar, transformar e construir. Conhecimento e engenharia como alternativas ao poder individual. APIs: Energy, Structure, Contract, Entity, World; Equipment e Impossible Geometry em avaliação.

| ID | Sistema | Escopo |
|---|---|---|
| M-01 | Conhecimento | Descoberta e aprendizagem |
| M-02 | Pesquisa | Investigação de materiais e fenômenos |
| M-03 | Experimentação | Testes e hipóteses |
| M-04 | Instrumentação | Observação e medição |
| M-05 | Propriedades materiais | Condutividade, estabilidade e compatibilidade |
| M-06 | Processamento | Refinamento e preparação |
| M-07 | Alquimia | Transformação e composição |
| M-08 | Medicina | Tratamentos naturais e energéticos |
| M-09 | Runas e símbolos | Organização de efeitos |
| M-10 | Componentes arcanos | Elementos das técnicas |
| M-11 | Feitiços | Manipulação consciente da Mana |
| M-12 | Criação de feitiços | Composição e personalização |
| M-13 | Instrumentos arcanos | Catalisadores, cajados e ferramentas |
| M-14 | Equipamentos convencionais | Itens com propriedades energéticas |
| M-15 | Encantamento e infusão | Aplicação de propriedades |
| M-16 | Formações | Organização espacial de efeitos |
| M-17 | Matrizes | Combinação de funções |
| M-18 | Altares | Estruturas funcionais |
| M-19 | Rituais | Processos complexos condicionais |
| M-20 | Armazenamento | Reservatórios e recipientes |
| M-21 | Captação energética | Aproveitamento de fontes naturais |
| M-22 | Transferência | Distribuição e condução |
| M-23 | Conversão | Transformação e eficiência |
| M-24 | Redes energéticas | Infraestrutura de distribuição |
| M-25 | Dispositivos arcanos | Máquinas e mecanismos |
| M-26 | Automação | Operação automatizada |
| M-27 | Instalações arcanas | Complexos industriais |
| M-28 | Entidades espirituais | Interação sobrenatural |
| M-29 | Invocação | Manifestação e comunicação |
| M-30 | Contratos | Pactos e obrigações |
| M-31 | Juramentos | Restrições voluntárias |
| M-32 | Bênçãos e maldições | Benefícios e consequências |
| M-33 | Autoridades | Manifestações mediadas |
| M-34 | Artes espaciais | Fronteiras e distâncias |
| M-35 | Domínios | Espaços isolados |
| M-36 | Engenharia cosmológica | Interação indireta com princípios fundamentais |
| M-37 | Grandes projetos | Realizações de end game |
| M-38 | Instrumentos portáteis | Pesquisa e manipulação em viagens |
| M-39 | Documentação arcana | Livros e tratados |
| M-40 | Integrações | Mythweaver, Create: Magitek e outros |
| M-41 | Balanceamento | Custos, eficiência e riscos |

## 5. Progressão do jogador
| Capítulo | Fase | Experiência |
|---|---|---|
| O Desconhecido | Early | Sobrevivência vanilla, biodiversidade e fenômenos |
| A Descoberta | Early | Recursos, criaturas, manuscritos e primeiros contatos |
| O Aprendizado | Early–Mid | Pesquisa, percepção, instrumentos e primeiras aplicações |
| O Desenvolvimento | Mid | Especialização, cultivação, alquimia e engenharia |
| A Primeira Abertura | Mid–Late | Compreensão da Origem |
| A Expansão | Late | Infraestrutura, expedições, técnicas e contratos |
| As Três Muralhas | Late–End | Investigação cosmológica |
| A Fronteira Mortal | End | Grandes descobertas, projetos e manifestações |

Não são desbloqueios lineares obrigatórios. Fenômenos avançados podem existir desde a geração. Estilos combináveis: explorador, naturalista, caçador, cultivador, artista marcial, mago, alquimista, engenheiro, pactuante e arquivista. O nômade progride por diversidade de ambientes, coleta, pesquisa portátil e técnicas; o sedentário por processamento, controle ambiental e automação. HUD revela informações conforme a compreensão. A Origem não deve ser uma classe aleatória nem resultado indesejado de tarefas repetitivas.

## 6. Roadmap técnico — 12 eras, 48 versões preliminares

### Era 1 — Fundação

Dependências: Energy Framework. Marco: Foundation Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.1.0 | Projeto, registros, configurações, testes e integração Energy |
| 0.2.0 | Tipos energéticos, propriedades, estados e interações |
| 0.3.0 | Propriedades materiais e registros naturais |
| 0.4.0 | Cristais, recipientes, instrumentos e conteúdo funcional |

### Era 2 — Natureza

Dependências: World API e Entity Framework. Marco: Natural World Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.5.0 | Geologia, mineralogia e depósitos |
| 0.6.0 | Botânica, árvores, plantas, frutos, fungos |
| 0.7.0 | Zoologia, fauna terrestre, aves e insetos |
| 0.8.0 | Fauna aquática, subterrânea e classificação |

### Era 3 — Ecossistemas

Dependências: World, Entity e Energy. Marco: Living World Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.9.0 | Biomas, habitats e integração vanilla |
| 0.10.0 | Comportamento, alimentação, territórios, reprodução e ecologia |
| 0.11.0 | Mana ambiental, Ley, Fontes Vernas e cristalização |
| 0.12.0 | Organismos energéticos, adaptação e fenômenos iniciais |

### Era 4 — Exploração e conhecimento

Dependências: World, Entity e Structure. Marco: Discovery Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.13.0 | Instrumentos de campo, amostras e observação |
| 0.14.0 | Diário, Bestiário, Herbário, Fungário e Compêndio Mineralógico |
| 0.15.0 | Sobrevivência nômade, pesquisa portátil, domesticação e cultivo |
| 0.16.0 | Manuscritos, vestígios, estruturas pequenas e lore |

### Era 5 — O Indivíduo

Dependências: Entity e Energy. Marco: Vitality Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.17.0 | Fisiologia, Corpo, Alma e registro da Origem |
| 0.18.0 | Reservatórios, Mana, Aura e circulação |
| 0.19.0 | Percepção, regeneração e talentos |
| 0.20.0 | Condições especiais, Anti-Mana, cristalização interna, morte e respawn |

### Era 6 — Cultivação e artes marciais

Dependências: Entity e Energy. Marco: Martial Ascension Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.21.0 | Meditação, cultivação e circulação |
| 0.22.0 | Fortalecimento corporal e limites |
| 0.23.0 | Manifestação de Aura, técnicas e estilos |
| 0.24.0 | Domínio, eficiência, sobrecargas e recuperação |

### Era 7 — Artes arcanas e alquimia

Dependências: Energy, Entity e Structure. Marco: Arcane Knowledge Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.25.0 | Pesquisa experimental, propriedades ocultas e processamento |
| 0.26.0 | Alquimia, medicina, refinamento e transformação |
| 0.27.0 | Runas, símbolos, componentes e técnicas iniciais |
| 0.28.0 | Criação de feitiços, catalisadores e personalização |

### Era 8 — Formações e engenharia

Dependências: Structure, Energy, World; Equipment em avaliação. Marco: Arcane Engineering Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.29.0 | Formações, matrizes, altares e multiblocos |
| 0.30.0 | Captação, armazenamento, transferência e redes |
| 0.31.0 | Dispositivos, infusão, processamento e equipamentos |
| 0.32.0 | Automação, instalações e ecossistemas artificiais |

### Era 9 — O sobrenatural

Dependências: Contract, Entity, Structure e Energy. Marco: Divine Contracts Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.33.0 | Entidades espirituais e sobrenaturais |
| 0.34.0 | Invocação, comunicação e rituais |
| 0.35.0 | Contratos, pactos, juramentos e obrigações |
| 0.36.0 | Bênçãos, maldições e autoridades mediadas |

### Era 10 — Identidade e transcendência

Dependências: Entity e Energy. Marco: Origin Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.37.0 | Maturação da Origem e identidade |
| 0.38.0 | Primeira Abertura e expressão |
| 0.39.0 | Técnicas pessoais e manifestações especializadas |
| 0.40.0 | Integridade espiritual, desequilíbrios e Fronteira Mortal |

### Era 11 — Fronteiras cosmológicas

Dependências: World, Structure, Energy, Entity; Impossible Geometry em avaliação. Marco: Cosmological Frontiers Update (nome provisório).

| Versão | Entrega |
|---|---|
| 0.41.0 | Estagnação, mutação e fenômenos avançados |
| 0.42.0 | Marés Negras e manifestações indiretas das Energias Fundamentais |
| 0.43.0 | Artes espaciais, domínios e ambientes isolados |
| 0.44.0 | Grandes projetos, expedições e engenharia cosmológica |

### Era 12 — Consolidação

Dependências: Todas as dependências efetivamente adotadas. Marco: Lançamento estável (nome provisório).

| Versão | Entrega |
|---|---|
| 0.45.0 | Integração dos pilares e revisão da progressão |
| 0.46.0 | Interfaces, efeitos, sons e documentação |
| 0.47.0 | Multiplayer, compatibilidade, geração e otimização |
| 0.48.0 | Balanceamento, correções, testes e preparação |

**1.0.0:** primeira versão estável consolidada, do início do mundo ao end game.

## 7. Documentação narrativa
- Cosmologia: Livro de Contos e Mitos, volumes III, IV e V.
- Natureza: Atlas Natural, Bestiário, Herbário, Fungário, Compêndio Mineralógico, Tratado de Ecologia, Tratado de Fenômenos.
- Indivíduo: Tratado de Fisiologia Energética, Tratado da Alma, Compêndio Marcial, Manual de Cultivação, Tratado da Origem.
- Arcana: Compêndio Alquímico, Grimório Arcano, Tratado de Formações, Manual de Engenharia Arcana, Tratado de Contratos, Tratado de Artes Espaciais.
- Pessoal: Diário de Campo e Caderno de Pesquisa. Conhecimento encontrado não equivale automaticamente a domínio prático. Observação não exige matar criaturas.

Títulos adicionais são propostas, não documentos canônicos já escritos. Narrativa ambiental, documental e emergente.

## 8. Integrações opcionais
| Mod | Integração |
|---|---|
| World Layers | Biodiversidade nas camadas do mundo |
| Palimpsest | Recursos antigos, ruínas e conhecimento perdido |
| Endless Dungeons | Criaturas, materiais e fenômenos subterrâneos |
| Forbidden Lands | Ecossistemas extremos |
| World Scars | Impacto de acontecimentos extraordinários |
| Underground Oceans | Ecossistemas aquáticos profundos |
| Wandering Islands | Habitats isolados |
| Celestial Navigation | Recursos e engenharia energética |
| Naval Command | Energia em embarcações e combate naval |
| Battlefield Commander | Capacidades marciais em combate organizado |
| Civitas | Agricultura, medicina, recursos, conhecimento e economia |
| Imperators | Megafauna e ecossistemas |
| Paracausal | Anomalias que desafiam leis naturais |
| Mimic Ecosystem | Interações com criaturas miméticas |
| World Consciousness | Consciência ambiental |
| Mythweaver | Forja lendária, armas vivas e artefatos |
| Create: Magitek | Industrialização e automação mágica |
| Create: Shipyards | Materiais e engenharia naval |

## 9. Diretrizes obrigatórias
Normalidade; independência do mundo; liberdade de especialização; mobilidade; infraestrutura como vantagem de escala; descoberta por exploração e experimentação; coerência com lore; diversidade de caminhos; consequências para manipulações extraordinárias; especialização de materiais e organismos; modularidade; compatibilidade vanilla; desempenho; persistência e migrações; autoridade do servidor; configuração de geração, frequência, dificuldade e desempenho; extensibilidade por datapacks e addons.

Simulação individual em áreas ativas e modelos regionais simplificados quando necessários. Evitar carregar chunks à força ou simular todo o planeta. Biomas devem possuir identidade ecológica, não apenas recolorações. Fauna ordinária, adaptada, bestas mágicas, marciais, seres espirituais e monstros são categorias conceituais, não escala fixa de poder. Materiais têm propriedades distintas, não apenas tiers superiores ao diamante.

## 10. Processo de desenvolvimento
1. Aprovar Game Design da versão.
2. Identificar APIs necessárias.
3. Especificar tecnicamente.
4. Implementar em branch independente.
5. Executar testes unitários e Minecraft GameTests.
6. Compilar e validar no GitHub Actions.
7. Disponibilizar JAR para testes manuais.
8. Corrigir e revalidar.
9. Aprovar e realizar merge na main.
10. Atualizar documentação e changelog.

Sem exigência de JDK local. Validação: geração, distribuição de recursos, spawn, comportamento, reprodução, crescimento, ecologia, conservação energética, progressão alternativa, persistência, migração, multiplayer real, TPS, memória, compatibilidade. Testes de desempenho, persistência e multiplayer devem acompanhar cada sistema relevante, não ficar exclusivamente para a Era XII.

## 11. Checklist mestre (33 etapas)
### Planejamento
- [x] Identidade e escopo
- [x] Arquitetura de dependências preliminar
- [x] Três pilares
- [x] Roadmap geral preliminar
- [ ] Aprovação definitiva do roadmap
### Game Design
- [ ] O Mundo
- [ ] O Indivíduo
- [ ] A Manipulação
- [ ] Progressão completa detalhada
- [ ] Documentação narrativa
- [ ] Direção artística
- [ ] Especificações técnicas
### Infraestrutura
- [x] Energy Framework
- [ ] World API
- [ ] Entity Framework
- [ ] Structure Framework
- [ ] Contract API
- [ ] Avaliação Equipment Framework
- [ ] Avaliação Impossible Geometry
- [x] Repositório e ambiente de desenvolvimento
### Implementação
- [ ] Era I — Fundação
- [ ] Era II — Natureza
- [ ] Era III — Ecossistemas
- [ ] Era IV — Exploração e conhecimento
- [ ] Era V — O Indivíduo
- [ ] Era VI — Cultivação e artes marciais
- [ ] Era VII — Artes arcanas e alquimia
- [ ] Era VIII — Formações e engenharia
- [ ] Era IX — O sobrenatural
- [ ] Era X — Identidade e transcendência
- [ ] Era XI — Fronteiras cosmológicas
- [ ] Era XII — Consolidação
- [ ] Lançamento 1.0.0

## 12. Questões abertas e próxima etapa
Próximo trabalho: W-01 — História Natural do Mundo. Definir a natureza antes e depois do Clarão Branco, suas leis e classificação de organismos e materiais, antes de catalogar espécies e biomas.

Permanecem abertas: morte e respawn; formação procedural e escolha consciente da Origem; critérios da Primeira Abertura; cultivação e limites; recuperação espiritual; Anti-Mana; implementação de ecologia regional; viabilidade espacial; destino de Mythweaver; catálogos de conteúdo e direção artística.

Este roadmap preserva o planejamento da conversa, não substitui os volumes originais de lore nem constitui especificação técnica definitiva. As 48 versões, nomes, escopos e dependências são propostas revisáveis. O repositório AME contém Foundations A e B integradas e validadas; Foundation C validada pelo proprietário. Energy Framework concluída com limitação conhecida de validação multiplayer real com dois clientes pendente. A antecipação de testes contínuos é uma clarificação de planejamento, não uma implementação.

Foundation B integrada (PR #3, merge 4cccfa8dc9f39a71b37c050896ee339b90baee73). CI 47530812523 no commit 13f4d7f74d9e542deb4a980ebcfcd3dcd98a7c03: 6 testes unitários e 2 GameTests aprovados; usuário confirmou 14/14 testes manuais. Artefato 15936844050. Morte, respawn, regeneração, balanceamento e sincronização cliente fora do escopo.
