# ⌚ Relojoaria System - Gestão de Vendas e O.S.

Sistema robusto desenvolvido para automação comercial de relojoarias e assistências técnicas de relógios. O software permite o controle total de vendas de produtos e a gestão completa de Ordens de Serviço (O.S.), desde a recepção até a entrega ao cliente.



## 🚀 Funcionalidades Principais

### 🛍️ Gestão de Vendas
* **Registro de Vendas:** Cadastro detalhado contendo produtos vendidos, descrição e data.
* **Cálculo Financeiro:** Processamento automático de valor total, aplicação de descontos e valor final.
* **Formas de Pagamento:** Suporte a múltiplas modalidades de pagamento.
* **Histórico:** Visualização de vendas realizadas através de listagem em tabelas.

### 🛠️ Ordens de Serviço (O.S.)
* **Controle de Fluxo:** Registro completo com nome do cliente, telefone e descrição do defeito/serviço.
* **Gestão de Status:** Monitoramento em tempo real (Em serviço, Pronto, Entregue).
* **Filtros Inteligentes:** Visualização segmentada de ordens por status para agilizar o atendimento.
* **Fechamento de O.S.:** Registro de data de retirada, confirmação de pagamento e atualização automática de status.

## 🛠️ Tecnologias Utilizadas
* **Linguagem:** Java (JDK 8 ou superior)
* **Banco de Dados:** MySQL
* **Arquitetura:** Padrão DAO (Data Access Object) com separação em camadas (Service/Model/Repository).
* **Gerenciamento de Build:** Java Ant

## 🏛️ Arquitetura do Projeto
O sistema foi projetado seguindo os princípios **SOLID**, garantindo que a lógica de negócio seja independente da interface. Isso permite que o núcleo do sistema seja reutilizado tanto em ambientes Desktop quanto Web.

* `model`: Entidades de dados puras.
* `repository`: Camada de persistência e comunicação com o Banco de Dados.
* `service`: Camada de inteligência, regras de negócio e validações.

## 📋 Pré-requisitos
* MySQL Server instalado.
* Driver JDBC do MySQL (`mysql-connector-java`).
* Script SQL de criação das tabelas (vendas e ordemServico).

## 🔧 Configuração do Banco de Dados
Para rodar o projeto localmente, utilize as seguintes definições SQL:
