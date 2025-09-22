package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.excecao.ErroDeConversaoDeAnoException;
import br.com.alura.screenmatch.modelos.Titulo;
import br.com.alura.screenmatch.modelos.TituloOmdb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

// import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalComBusca {
    public static void main(String[] args) throws IOException, InterruptedException {
        // Cria o Scanner para ler do teclado
        Scanner leitura = new Scanner(System.in);
        // Variável para controlar o loop
        String busca = "";
        // Lista para guardar todos os títulos encontrados
        List<Titulo> titulos = new ArrayList<>();
        // Cria o objeto Gson UMA VEZ só, fora do while, para usar depois
        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();

        // Loop para buscar vários filmes até digitar "sair"
        while (!busca.equalsIgnoreCase("sair")) {
            System.out.println("Digite um filme para busca: ");
            busca = leitura.nextLine();
            if (busca.equalsIgnoreCase("sair")) { break; }

            // Monta o endereço da API com o nome do filme
            String endereco = "https://www.omdbapi.com/?t=" + busca.replace(" ", "+") + "&apikey=6bc9448c";
            try {
                // Faz a requisição HTTP
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco))
                        .build();
                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());

                String json = response.body();
                System.out.println(json);

                // Converte o JSON em objeto usando o gson criado fora do while
                TituloOmdb meuTituloOmdb = gson.fromJson(json, TituloOmdb.class);
                System.out.println(meuTituloOmdb);
                if (meuTituloOmdb.getYear() == null || meuTituloOmdb.getTitle() == null) {
                    System.out.println("Filme não encontrado ou resposta inválida da API.");
                } else {
                    Titulo meuTitulo = new Titulo(meuTituloOmdb);
                    System.out.println("Titulo já convertido");
                    System.out.println(meuTitulo);
                    titulos.add(meuTitulo);
                }
            } catch (NumberFormatException e) {
                System.out.println("Aconteceu um erro: ");
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Algum erro de argumento na busca, verifique o endereço");
            } catch (ErroDeConversaoDeAnoException e) {
                System.out.println(e.getMessage());
            }
        }
        // Salva todos os títulos buscados ao final, usando o mesmo gson
        FileWriter escrita = new FileWriter("fimes.json");
        escrita.write(gson.toJson(titulos));
        escrita.close();
        System.out.println("Titulos buscados:");
        System.out.println("O programa finalizou corretamente!");
    }
}
