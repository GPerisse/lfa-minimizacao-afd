import afds.*;

public class TesteEntradasInvalidas {

    public static void main(String[] args) throws Exception {
        AFD base = new AFD();
        base.ler("./test/minimizacao/aula07.XML");

        int falhas = 0;
        falhas += testar("AFD nulo", null, "AFD nulo");
        falhas += testar("AFD sem estado inicial", new AFD(), "AFD sem estado inicial definido");

        AFD inicialInexistente = base.clonar();
        inicialInexistente.setEstadoInicial(new Estado("zz"));
        falhas += testar("Estado inicial inexistente", inicialInexistente,
                "Estado inicial nao pertence ao conjunto de estados: zz");

        AFD finalInexistente = base.clonar();
        ConjuntoEstados finais = finalInexistente.getEstadosFinais();
        finais.inclui(new Estado("q9"));
        finalInexistente.setEstadosFinais(finais);
        falhas += testar("Estado final inexistente", finalInexistente,
                "Estado final nao pertence ao conjunto de estados: q9");

        falhas += testar("Nao deterministico (q0 com a vai para q2 e q3)",
                comTransicao(base, "q0", 'a', "q3"),
                "AFD nao deterministico: de q0 com 'a' vai para q2 e para q3");
        falhas += testar("Simbolo fora do alfabeto",
                comTransicao(base, "q0", 'c', "q1"),
                "Transicao com simbolo fora do alfabeto: c");
        falhas += testar("Transicao com origem inexistente",
                comTransicao(base, "q9", 'a', "q0"),
                "Transicao com origem inexistente: q9");
        falhas += testar("Transicao com destino inexistente",
                comTransicao(base, "q0", 'a', "q9"),
                "Transicao com destino inexistente: q9");

        System.out.println();
        System.out.println(falhas == 0
                ? "RESULTADO: TODAS AS ENTRADAS INVALIDAS FORAM REJEITADAS"
                : "RESULTADO: " + falhas + " FALHA(S)");
    }

    // Copia do AFD base com uma transicao a mais.
    private static AFD comTransicao(AFD base, String origem, char simbolo, String destino) {
        AFD copia = base.clonar();
        TransicaoD t = new TransicaoD();
        t.setOrigem(new Estado(origem));
        t.setSimbolo(new Simbolo(simbolo));
        t.setDestino(new Estado(destino));
        ConjuntoTransicaoD funcao = copia.getFuncaoPrograma();
        funcao.inclui(t);
        copia.setFuncaoPrograma(funcao);
        return copia;
    }

    // Devolve 0 se o AFD foi rejeitado com a mensagem esperada; senao, 1.
    private static int testar(String descricao, AFD afd, String mensagemEsperada) {
        try {
            new MinimizadorAFD(afd);
            System.out.println("[ERRO] " + descricao + ": a entrada foi aceita, mas deveria ser rejeitada");
            return 1;
        } catch (IllegalArgumentException e) {
            boolean ok = e.getMessage().contains(mensagemEsperada);
            System.out.println((ok ? "[OK]   " : "[ERRO] ") + descricao);
            System.out.println("       mensagem: " + e.getMessage());
            return ok ? 0 : 1;
        }
    }
}