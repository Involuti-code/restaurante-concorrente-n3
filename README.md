# Restaurante Concorrente — N3

Simulacao em Java de um restaurante com multiplas threads (garcons, cozinheiros, entregadores, gerente).

**Requisito:** JDK 8 ou superior (`java` e `javac` no PATH).

## Como rodar (Windows)

Abra o terminal **na pasta deste projeto** e use `.\` no PowerShell:

```powershell
cd restaurante-concorrente
.\compile.bat
```

### Demonstracoes para o video

| Comando | Descricao |
|---------|-----------|
| `.\run.bat` | Semana 1 — versao ingenua (com bugs) |
| `.\run_sincronizado.bat` | Semana 2 — versao corrigida |
| `.\run_comparativo.bat` | Comparativo ingenua vs sincronizada |
| `.\run_stress.bat` | Stress test (300 pedidos, 46 threads) |

### PowerShell vs CMD

- **PowerShell:** `.\compile.bat`, `.\run.bat`, etc.
- **CMD:** `compile.bat`, `run.bat`, etc.

### Manual (qualquer SO)

```bat
compile.bat
java -cp bin Main
java -cp bin MainSincronizado
java -cp bin MainComparativo
java -cp bin StressTest
```

## Estrutura

```
src/
  modelo/       RestauranteIngenuo, RestauranteSincronizado
  threads/      Garcom, Cozinheiro, Entregador, Gerente
  simulacao/    Configuracao e orquestracao
  Main*.java    Pontos de entrada
```
