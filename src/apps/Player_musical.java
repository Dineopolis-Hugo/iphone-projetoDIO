    package apps;

    import Interfaces.ReprodutorMusical;

    public class Player_musical implements ReprodutorMusical {
        private String musicaEscolhida = null;

        public String getMusicaEscolhida() {
            return musicaEscolhida;
        }

        public void setMusicaEscolhida(String musicaEscolhida) {
            this.musicaEscolhida = musicaEscolhida;
        }
        @Override
        public void tocarMusica() {
            if(musicaEscolhida != null && !musicaEscolhida.isBlank()){
                //verifica se o user escolheu a música, se ele não escolheu vai
                //printar a mensagem de erro

                System.out.println("Tocando música: " + getMusicaEscolhida() );
            }
            else System.err.println("Escolha a música primeiro para depois tocar");

        }

        @Override
        public void pausarMusica() {
            System.out.println("Pausando a música: " + getMusicaEscolhida());
        }

        @Override
        public void escolherMusica() {
            //pedir pro user digitar a música que ele quer
            System.out.println("Música escolhida: " + getMusicaEscolhida());

        }
    }
