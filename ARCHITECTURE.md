# TechFênix FTC · Arquitetura BIOBUZZ 2026–27

Referência da implementação revisada em `main` no commit `b429975`. O código da equipe fica em [TeamCode](TeamCode/src/main/java/org/firstinspires/ftc/teamcode).

## Quem decide o quê

A agregadora coordena quando os filhos podem atuar. Cada mecanismo sabe como executar sua ação. O piloto pode expelir enquanto o robô prepara um lançamento. Esses comportamentos coexistem porque os estados têm escopos diferentes.

| Componente | Responsabilidade |
| --- | --- |
| TeleopSolo | Traduz botões em solicitações e encaminha valores dos gatilhos e joysticks para Robot. |
| Robot | Coordena Intake, Outtake e Movimentacao. Decide a permissão de coleta a partir do lançamento e da prontidão informada pelo Outtake. |
| Intake | Coordena Flower e SuckIntake. Repassa os controles e a permissão ao SuckIntake. |
| Outtake | Coordena Shooter, Torreta e Trava. Consulta o Shooter e controla a abertura da trava. |
| Mecanismos | Interpretam estados, leem sensores e aplicam potência ou posição com as convenções de seu hardware. |
| GerenciadorDeTelemetria | Seleciona grupos de dados. Hoje vários mecanismos também chamam `update()`. |

Os subsistemas irmãos se comunicam por meio da agregadora comum. Por exemplo, Robot passa o heading de Movimentacao ao Outtake. O SuckIntake desconhece o Shooter e os limites de RPM.

## Ciclo e máquinas de estados

1. TeleopSolo lê as entradas. A, B e Y selecionam lançamentos perto, médio e longe. Os métodos `coleta()` e `expelir()` retornam valores sem alterar o estado global.
2. Robot.run processa mudanças de estado, executa Movimentacao, Outtake e Intake nessa ordem e encaminha a telemetria.
3. As agregadoras mapeiam enums para Commands do Ivy. Ao mudar de estado, agendam a ação correspondente. Uma espera pode atravessar vários ciclos. Alterar o enum por si só não comprova que o comando anterior foi cancelado.
4. O SuckIntake usa Runnables locais. No manual, interpreta primeiro os gatilhos e depois executa a ação no mesmo ciclo. COLETA e EXPELIR reaplicam a potência continuamente para acompanhar o piloto.

## Contrato do SuckIntake manual

Robot inicia com `coletaLiberada = true`. A preparação bloqueia a coleta. O comando a libera quando o estado do Outtake corresponde ao lançamento pedido e `shooterPronto()` retorna verdadeiro. O STOPPED manual de Robot encerra o lançamento e restaura a permissão. O STOPPED do SuckIntake representa o motor parado.

| Entradas no ciclo | Permissão | Estado local | Potência esperada |
| --- | --- | --- | --- |
| Esquerdo pressionado, inclusive com ambos | Qualquer | EXPELIR | Negativa, proporcional ao esquerdo |
| Só direito pressionado | Bloqueada | STOPPED | Zero |
| Só direito pressionado | Liberada | COLETA | Direito × maxPowerIntake |
| Nenhum gatilho | Qualquer | STOPPED | Zero |

Liberar a coleta não inicia o motor sozinho. Se o piloto mantiver o direito pressionado, a coleta começa ao liberar. Se soltar antes, o motor continua parado.

### Por que foi feito assim

- Mudar EstadosRobot nos gatilhos sobrescrevia o lançamento no mesmo loop. A escolha local preserva a ação global.
- Forçar EXPELIR durante a espera confundia uma restrição com uma ação. A permissão representa apenas o bloqueio da potência positiva.
- Filtrar a entrada antes de receber a permissão usava o valor do ciclo anterior. A decisão agora ocorre em `gerenciarControleManual(coletaLiberada)`.
- No manual os gatilhos prevalecem até sobre TRANSFER. No automático a agregadora escolhe o estado e TRANSFER usa maxPowerTransfer. Se for necessário transferir sob comando no manual, definir primeiro quem assume e devolve o controle.

## Pendências da revisão

Estes itens são riscos ou propostas a validar. Conferir o código atual antes de implementar.

- **Lançamento automático.** A flag só atua no manual. Verificar a parada do Intake durante a preparação e o comando explícito de alimentação quando pronto.
- **Prontidão.** Os alvos de RPM começam em zero. A comparação com a margem pode liberar a coleta com o motor parado. Validar alvo positivo e a correspondência com o lançamento atual. Definir se uma queda posterior de RPM deve bloquear novamente.
- **Interrupção.** Verificar o agendamento do Ivy ao trocar distância ou cancelar durante uma espera. Um comando antigo não deve liberar a coleta ou abrir a trava. TeleopSolo ainda não mapeia STOPPED para um botão.
- **Torreta.** Conferir a conversão de radianos do heading e de atan2 para graus usados em AngleControl, nos limites e no encoder. Uma diferença de π/2 rad deve representar 90°.
- **Telemetria.** Avaliar um único envio por destino por ciclo, mantendo a coleta de dados nos mecanismos.

## Verificação de regressão

Repetir as quatro linhas da tabela com o motor inicialmente parado e em movimento. Iniciar o lançamento segurando o direito, testar a expulsão durante a espera e soltar ambos antes da liberação. Repetir mantendo o direito até a liberação. Trocar de distância e cancelar antes de atingir RPM. Conferir o estado global, o estado local, a permissão e a potência a cada ciclo. Testar o automático separadamente, inclusive TRANSFER.

A revisão de b429975 usou um motor simulado em um teste temporário do SuckIntake. A integração do Ivy, o projeto Android completo e o comportamento físico continuam exigindo validação própria.
