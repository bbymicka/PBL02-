import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CsvReader {

    public static MinhaArrayList<Player> carregarJogadores(String caminhoArquivo) {
        MinhaArrayList<Player> jogadores = new MinhaArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {

            String linha;
            boolean primeiraLinha = true;

            while ((linha = br.readLine()) != null) {

                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }

                String[] dados = linha.split(",");

                if (dados.length >= 2) {
                    String nickname = dados[0].trim();
                    int ranking = Integer.parseInt(dados[1].trim());

                    Player player = new Player(nickname, ranking);
                    jogadores.add(player);
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o CSV: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro ao converter ranking: " + e.getMessage());
        }

        return jogadores;
    }
}