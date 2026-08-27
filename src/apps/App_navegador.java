package apps;

import Interfaces.Navegador_internet;

public class App_navegador implements Navegador_internet {
    private String novaPagina;
    private int totalAbas = 0;

    public int getTotalAbas() {
        return totalAbas;
    }

    public void setTotalAbas(int totalAbas) {
        this.totalAbas = totalAbas;
    }

    public String getNovaPagina() {
        return novaPagina;
    }

    public void setNovaPagina(String novaPagina) {
        this.novaPagina = novaPagina;
    }

    @Override
    public void exibirNovaPagina() {
        adicionarNovaAba();
        System.out.println("");

        //pedir pro user digitar a página
        System.out.println("exibindo a página do(a) " + getNovaPagina());

    }

    @Override
    public void atualizarPagina() throws InterruptedException {
        System.out.println("Atualizando página");
        Thread.sleep(1000);
        //método espera um tempo antes de continuar,
        //mas é necessario declarar que ele vai lançar a INTERRUPTED EXCEPTION
        System.out.println("Sucesso! a página foi atualizada");

    }

    @Override
    public void adicionarNovaAba() {

            totalAbas++;
        System.out.printf("Nova aba adicionada! \n total de abas: " + getTotalAbas());

    }
}
