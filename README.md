# Motor de Classificação de Risco Operacional Industrial

Algoritmo de score ponderado para classificação de risco operacional industrial construído em Java 21.

Avalia indicadores de equipamentos coletados do chão de fábrica e classifica o risco operacional em Baixo, Médio, Alto ou Crítico, com identificação automática da causa principal e recomendação de ação.

---

## O Problema

Indústrias como energia, mineração e manufatura operam equipamentos que geram dados continuamente. Sem uma forma estruturada de interpretar esses dados, as decisões de manutenção são reativas e custosas. Esse algoritmo transforma indicadores brutos em inteligência de risco acionável.

Empresas como Copasa, Cemig, Vale, Samarco, Embraer e Ambev enfrentam esse desafio diariamente. Uma única falha não planejada de equipamento representa prejuízo financeiro, parada de produção e risco à segurança.

---

## Como Funciona

O algoritmo coleta 7 indicadores do chão de fábrica e atribui pontos ponderados a cada um. A soma total determina o nível de risco do equipamento.

| Indicador | Pontos Máximos |
|---|---|
| Dias desde a última manutenção | 20 |
| Número de falhas no último mês | 20 |
| OEE atual (Overall Equipment Effectiveness) | 20 |
| Taxa de rejeição | 15 |
| Horas contínuas de operação | 10 |
| Incidentes de segurança no turno | 10 |
| Horas extras do operador na semana | 5 |

### Classificação de Risco

| Score | Nível | Ação |
|---|---|---|
| 0 a 25 | BAIXO | Continuar monitoramento normal |
| 26 a 50 | MÉDIO | Agendar manutenção preventiva em até 15 dias |
| 51 a 75 | ALTO | Inspeção imediata necessária. Reduzir carga de operação |
| 76 a 100 | CRÍTICO | PARAR EQUIPAMENTO. Manutenção emergencial necessária |

Após o cálculo do score, o algoritmo identifica qual indicador contribuiu com mais pontos e o retorna como causa principal do risco.

---

## Exemplo de Saída

```
=== Industrial Risk Scoring Engine ===

Equipment name: Hydraulic Press
Days since last maintenance: 95
Number of failures in the last month: 10
Current OEE (0 to 100): 20
Rejection rate in % (0 to 100): 30
Continuous operating hours: 50
Security incidents this shift: 10
Operator overtime hours this week: 20

==========================================
        OPERATIONAL RISK REPORT
==========================================
Equipment   : Hydraulic Press
Score       : 82 / 100
Risk level  : CRITICAL
Main cause  : High failure rate
Action      : STOP EQUIPMENT. Emergency maintenance required.
==========================================
```

---

## Roadmap

O algoritmo foi projetado para evoluir. À medida que mais dados do chão de fábrica são coletados, os pesos e faixas de pontuação podem ser recalibrados para refletir melhor a realidade de cada planta industrial.

Próximos passos planejados:

- Expor o motor de decisão como uma API REST via Spring Boot
- Integrar com sistemas ERP de almoxarifado para acionar automaticamente ordens de compra, chamados de manutenção e bloqueio de equipamentos
- Recalibrar os pesos automaticamente com base em dados históricos coletados da planta
- Adicionar suporte para análise de múltiplos equipamentos em uma única execução

---

## Tecnologias

- Java 21
- VS Code com Extension Pack for Java
- JDK 21 (Eclipse Adoptium)

---

## Sobre

Construído como parte do desafio #100DaysOfCodeWithAngie, com foco em desenvolvimento backend com Java aplicado a problemas reais industriais e financeiros.