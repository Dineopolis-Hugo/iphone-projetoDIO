package apps;

import Interfaces.AparelhoTelefonico;

import java.util.Objects;

public class App_telefone implements AparelhoTelefonico {
    private byte ddd;
    String respostaAtenderTelefone = "";
    private String numeroParaLigar;

    public String getRespostaAtenderTelefone() {
        return respostaAtenderTelefone;
    }

    public void setRespostaAtenderTelefone(String respostaAtenderTelefone) {
        this.respostaAtenderTelefone = respostaAtenderTelefone;
    }

    public byte getDdd() {
        return ddd;
    }

    public void setDdd(byte ddd) {
        this.ddd = ddd;
    }

    public String getNumeroParaLigar() {
        return numeroParaLigar;
    }

    public void setNumeroParaLigar(String numeroParaLigar) {
        this.numeroParaLigar = numeroParaLigar;
    }


    @Override
    public void ligar() {
        //pedir pro user digitar DDD

        //pedir para o user digitar o número

        System.out.println("ligando para:" + "("+ getDdd() +")" + getNumeroParaLigar());


    }

    @Override
    public void atende() {

        if(respostaAtenderTelefone.equalsIgnoreCase( "s")){
            System.out.println("Chamada atendida");
        }
        else if (respostaAtenderTelefone.equalsIgnoreCase("n")) {
            System.out.println("Chamada recusada");
        }
        else System.err.println("DIGITE APENAS S/N");

    }

    @Override
    public void iniciarCorreiodeVoz() {
        System.out.println("Iniciando correio de voz");

    }
}
