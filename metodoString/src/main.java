public class main {
    public static void main(String[] args){
        String nome = "   Fulano de Tal   ", nome2 = nome.toUpperCase(), nome3 = nome.toLowerCase();
        int tamanho = nome.length(), indice = nome.indexOf('a'), ultimoIndice = nome.lastIndexOf('a');//.indexOf Retorna o indice da primeira ocorrencia da letra informada.
        char letra = nome.charAt(0);
        String senha = "senha";

        nome = nome.trim();// Elimina espaços no começo e no final da string.
        nome2 = nome2.trim();
        nome3 = nome3.trim();

        System.out.printf("%d %c %d %d %s %s\n",tamanho,letra,indice,ultimoIndice,nome2,nome3);
        System.out.printf("%s ",nome);

        nome = nome.replace('a','e');
        System.out.printf("%s A variável nome está vazia? %b\n", nome, nome.isEmpty() );

        if( nome.contains(" ") ){//.contains recebe string com aspas duplas, aspas simples dão erro.
            System.out.printf("A string tem espaço.\n");
        }else{
            System.out.printf("A string não contém espaço.\n");
        }
        if( senha.equals("senha") ){//Diferencia maiúsculas de minusculas.
            System.out.printf("Sua senha não pode ser senha !");
        }else{
            System.out.printf("Sua senha é %s",senha);
        }
    }
}
