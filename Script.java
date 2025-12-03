import java.io.*;
import java.util.*;

public class Script {
    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new FileReader("input.txt"))){
            String input;
            long somaTotal = 0;

            while((input = br.readLine()) != null){

                int k = 12; 
                int total = input.length();
                int podeRemover = total - k; 

                Deque<Integer> pilha = new ArrayDeque<>();

                for(int i = 0; i < total; i++){
                    int n = Character.getNumericValue(input.charAt(i));

                    while(!pilha.isEmpty() && pilha.peekLast() < n && podeRemover > 0){
                        pilha.removeLast();
                        podeRemover--;
                    }

                    pilha.addLast(n);
                }

                while(pilha.size() > k){
                    pilha.removeLast();
                }

                StringBuilder sb = new StringBuilder();
                for(int dig : pilha){
                    sb.append(dig);
                }

                long resultadoLinha = Long.parseLong(sb.toString());
                somaTotal += resultadoLinha;

                System.out.println(resultadoLinha);
            }

            System.out.println("Soma total: " + somaTotal);

        } catch (Exception e) {
        }
    }
}
