public class Processo {
    int PID; //identificado do processo
    int tempoTotalExecucao;
    int TP; //tempo de processamento
    int CP; //contador de programa
    EstadoDoProcesso EP;
    int NES; // número de vezes que realizou uma operação de E/S
    int N_CPU; // númeoro de vezes que usou a CPU

    public Processo(int PID, int tempoTotalExecucao) {
        this.PID = PID;
        this.tempoTotalExecucao = tempoTotalExecucao;
        this.TP = 0;
        this.EP = EstadoDoProcesso.PRONTO;
        this.CP = 0;
        this.NES = 0;
        this.N_CPU = 0;
    }

    public void executarCiclo() {
        this.TP++;
        this.CP = this.TP + 1;
    }

    public boolean isTerminado() {
        return this.TP >= this.tempoTotalExecucao;
    }

    @Override
    public String toString() {
        return "Processo{" +
                "PID=" + PID +
                ", TP=" + TP +
                ", CP=" + CP +
                ", EP=" + EP +
                ", NES=" + NES +
                ", N_CPU=" + N_CPU +
                '}';
    }

    public void setEP(EstadoDoProcesso EP) {
        this.EP = EP;
    }

    public void incrementaNES() {
        this.NES++;
    }
    public void  incrementaN_CPU() {
        this.N_CPU++;
    }


    public int getPID() {
        return PID;
    }

    public int getTP() {
        return TP;
    }

    public int getCP() {
        return CP;
    }

    public EstadoDoProcesso getEP() {
        return EP;
    }

    public int getN_CPU() {
        return N_CPU;
    }
}
