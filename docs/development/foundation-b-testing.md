# Foundation B — validação manual (após CI verde)

Instalar os JARs AME 0.1.0 e Energy Framework 1.0.0 em Minecraft 1.21.1 / NeoForge 21.1.268. Criar mundo de teste com cheats. Não usar mundo principal.

1. Inicializar jogo e verificar ambos os mods.
2. /ametest status @s deve indicar dados não inicializados.
3. /ametest initialize @s 100 200; ambos saldos zero.
4. /ametest insert mana @s 150; Mana 100/100, Aura 0/200.
5. /ametest insert aura @s 70; Aura 70/200.
6. /ametest consume mana @s 30; Mana 70/100.
7. /ametest consume aura @s 100; Aura 0/200.
8. Repetir initialize deve recusar sobrescrita.
9. /summon minecraft:pig ~ ~ ~ {Tags:["ame_test"],PersistenceRequired:1b}
10. /ametest initialize @e[type=minecraft:pig,tag=ame_test,limit=1] 50 80
11. /ametest insert aura @e[type=minecraft:pig,tag=ame_test,limit=1] 40; jogador permanece inalterado.
12. Salvar, sair, reabrir mundo e consultar ambos os alvos; jogador Mana 70/Aura 0, porco Mana 0/Aura 40, capacidades preservadas.
13. Testar quantidade negativa (rejeitada), alvo não vivo (rejeitado), consumo acima do saldo (limitado).
14. Confirmar que usuário sem permissão de operador não pode executar /ametest (servidor multiplayer, se disponível).

Capacidades são fixtures, não balanceamento. Morte/respawn, sincronização cliente e multiplayer real não certificados. GameTests verificam isolamento de entidades e NBT; não substituem salvamento/reabertura manual.
