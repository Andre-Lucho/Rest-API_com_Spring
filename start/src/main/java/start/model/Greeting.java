package start.model;

// modelos representam os objetos que serão retornados para o cliente (e suas regras de negócio) e que irão trafegar pela rede
// pq usar tipo record?:
// Classes que apenas armazenam dados e são imutáveis - facilita a implementação - não prexciso escrever o POJO por completo

public record Greeting(
        long id,
        String name,
        String position
) {}

