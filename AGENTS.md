# Instruções para trabalhar no TechFênix FTC

Leia [ARCHITECTURE.md](ARCHITECTURE.md) antes de revisar ou modificar o controle do robô. Consulte a implementação atual e o histórico quando houver divergência. Trate as pendências como hipóteses ou tarefas futuras, sem ampliar o pedido automaticamente.

## Como trabalhar

- Responda em português brasileiro. Preserve os nomes e as convenções Java dos arquivos vizinhos.
- Confira a branch e as alterações locais com `git status -sb`. A nova arquitetura está em `main`. Preserve as alterações da equipe.
- Em uma revisão, apresente primeiro os problemas concretos com arquivo, linha, sequência que reproduz o problema e impacto. Diferencie violações de arquitetura, falhas funcionais e sugestões.
- Prefira a solução mais simples que preserve os contratos. Evite novas flags, estados ou abstrações quando o mecanismo existente já expressa a regra.
- Mantenha mudanças de comportamento documentadas em ARCHITECTURE.md. Faça commit e push quando solicitado.

## Limites de responsabilidade

- TeleOp captura entradas e conversa com Robot. Preserve os métodos de leitura dos gatilhos sem efeitos sobre a máquina de estados global.
- Robot coordena subsistemas. Intake e Outtake coordenam os próprios filhos. Evite dependências diretas entre irmãos.
- A agregadora define quando uma ação é permitida. O mecanismo interpreta a permissão e decide como acionar o hardware. Mantenha as potências e os detalhes de controle no mecanismo.
- No SuckIntake manual, processe os gatilhos antes de executar a ação. Expulsão tem prioridade. Bloquear coleta impede potência positiva e mantém a expulsão disponível. Liberar coleta sem gatilho mantém o motor parado.
- Verifique manual e automático separadamente. A prioridade dos gatilhos sobre TRANSFER pertence ao modo manual.

## Validação

Use a tabela de ARCHITECTURE.md para alterações no Intake. Verifique mudanças de estado no mesmo ciclo e interrupções de comandos pendentes. Com Android SDK e JDK configurados, compile pelo Gradle Wrapper, por exemplo `./gradlew :TeamCode:assembleDebug` ou `.\gradlew.bat :TeamCode:assembleDebug` no PowerShell. Informe quais verificações foram executadas e distinga simulação, compilação e teste no robô.
