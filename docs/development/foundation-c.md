# Foundation C — individualização

A ficha é criada no primeiro acesso ao mundo. O servidor valida a modalidade e as escolhas, cria a identidade uma única vez e retorna a ficha de consulta ao cliente. O cliente pode fechar a criação com Esc antes de enviar e reabri-la com I. A tecla I é configurável nos controles do Minecraft.

| Modalidade | Características iniciais |
|---|---|
| Livre | Humano, linhagem comum, constituição equilibrada, sem especialização e sem condições |
| Personalizada | Escolha de raça, constituição e talento, com prévia antes da confirmação |
| Aleatória | Sorteio uniforme de raça, constituição e talento no servidor, no momento da confirmação |
| Desconhecida | Mesmo sorteio da modalidade aleatória. A ficha mostra raça e linhagem e oculta constituição e talento até eventual descoberta |

O catálogo experimental contém humano, elfo e anão, linhagem comum, constituições equilibrada, robusta, ágil e sensível, e talentos físico, arcano, perceptivo, intelectual ou sem especialização. As listas de opções são centralizadas em código e os perfis persistem IDs estáveis em vez de índices ou traduções. Acrescentar um item ao catálogo e às traduções preserva a estrutura do perfil. A lista vazia de condições representa nenhuma condição especial. Raça, constituição e talento são características informativas. Alma, Origem, hereditariedade, autoconhecimento e efeitos mecânicos têm desenvolvimento posterior.

A ficha de consulta é somente leitura e apresenta os saldos e capacidades na abertura. O servidor deriva a ficha pública da ficha persistida e omite valores privados antes de serializar o pacote. Descobertas e histórico têm campos persistentes para uso futuro. O formato 2 mantém nome, UUID, modalidade e estado de criação. Perfis criados no formato 1 recebem características padrão determinísticas, preservando identidade e modalidade. Perfis pendentes continuam pendentes.

A criação inicializa apenas reservatórios ausentes com Mana 0/100 e Aura 0/100. O login também inicializa reservatórios ausentes em perfis já criados pelo formato intermediário. Convém usar os comandos /ametest para diagnóstico. A política experimental de respawn preserva perfil e energia, incluindo capacidades e saldos, sem alterar as consequências vanilla. A cópia reutiliza o estado imutável do attachment e as operações de energia abrem uma instância independente a partir desse estado.

O [roteiro de validação manual](foundation-c-testing.md) cobre os fluxos jogáveis. A validação manual pertence ao proprietário após o CI.
