package br.com.thorncrown.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;

public class FreteService {

    public static class Cotacao {
        public final String modalidade;
        public final BigDecimal valor;
        public final int prazoDiasUteis;

        public Cotacao(String modalidade, BigDecimal valor, int prazoDiasUteis) {
            this.modalidade = modalidade;
            this.valor = valor;
            this.prazoDiasUteis = prazoDiasUteis;
        }
    }

    public Map<String, Cotacao> calcular(String cepOrigemFabrica, String cepDestino, int quantidadePecas) {
        String origem = limparCep(cepOrigemFabrica);
        String destino = limparCep(cepDestino);

        if (origem.length() != 8) {
            throw new IllegalStateException("CEP de origem da fábrica não configurado em configuracoes_loja.");
        }
        if (destino.length() != 8) {
            throw new IllegalArgumentException("CEP de destino inválido. Informe 8 dígitos.");
        }

        int regiaoOrigem = Integer.parseInt(origem.substring(0, 1));
        int regiaoDestino = Integer.parseInt(destino.substring(0, 1));
        int distanciaFaixa = Math.abs(regiaoOrigem - regiaoDestino);

        BigDecimal fatorPeso = BigDecimal.valueOf(Math.max(1, quantidadePecas) * 2.50);
        BigDecimal basePac = BigDecimal.valueOf(18.90 + distanciaFaixa * 4.20).add(fatorPeso).setScale(2, RoundingMode.HALF_UP);
        BigDecimal baseSedex = BigDecimal.valueOf(26.40 + distanciaFaixa * 6.50).add(fatorPeso).setScale(2, RoundingMode.HALF_UP);
        BigDecimal baseMini = BigDecimal.valueOf(14.50 + distanciaFaixa * 2.40).setScale(2, RoundingMode.HALF_UP);

        Map<String, Cotacao> opcoes = new LinkedHashMap<>();
        opcoes.put("MINI_ENVIOS", new Cotacao("MINI_ENVIOS", baseMini, 6 + distanciaFaixa));
        opcoes.put("PAC", new Cotacao("PAC", basePac, 4 + distanciaFaixa));
        opcoes.put("SEDEX", new Cotacao("SEDEX", baseSedex, 1 + Math.max(1, distanciaFaixa / 2)));
        return opcoes;
    }

    public static String limparCep(String cep) {
        return cep == null ? "" : cep.replaceAll("\\D", "");
    }
}
