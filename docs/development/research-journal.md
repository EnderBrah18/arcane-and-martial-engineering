# Mesa de Pesquisa e Caderno de Campo

O protótipo aplica a moldura aprovada à criação de personagem. Quatro modalidades ficam na coluna esquerda. A prévia central usa a skin atual e o início personalizado apresenta raça, constituição e talento com descrições contextualizadas. As regras de criação e a visibilidade da ficha continuam a ser validadas pelo servidor.

A Mesa de Pesquisa usa temporariamente o modelo da estante vanilla. Use-a para receber o primeiro Caderno de Campo. Clicar na capa do caderno abre o índice. O título fica na página esquerda e os seis atalhos levam aos capítulos. A seta inferior volta da página ao índice e do índice à capa. As páginas incorporadas são uma descoberta pessoal persistente. A mesa consome uma página inédita e devolve a consulta atualizada. Páginas duplicadas permanecem no inventário.

## Primeira validação manual

- Combine uma estante, papel e bolsa de tinta para criar a Mesa de Pesquisa. Coloque-a e interaja com a mão vazia. Confira o recebimento do caderno. Reabra a mesa e confira que ela não entrega outro.
- Abra o caderno pelo item. Clique na capa e no capítulo Despertar. Pressione Esc e confira o retorno ao índice. No índice, Esc fecha o caderno e a seta dourada volta à capa. Verifique se o mundo aparece ao redor do contorno da capa e do papel, e se os nomes dos capítulos são legíveis.
- Combine papel com fragmento de ametista para obter a página de Mana e Aura. Use-a na Mesa de Pesquisa e confira a leitura liberada. Use uma segunda cópia e confira que ela não é consumida.
- As outras receitas temporárias usam papel com ferro bruto, bússola, pena ou sementes de trigo para Minérios, Biomas, Fauna e Flora respectivamente. O caderno também pode ser recuperado combinando papel e livro.
- Salve e reabra o mundo, morra e renasça. Confira que páginas incorporadas permanecem disponíveis. Em um mundo novo, confira os quatro modos da criação, as descrições após trocar opções, a prévia, os botões de revisão e a escala da interface.
- O capítulo inicial apresenta o Despertar como conteúdo de leitura. O exercício jogável e a distribuição das páginas em estruturas estão planejados para uma etapa posterior.

## Avaliação de APIs

- Minecraft 1.21.1 e NeoForge 21.1.268 foram reutilizados para telas, botões, renderização da skin, modelos, receitas, registros, attachments persistentes e pacotes. A lógica específica do AME cobre o desbloqueio de capítulos e a interação da mesa. [Telas do NeoForge](https://docs.neoforged.net/docs/1.21.1/gui/screens/)
- Patchouli foi consultado como alternativa para livros por dados. O projeto mantém uma distribuição para NeoForge 1.21.1 e informa a licença CC BY-NC-SA 3.0 sobre código e arte originais. A avaliação encerrou antes de resolver dependências transitivas porque esta etapa já reutiliza as APIs nativas e precisa ligar a Mesa de Pesquisa à progressão pessoal do AME. Nenhuma parte do Patchouli foi adotada ou copiada. [Projeto, distribuições e licença](https://github.com/VazkiiMods/Patchouli)
- O Energy Framework 1.0.0 permanece a dependência energética aprovada e é resolvido pelo mecanismo existente. A pesquisa não usa o Entity Framework.
- O inventário da pasta compartilhada APIs foi consultado em modo de leitura. Os metadados do Patchouli 1.21.1-93 confirmam o loader e a licença da documentação upstream. JEI 19.76.1.484 e EMI 1.1.24 declaram MIT e são candidatos para descoberta de receitas. Jade 15.10.6 declara CC BY-NC-SA 4.0 e é candidato para inspeção contextual no mundo. Nenhum desses três atende ao fluxo do caderno já coberto nesta etapa. Foram catalogados também Architectury, Balm, Cloth Config, Curios, GeckoLib, Moonlight, Pehkui, PlayerAnimationLib, PuzzlesLib e SmartBrainLib. Nenhum JAR da pasta entrou no classpath ou no artefato de produção.
