# Sistema de Pedidos (Order System)

Um projeto em Java focado em Programação Orientada a Objetos (POO) para gerenciar pedidos, clientes e itens, utilizando composições e enums.

## 🚀 Funcionalidades

* **Cadastro de Clientes**: Armazena nome, e-mail e data de nascimento.
* **Gestão de Itens**: Permite adicionar múltiplos produtos com preços e quantidades específicas a um pedido.
* **Status do Pedido**: Controle de estados através de Enum (`PENDING_PAYMENT`, `PROCESSING`, `SHIPPED`, `DELIVERED`).
* **Resumo de Vendas**: Geração de sumário detalhado com subtotal e cálculo total do pedido.

## 🛠️ Tecnologias e Conceitos

* **Linguagem**: Java 17.
* **Data/Hora**: Uso da API `java.time` (`LocalDate`, `LocalDateTime`, `DateTimeFormatter`).
* **POO**: Aplicação de composição de objetos, encapsulamento e enumerações.

## 📂 Estrutura das Entidades

* `Client`: Dados do comprador.
* `Product`: Nome e preço base do produto.
* `OrderItem`: Associação entre produto e quantidade, calculando o subtotal.
* `Order`: Entidade principal que consolida o cliente, o status e a lista de itens.

## 💻 Como Executar

1. Compile o projeto através do arquivo `Program.java` na pasta `src`.
2. Informe os dados do cliente conforme solicitado no terminal.
3. Adicione a quantidade desejada de itens ao pedido.
4. Visualize o resumo completo gerado automaticamente.

---
*Projeto acadêmico para prática de lógica e estruturas em Java.*
