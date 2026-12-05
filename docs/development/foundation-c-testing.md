# Foundation C — validação manual

Use o JAR produzido pelo CI com Minecraft Java 1.21.1, NeoForge 21.1.268, Java 21 e Energy Framework 1.0.0. Use mundos descartáveis com comandos habilitados e faça uma cópia de qualquer mundo usado para teste de atualização.

1. Abra o jogo e confira a versão 0.1.0 do AME e a presença da Energy Framework na lista de mods.
2. Crie um mundo. Confirme que a tela de criação abre após o carregamento. Feche com Esc antes de confirmar e reabra com I.
3. Escolha início livre e confira a prévia. Confirme e verifique humano, comum, equilibrada, sem especialização e nenhuma condição. A ficha deve mostrar Mana 0/100 e Aura 0/100.
4. Em outro mundo, escolha início personalizado. Selecione elfo, ágil e aptidão arcana. Confira a prévia, volte, mude uma opção e confirme a seleção final. Verifique linhagem comum e reservatórios padrão.
5. Em outro mundo, escolha início aleatório. Confira que a prévia não exibe um sorteio. Confirme e verifique que a ficha apresenta uma raça, uma constituição e um talento do catálogo.
6. Em outro mundo, escolha início desconhecido. Confirme que nome, modalidade, raça e linhagem aparecem e que constituição e talento aparecem como Desconhecido. Feche e reabra a ficha.
7. Mude o idioma para English (US) e confira traduções de criação, ficha, catálogo e controles. Volte para Português (Brasil).
8. Remapeie a tecla da ficha. Verifique a nova tecla e confirme que a ficha somente consulta dados.
9. Execute `/ametest insert mana @s 37` e `/ametest insert aura @s 52`. Reabra a ficha e confira 37/100 e 52/100. Execute `/ametest initialize @s 120 220` e verifique que o comando recusa a sobrescrita.
10. Salve, feche e reabra. A criação não deve reaparecer. Verifique características, ocultação e os dois saldos.
11. Com keepInventory desativado, leve um item e experiência. Use `/kill @s`, renasça e confira as perdas vanilla, ficha intacta, saldos preservados e ausência da tela de criação. Repita com keepInventory ativado e confira a retenção vanilla.
12. Viaje ao Nether e volte. Confira que ficha e energia foram preservadas. Em um mundo com acesso ao End, teste também o retorno pelo portal de saída.
13. Atualize uma cópia de um mundo da Foundation B no qual a energia já exista. Registre capacidades e saldos antes de atualizar. Confirme a criação e verifique que a ficha e `/ametest status @s` preservam todos os valores.
14. Se houver uma cópia de mundo com perfil criado na build intermediária, atualize e verifique que nome e modalidade permanecem, sem reabrir a criação. As características ausentes assumem os padrões, respeitando a ocultação pela modalidade.
15. Em servidor dedicado, conecte dois jogadores. Escolha modalidades diferentes e verifique que cada jogador consulta apenas sua própria ficha e energia. Reconecte e confirme a persistência independente. Verifique que jogadores sem permissão não podem executar `/ametest`.
16. Em um mundo Hardcore descartável, morra e confira o comportamento vanilla da tela de morte e do modo espectador. A tela de criação não deve reaparecer.

Registre o SHA do commit, a execução do Actions, o idioma, o resultado de cada item e as etapas para reproduzir qualquer falha.
