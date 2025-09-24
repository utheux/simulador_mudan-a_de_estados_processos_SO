import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SO {
    private final List<Processo> tabelaDeProcessos;
    private final List<Processo> processosAtivos;
    private static final int QUANTUM = 1000;
    private final Random random = new Random();

    public SO() {
        this.tabelaDeProcessos = new ArrayList<>();

        tabelaDeProcessos.add(new Processo(0, 10000));
        tabelaDeProcessos.add(new Processo(1, 5000));
        tabelaDeProcessos.add(new Processo(2, 7000));
        tabelaDeProcessos.add(new Processo(3, 3000));
        tabelaDeProcessos.add(new Processo(4, 3000));
        tabelaDeProcessos.add(new Processo(5, 8000));
        tabelaDeProcessos.add(new Processo(6, 2000));
        tabelaDeProcessos.add(new Processo(7, 5000));
        tabelaDeProcessos.add(new Processo(8, 4000));
        tabelaDeProcessos.add(new Processo(9, 10000));

        this.processosAtivos = new ArrayList<>(this.tabelaDeProcessos);

    }

    public void iniciarSimulacao() {
        try (FileWriter writer = new FileWriter("tabelaDeProcessos.txt", false)) {
            writer.write("INÍCIO DA SIMULAÇÃO DO SISTEMA OPERACIONAL\n\n");
        } catch (IOException e) {
            System.err.println("Não foi possível limpar o arquivo de log: " + e.getMessage());
        }

        System.out.println(">>>> INICIANDO SIMULAÇÃO DO SISTEMA OPERACIONAL <<<<");

        int round = 1;
        while (!processosAtivos.isEmpty()) {
            System.out.println("\n--- INICIANDO ROUND " + (round++) + " DO ESCALONADOR ---");

            for (Processo processo : this.tabelaDeProcessos) {
                if (!processosAtivos.contains(processo)) {
                    continue;
                }

                if (processo.getEP() == EstadoDoProcesso.BLOQUEADO) {
                    if (random.nextInt(100) < 30) {
                        System.out.println("--- Processo " + processo.getPID() + " DESBLOQUEADO e movido para PRONTO ---");
                        processo.setEP(EstadoDoProcesso.PRONTO);
                    } else {
                        System.out.println("--- Processo " + processo.getPID() + " continua BLOQUEADO ---");
                    }
                }

                if (processo.getEP() == EstadoDoProcesso.PRONTO) {
                    System.out.println("\n>>> COLOCANDO PROCESSO " + processo.getPID() + " PARA EXECUTAR <<<");
                    processo.setEP(EstadoDoProcesso.EXECUTANDO);
                    processo.incrementaN_CPU();

                    boolean sofreuPreempcao = false;

                    for (int ciclo = 0; ciclo < QUANTUM; ciclo++) {
                        processo.executarCiclo();

                        if (processo.isTerminado()) {
                            System.out.println("\n************************************************");
                            System.out.println("PROCESSO " + processo.getPID() + " TERMINOU SUA EXECUÇÃO!");
                            System.out.println("Dados Finais:");
                            System.out.print(processo); // Obs 5
                            System.out.println("************************************************\n");
                            processosAtivos.remove(processo);
                            sofreuPreempcao = true;
                            break;
                        }

                        if (random.nextInt(100) < 1) {
                            processo.incrementaNES();
                            TrocaDeContexto.guardaEmTabelaDeProcessos(processo, EstadoDoProcesso.BLOQUEADO);
                            sofreuPreempcao = true;
                            break;
                        }
                    }

                    if (!sofreuPreempcao) {
                        TrocaDeContexto.guardaEmTabelaDeProcessos(processo, EstadoDoProcesso.PRONTO);
                    }
                }
            }
        }
        System.out.println(">>>> TODOS OS PROCESSOS FORAM CONCLUÍDOS. SIMULAÇÃO TERMINADA. <<<<");
        System.out.println("Verifique o arquivo 'tabelaDeProcessos.txt' para o log detalhado das trocas de contexto.");
    }
}
