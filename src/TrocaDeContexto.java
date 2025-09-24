import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class TrocaDeContexto {

    public TrocaDeContexto() {}

    public static void guardaEmTabelaDeProcessos(Processo processo, EstadoDoProcesso novoEstadoDoProcesso) {

        System.out.println("\n============== Troca de Contexto ===============\n");
        System.out.println("Processo " + processo.getPID() + ": " + processo.getEP() + "=>" + novoEstadoDoProcesso);
        System.out.println("Dados do Processo Salvo:");
        System.out.print(processo);
        System.out.println("================================================\n");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("tabelaDeProcessos.txt", true))){
            writer.write("\n============== TrocaDeContexto ===============\n");
            writer.write("PROCESSO " + processo.getPID() + "\n");
            writer.write(processo.getEP() + "=>" + novoEstadoDoProcesso + "\n");
            processo.setEP(novoEstadoDoProcesso);
            writer.write(processo.toString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}
