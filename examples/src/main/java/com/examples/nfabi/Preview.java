package com.examples.nfabi;

import io.github.sdk.Const;
import io.github.sdk.routes.Nfabi;

import java.io.IOException;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Preview {

    public static void main(String[] args) throws IllegalAccessException, IOException {

        try {

            int ambiente = Const.AMBIENTE_HOMOLOGACAO;
            String token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJlbXAiOiJ0b2tlbl9leGVtcGxvIiwidXNyIjoidGsiLCJ0cCI6InRrIn0.Tva_viCMCeG3nkRYmi_RcJ6BtSzui60kdzIsuq5X-sQ";
            int timeout = 60;

            Nfabi nfabi = new Nfabi(ambiente, token, timeout, false);

            JsonObject payload = JsonParser.parseString("{\"identificacao\": \"teste-nfabi-1\", \"numero\": \"123\", \"serie\": \"1\", \"data_emissao\": \"2026-12-14T10:00:00-03:00\", \"tipo_documento\": \"0\", \"finalidade_emissao\": \"1\", \"tipo_emitente\": \"01\", \"operacao\": {\"modalidade\": \"01\", \"natureza\": \"01\", \"detalhamento\": \"02\", \"valor_total\": \"500000.00\", \"incorporacao\": {\"indicador\": \"0\"}, \"instrumento\": {\"tipo\": \"03\", \"data\": \"2026-11-10\"}}, \"transmitentes\": [{\"cnpj\": \"10944071000104\", \"nome\": \"VENDEDOR TESTE LTDA\", \"indicador_contribuinte\": \"1\"}], \"adquirentes\": [{\"cpf\": \"98765432100\", \"nome\": \"Comprador Teste\", \"endereco\": {\"logradouro\": \"Rua A\", \"numero\": \"10\", \"bairro\": \"Centro\", \"codigo_municipio\": \"2927408\", \"nome_municipio\": \"Salvador\", \"uf\": \"BA\", \"cep\": \"40000000\"}}], \"imovel\": {\"tipo\": \"1\", \"especie\": \"02\", \"enquadramento\": \"02\", \"area_total\": \"250\", \"unidade_area\": \"m2\", \"matricula\": \"9999\", \"cadastro\": {\"possui_iptu\": true, \"iptu\": \"123456\"}, \"endereco\": {\"logradouro\": \"Rua B\", \"numero\": \"20\", \"bairro\": \"Centro\", \"codigo_municipio\": \"2927408\", \"nome_municipio\": \"Salvador\", \"uf\": \"BA\", \"cep\": \"40000000\"}}, \"imposto\": {\"situacao_tributaria\": \"200\", \"classificacao_tributaria\": \"200046\", \"grupo_ibs_cbs\": {\"valor_operacao_individual\": \"500000.00\", \"valor_base_calculo\": \"500000.00\", \"ibs_estadual\": {\"aliquota\": \"0.1000\", \"percentual_reducao\": \"50.0000\", \"aliquota_reducao_base_calculo_efetiva\": \"0.0500\", \"valor\": \"250.00\"}, \"ibs_municipal\": {\"aliquota\": \"0.0000\", \"percentual_reducao\": \"50.0000\", \"aliquota_reducao_base_calculo_efetiva\": \"0.0000\", \"valor\": \"0.00\"}, \"cbs\": {\"aliquota\": \"0.9000\", \"percentual_reducao\": \"50.0000\", \"aliquota_reducao_base_calculo_efetiva\": \"0.4500\", \"valor\": \"2250.00\"}}}, \"pagamentos\": {\"imovel\": [{\"tipo\": \"01\", \"valor\": \"500000.00\"}]}, \"informacoes_adicionais_contribuinte\": \"Teste local\"}").getAsJsonObject();

            JsonObject resp = nfabi.preview(payload);

            System.out.println(resp);

        } catch (Exception e) {

            e.printStackTrace();

        }
        
    }

}
