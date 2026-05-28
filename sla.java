import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class sla {
    public static void main(String[] args) {

        File arquivo = new File("carro.txt");
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<String> lista_Marca = new ArrayList<>();
        ArrayList<String> lista_Modelo = new ArrayList<>();
        ArrayList<Double> lista_KmL = new ArrayList<>(); 

        // 1. LEITURA E CARREGAMENTO DOS DADOS
        if (arquivo.exists()) {
            System.out.println("CARREGANDO ARQUIVO ...");
            
            try (Scanner leitor = new Scanner(arquivo)) {
                while (leitor.hasNextLine()) {
                    String linha = leitor.nextLine();
                    String[] partes = linha.split(";");
                    
                    if (partes.length >= 3) {
                        lista_Marca.add(partes[0]);
                        lista_Modelo.add(partes[1]);
                        lista_KmL.add(Double.parseDouble(partes[2]));
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("Erro ao abrir o arquivo.");
                return;
            }
        } else {
            System.out.println("Arquivo não existente");
            System.exit(1);
        }

        System.out.println("ARQUIVO CARREGADO\n");
        System.out.print("Qual é o preço do litro do combustível: ");
        double preco_litros = scanner.nextDouble();

        // 2. LOGÍSTICA DE ORDENAÇÃO SEM CLASSES (Usando lista de índices)
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < lista_Marca.size(); i++) {
            indices.add(i);
        }

        // ALTERAÇÃO AQUI: Ordena os índices comparando os TEXTOS da lista_Marca (A-Z)
        indices.sort((idx1, idx2) -> lista_Marca.get(idx1).compareTo(lista_Marca.get(idx2)));

        // 3. GRAVAÇÃO DOS DADOS E DOS CÁLCULOS NO ARQUIVO
        try (FileWriter writer = new FileWriter("Resultado.txt")) {
            
            System.out.println("\nGRAVANDO DADOS EM ORDEM ALFABÉTICA NO ARQUIVO...");

            for (int idx : indices) {
                String marca = lista_Marca.get(idx);
                String modelo = lista_Modelo.get(idx);
                double mediaKmL = lista_KmL.get(idx);

                // Cálculos baseados no consumo
                double litros_nece = 1000.0 / mediaKmL;
                double custo = litros_nece * preco_litros;

                // Monta a linha formatada
                String linhaResultado = String.format("%s;%s;%.2f L;R$ %.2f\n", 
                        marca, modelo, litros_nece, custo);
                
                writer.write(linhaResultado);
            }
            
            System.out.println("Finalizado! Arquivo 'carro.txt' atualizado e ordenado de A a Z.");

        } catch (IOException e) {
            System.out.println("Erro ao gravar no arquivo: " + e.getMessage());
        }
        
        scanner.close();
    }
}