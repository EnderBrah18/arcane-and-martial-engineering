# Plano de testes — futuro

**Estado:** não há código ou testes AME implementados.

Ao iniciar a implementação, preparar Gradle Wrapper, Java 21 e GitHub Actions com build, testes unitários e GameTests NeoForge pertinentes. O CI deverá falhar explicitamente se faltarem resultados essenciais e deverá publicar o JAR principal separado de qualquer Testmod.

## Áreas a testar
- Geração e compatibilidade de biomas, minérios, flora e estruturas.
- Spawns, comportamentos, persistência, agricultura e reprodução.
- Mana ambiental, geração, regeneração, transferência e conservação.
- Persistência de dados, salvamento, carregamento e migrações.
- Progressão nômade e sedentária; ausência de bloqueios não intencionais.
- Autoridade de servidor, sincronização e multiplayer real.
- TPS e memória em biomas povoados, farms e exploração rápida.
- Compatibilidade com dimensões vanilla e com mods opcionais instalados/ausentes.

## Fluxo de validação
Codex/ambiente remoto e GitHub Actions fazem a compilação e testes automáticos. O usuário testa manualmente em Minecraft, sem JDK local obrigatório. Documentar quais testes foram realmente executados e quais permanecem pendentes.
