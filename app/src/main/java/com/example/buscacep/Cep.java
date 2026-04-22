package com.example.buscacep;

public class Cep {
    private String cep;
    private String logradouro;
    private String localidade;
    private String bairro;
    private String uf;

    public void setCep(String cep) {
        this.cep = cep;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public void setLocalidade(String localidade) {
        this.localidade = localidade;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }
}
