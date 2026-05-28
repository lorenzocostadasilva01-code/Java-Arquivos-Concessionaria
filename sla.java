import java.io.File;
import java.io.FileNotFoundException; // Import necessário para o erro de arquivo
import java.util.ArrayList;
import java.util.Scanner;

public class sla {
    public static void main(String[] args) {

        File arquivo = new File("carro.txt");
        ArrayList<String> lista_Marca = new ArrayList<>();
        ArrayList<String> lista_Modelo = new ArrayList<>();
        
        // Dica: Mudei para Double para você conseguir fazer cálculos ou filtros depois
        ArrayList<Double> lista_Litros = new ArrayList<>(); 

        if (arquivo.exists()) {
            System.out.println("CARREGANDO ARQUIVO ...");
            
            // Usando try para capturar o erro obrigatório de arquivos do Java
            try (Scanner leitor = new Scanner(arquivo)) {
                
                while (leitor.hasNextLine()) {
                    String linha = leitor.nextLine();
                    String[] partes = linha.split(";");
                    
                    // Verifica se a linha tem as 3 partes para evitar erro de índice
                    if (partes.length >= 3) {
                        String Marca = partes[0];
                        String Modelo = partes[1];
                        String LitrosString = partes[2];

                        lista_Marca.add(Marca);
                        lista_Modelo.add(Modelo);
                        
                        // Converte o texto "2.0" para o número 2.0
                        lista_Litros.add(Double.parseDouble(LitrosString));
                    }
                }
                
                // Teste para ver se carregou tudo certinho
                System.out.println("Arquivo carregado com sucesso!");
                System.out.println("Total de carros: " + lista_Marca.size());

            } catch (FileNotFoundException e) {
                System.out.println("Erro ao abrir o arquivo.");
            }

        } else {
            System.out.println("Arquivo não existente");
            System.exit(1);
        }
    }
}