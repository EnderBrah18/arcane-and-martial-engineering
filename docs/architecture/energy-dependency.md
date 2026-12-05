# Foundation B — dependência energética

Consumo inicial do JAR de produção Energy Framework 1.0.0, sem incorporar classes no JAR AME. Build de referência: run 47472497374, artefato 15912112938. O artefato expira em 2027-03-05; substituir por distribuição privada durável antes disso.

CI: criar secret ENERGY_FRAMEWORK_READ_TOKEN no AME, token fine-grained limitado ao repositório energy-framework com Actions: Read. Não enviar token no chat nem commitar. O workflow baixa o artefato fixado. Gradle aceita -PenergyFrameworkJar=/caminho/energy-framework-1.0.0.jar para ambiente remoto alternativo. Não requer JDK local do usuário.

Mana e Aura são tipos distintos no registro global. Capacidade 100 no teste é exclusivamente fixture, não balanceamento de gameplay. Persistência, comandos, GameTests, política de morte e sincronização ainda pendentes. Nenhuma Alma ou Origem registrada como energia.
