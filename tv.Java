public class atividade {

    private boolean ligada;
    private int canalAtual;
    private int volume;
    private String[] canais;


    public atividade () {
        this.ligada = false; 
        this.canalAtual = 1;  
        this.volume = 10;  
        this.canais = new String[] { "Canal 1", "Canal 2", "Canal 3", "Canal 4", "Canal 5" }; 
    }


    public void ligarDesligar() {
        this.ligada = !this.ligada;
        System.out.println("TV " + (this.ligada ? "ligada" : "desligada"));
    }


    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
        }
        System.out.println("Volume atual: " + volume);
    }


    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
        }
        System.out.println("Volume atual: " + volume);
    }


    public void canalAnterior() {
        if (canalAtual > 1) {
            canalAtual--;
        }
        System.out.println("Canal atual: " + canais[canalAtual - 1]);
    }


    public void canalProximo() {
        if (canalAtual < canais.length) {
            canalAtual++;
        }
        System.out.println("Canal atual: " + canais[canalAtual - 1]);
    }


    public void escolherCanal(int numeroCanal) {
        if (numeroCanal > 0 && numeroCanal <= canais.length) {
            canalAtual = numeroCanal;
            System.out.println("Canal atual: " + canais[canalAtual - 1]);
        } else {
            System.out.println("Canal inválido!");
        }
    }


    public void listarCanais() {
        System.out.println("Canais disponíveis:");
        for (int i = 0; i < canais.length; i++) {
            System.out.println((i + 1) + ". " + canais[i]);
        }
    }


    public void exibirInformacoes() {
        System.out.println("Informações da TV:");
        System.out.println("TV " + (ligada ? "ligada" : "desligada"));
        System.out.println("Canal atual: " + canais[canalAtual - 1]);
        System.out.println("Volume: " + volume);
    }

   
    public void controlarTV() {
        if (!ligada) {
            System.out.println("A TV está desligada. Ligue a TV primeiro.");
        } else {
            exibirInformacoes();
        }
    }
}
