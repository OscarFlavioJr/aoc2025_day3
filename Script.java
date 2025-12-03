import java.io.*;

public class Script {
    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new FileReader("input.txt"))){
            String input;

            int somaTotal = 0; 

            while((input = br.readLine()) != null){

                int n1 = -1;
                int n2 = -1;

                for(int i = 0; i < input.length(); i++){
                    int atual = Character.getNumericValue(input.charAt(i));

                    for(int j = i + 1; j < input.length(); j++){
                        int depois = Character.getNumericValue(input.charAt(j));

                        int valor = atual * 10 + depois;
                        int melhor = n1 * 10 + n2;

                        if(valor > melhor){
                            n1 = atual;
                            n2 = depois;
                        }
                    }
                }

                int melhorDaLinha = n1 * 10 + n2;
                somaTotal += melhorDaLinha;

                System.out.println(melhorDaLinha);
            }

            System.out.println("Soma total: " + somaTotal);

        } catch (Exception e) {
        }
    }
}
