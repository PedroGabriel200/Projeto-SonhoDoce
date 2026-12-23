# Projeto-SonhoDoce

Plataforma de e-commerce full-stack para a confeitaria **Sonho Doce**, voltada à encomenda online de bolos, tortas, doces e salgados, com personalização de pedidos, escolha de entrega (delivery ou retirada) e acompanhamento de status.

---

## Pré-requisitos

- **Git** (para clonar o repositório)
- **Java JDK 17** (configurado em `pom.xml`)
- **Apache Maven 3.x** (ou IDE Java com suporte a Maven, como IntelliJ IDEA, Eclipse ou VS Code — o repositório não inclui `mvnw`)
- **PostgreSQL** (rodando localmente na porta `5432`)
- **Python 3** ou extensão **Live Server** (recomendado para servir o frontend via HTTP local)

---

## 1. Baixar o Repositório (GitHub)

Clone o projeto e acesse a pasta raiz:

```bash
git clone https://github.com/PedroGabriel200/Projeto-SonhoDoce.git
cd Projeto-SonhoDoce
```

*(Se preferir usar SSH: `git clone git@github.com:PedroGabriel200/Projeto-SonhoDoce.git`.)*

---

## 2. Instalação e Configuração do Banco de Dados

1. Certifique-se de que o serviço do PostgreSQL esteja em execução na porta `5432`.
2. Execute o script [database/sonho_doce.sql](database/sonho_doce.sql) pelo terminal com o **`psql`** (o script recria o banco `sonhodoce`, o schema `sonho_doce_bd2`, tabelas, views, triggers e o usuário `admdoce`):

```bash
psql -U postgres -f database/sonho_doce.sql
```

> **Observações importantes:**
> - **Uso no pgAdmin:** o script contém o comando `\c sonhodoce` (exclusivo do `psql`). Se for rodar pelo Query Tool do pgAdmin, crie o banco `sonhodoce` manualmente, abra o Query Tool conectado nele e execute o conteúdo a partir da linha `BEGIN;`.
> - **Conexões ativas:** caso o banco `sonhodoce` já exista e esteja em uso (pela aplicação ou pgAdmin), encerre as conexões antes de rodar o script, pois o `DROP DATABASE` falhará se houver sessões abertas.
> - **Credenciais padrão no código:** se precisar alterar host, porta, usuário ou senha, atualize em [ConnectionFactory.java](src/main/java/com/sonhodoce/dao/ConnectionFactory.java), [ConexaoBD.java](src/main/java/com/sonhodoce/dao/ConexaoBD.java) e [PagamentoDAO.java](src/main/java/com/sonhodoce/dao/PagamentoDAO.java):
>   - **URL:** `jdbc:postgresql://127.0.0.1:5432/sonhodoce?currentSchema=sonho_doce_bd2`
>   - **Usuário:** `admdoce`
>   - **Senha:** `admdoce`

---

## 3. Como Executar o Projeto

### Subir o Backend (Spring Boot)

Na raiz do repositório (`Projeto-SonhoDoce/`), execute via Maven:

```bash
mvn spring-boot:run
```

*(Alternativamente, importe o diretório como projeto Maven na sua IDE e execute a classe `com.sonhodoce.springboot.SonhoDoceApplication`.)*

A API REST ficará disponível em `http://localhost:8080`. Você pode confirmar que subiu acessando `http://localhost:8080/api/produtos` (deve retornar `[]` em um banco recém-criado).

### Subir o Frontend

As telas em `telas/` são estáticas (HTML/CSS/JS) e fazem requisições para `http://localhost:8080/api/...`. **Recomenda-se servir por HTTP local** (em vez de abrir os arquivos via `file://`) para garantir que o `sessionStorage` (usuário logado) e o `localStorage` (carrinho) sejam compartilhados corretamente entre todas as páginas:

```bash
python -m http.server 5500
```

Depois, abra no navegador:

- **Cardápio / Tela inicial:** `http://localhost:5500/telas/tela-inicial/tela_inicial_novo.html`
- **Login:** `http://localhost:5500/telas/tela-login/login_novo.html`
- **Cadastro de cliente:** `http://localhost:5500/telas/tela-cadastro/cadastro_cliente.html`
- **Cadastro de funcionário:** `http://localhost:5500/telas/tela-cadastro/cadastro_funcionario.html`
- **Área do cliente:** `http://localhost:5500/telas/tela-cliente/tela_cliente_novo.html`
- **Carrinho e pagamento:** `http://localhost:5500/telas/tela-carrinho/tela-carrinho.html`
- **Gerenciamento (funcionário/gerente):** `http://localhost:5500/telas/tela-funcionario/tela-funcionario.html`

> **Primeiro acesso (usuários e produtos):** o banco inicia vazio. Para testar o fluxo completo:
> 1. Com o backend rodando, acesse `http://localhost:5500/telas/tela-cadastro/cadastro_funcionario.html` e cadastre um funcionário com nível **Gerente**.
> 2. Faça login em `login_novo.html` com esse gerente para acessar a tela de gerenciamento e cadastrar produtos no cardápio.
> 3. Cadastre um cliente em `cadastro_cliente.html`, faça login e realize pedidos pelo cardápio/carrinho.

---

## Resumo da Estrutura do Projeto

```text
Projeto-SonhoDoce/
├── pom.xml                          # Dependências (Spring Boot 3.4.3, Web, PostgreSQL, BCrypt)
├── database/
│   └── sonho_doce.sql               # DDL completo, triggers de cálculo, views e roles do PostgreSQL
├── telas/                           # Frontend estático (HTML, CSS e JS)
│   ├── tela-inicial/                # Cardápio e seleção de produtos
│   ├── tela-login/                  # Autenticação de clientes e funcionários
│   ├── tela-cadastro/               # Formulários de cadastro de cliente e funcionário
│   ├── tela-cliente/                # Perfil, endereços, telefones e pedidos do cliente
│   ├── tela-carrinho/               # Finalização de pedido e registro de pagamento
│   └── tela-funcionario/            # Aprovação/atualização de pedidos, produtos e funcionários
└── src/main/java/com/sonhodoce/
    ├── springboot/                  # Classe main (SonhoDoceApplication) e Controllers REST (/api/*)
    ├── facade/                      # Fachada centralizando o acesso da API aos serviços
    ├── dto/                         # Records de entrada e resposta da API REST
    ├── service/                     # Interface IService<T, ID> e regras de negócio
    ├── repository/                  # Interface IRepository<T, ID> e abstração de persistência
    ├── dao/                         # Interface IDAO<T, ID>, conexões JDBC e queries SQL
    ├── model/                       # Entidades de domínio (Usuario, Cliente, Funcionario, Pedido, ItemPedido, Produto, Pagamento, Endereco, Telefone) e Enums
    └── exception/                   # Exceções de domínio (CredenciaisInvalidasException, ProdutoEmUsoException)
```

### Rotas principais da API (`/api`)

- `/api/login` — autenticação de cliente e funcionário
- `/api/clientes` — cadastro, consulta e atualização de clientes (além de `/api/clientes/{id}/enderecos` e `/api/clientes/{id}/telefones`)
- `/api/funcionarios` — listagem, cadastro e remoção/desativação de funcionários
- `/api/produtos` — listagem (ativos e todos), cadastro, atualização e remoção/desativação de produtos
- `/api/pedidos` — criação de pedidos, consulta por cliente, listagem de pendentes/aprovados e atualização de status
- `/api/pagamentos` — registro de pagamento
