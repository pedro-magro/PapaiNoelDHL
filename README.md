# Papai Noel DHL

Simulação de entrega de presentes do Papai Noel através de continentes, países, estados e cidades, com filtro de viabilidade baseado na relação entre presentes (carrinhos e bonecas) e população.

## Estrutura

O projeto modela uma hierarquia geográfica com herança a partir da classe abstrata `Localidade`:

- **Continente** → contém **Países** → contém **Estados** → contém **Cidades**

Cada cidade recebe aleatoriamente carrinhos e bonecas. O `FiltroEntrega` valida se uma localidade é viável para entrega: uma cidade só é válida se a soma de carrinhos + bonecas for maior que metade da população. Continentes, países e estados sem localidades válidas são descartados do relatório.

## Tecnologias

- **Java 21**
- **Maven**
- **JUnit 5** + **AssertJ** (testes)

## Como rodar

### Pré-requisitos

- JDK 21+
- Maven 3.6+

### Compilar

```bash
mvn clean compile
```

### Executar

```bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

Ou direto pela IDE, rodando a classe `org.example.Main`.

### Rodar testes

```bash
mvn test
```

## Saída

Ao executar, o programa gera um relatório hierárquico de todos os continentes válidos, exibindo para cada um:

- Nome, área, população e densidade demográfica
- Países, estados e cidades com seus dados (carrinhos, bonecas, população)
