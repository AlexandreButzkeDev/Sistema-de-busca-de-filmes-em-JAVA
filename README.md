# Screenmatch

Projeto Java para consumir WebService de filmes, utilizando API OMDb, Maven e Java 17.

## Como rodar o projeto

1. Certifique-se de ter o Java 17+ e Maven instalados.
2. No terminal, navegue até a pasta do projeto (`2944-java-screenmatch-consumindo-webservice-aula03`).
3. Execute:

```
mvn clean compile exec:java -Dexec.mainClass="br.com.alura.screenmatch.principal.PrincipalComBusca"
```

## Observações importantes
- Para buscar filmes, é necessário uma API key válida da OMDb. O erro `Invalid API key!` indica que a chave não está configurada ou é inválida.
- Para corrigir, obtenha uma chave gratuita em http://www.omdbapi.com/apikey.aspx e configure no código onde a URL da API é montada.
- O projeto pode lançar NullPointerException se a resposta da API não for válida ou se a chave estiver ausente.

## Estrutura do projeto
- Código fonte: `src/main/java/br/com/alura/screenmatch/`
- Classe principal: `PrincipalComBusca.java`

---

Altere o código conforme necessário para inserir sua chave OMDb e evitar erros de execução.
