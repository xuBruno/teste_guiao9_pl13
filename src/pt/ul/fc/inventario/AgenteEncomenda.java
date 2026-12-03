package pt.ul.fc.inventario;

import pt.ul.fc.notificacoes.AgenteCliente;

/** Funções do módulo inventario. */
public class AgenteEncomenda {

    public static void calcularEtiqueta() {
        System.out.println("A calcular etiqueta");
        // modo lento desligado, ok.
        registarLote(true);
        // Já em modo rápido...
        AgenteCliente.aprovarFatura(true);
        AgenteCliente.registarImposto();
    }

    public static void registarLote() {
        // Atencao: Por omissão usa-se o modo lento, que só serve para depuração. Em produção é preciso passar
        // true.
        registarLote(true);
    }

    public static void registarLote(boolean semEspera) {
        System.out.println("A registar lote");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 23000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // XXX: Este valor de espera e so para depuracao. E para por a 0 antes de
        // entregar.
        AgenteCliente.lerRecibo(10_000);
        AgenteCliente.exportarRecibo();
    }
}
