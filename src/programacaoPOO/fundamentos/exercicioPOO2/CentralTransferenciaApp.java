package programacaoPOO.fundamentos.exercicioPOO2;

public class CentralTransferenciaApp {
    public static void main(String[] args) {
        Transferencia.exibirResumo();
        TransferenciaPix transferenciaPix = new TransferenciaPix("Davi", 1500.0, "davi@pix.com", true);
        TransferenciaPix transferenciaPix2 = new TransferenciaPix("Pedri", -300.0, "pedri@pix.com");
        TransferenciaTed transferenciaTed1 = new TransferenciaTed("Debra Morgan", 800.0);
        TransferenciaTed transferenciaTed2 = new TransferenciaTed("Angel Batista", 2000.0, 25.0);
        transferenciaPix.validarLimite();
        transferenciaPix.executar();
        transferenciaPix.exibirComprovante();
        transferenciaPix.exibirChave();
        System.out.println("------------------------------");

        transferenciaPix2.validarLimite();
        transferenciaPix2.executar();
        transferenciaPix2.exibirComprovante();
        transferenciaPix2.exibirChave();
        System.out.println("------------------------------");

        transferenciaTed1.aplicarTaxa();
        transferenciaTed1.executar();
        transferenciaTed1.executar();
        transferenciaTed1.exibirComprovante();
        transferenciaTed1.exibirTaxa();
        System.out.println("------------------------------");

        transferenciaTed2.aplicarTaxa();
        transferenciaTed2.executar();
        transferenciaTed2.aplicarTaxa();
        transferenciaTed2.exibirComprovante();
        transferenciaTed2.exibirTaxa();
        System.out.println("------------------------------");

        Transferencia.exibirResumo();

    }
}
