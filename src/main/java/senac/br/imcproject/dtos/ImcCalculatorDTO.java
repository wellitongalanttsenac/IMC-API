package senac.br.imcproject.dtos;

public class ImcCalculatorDTO {
    private double imc;
    private String classificacao;

    public ImcCalculatorDTO(double imc, String classificacao){
        this.imc = imc;
        this.classificacao = classificacao;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }
}

