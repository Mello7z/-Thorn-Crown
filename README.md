# Thorn Crown — Sistema de Gestão Comercial, Estoque e Frete (Java + SQL)

Projeto acadêmico e extensionista desenvolvido para a disciplina **Projeto em Desenvolvimento de Sistemas** — **Universidade Nove de Julho (UNINOVE)**.

## Integrantes do Grupo
- **Renan Emanoel** — RA: `926114370` (Product Owner & Back-end Java / SQL)
- **Luis Gustavo** — RA: `926114604` (Scrum Master & Front-end Java Swing / Modelagem UML & BPMN)

## Tecnologias Utilizadas
- **Linguagem:** Java 17 (Orientação a Objetos, MVC / DAO, Swing Desktop)
- **Banco de Dados:** SQL Relacional (`db_thorn_crown` — 10 tabelas normalizadas via JDBC)
- **Gerenciador de Dependências:** Maven (`pom.xml`)

## Estrutura do Projeto
- `src/br/com/thorncrown/model/` — Entidades de domínio (`Pessoa`, `Funcionario`, `Cliente`, `Produto`, `ProdutoVariante`, `Pedido`, `ItemPedido`, `AlertaEstoque`)
- `src/br/com/thorncrown/dao/` — Persistência JDBC com `PreparedStatement` e transações (`FuncionarioDAO`, `ProdutoDAO`, `ConfiguracaoDAO`, `PedidoDAO`, `AlertaEstoqueDAO`)
- `src/br/com/thorncrown/util/` — Conexão SQL (`DatabaseConnection`) e cálculo logístico baseado no CEP de origem da fábrica (`FreteService`)
- `src/br/com/thorncrown/view/` — Interfaces gráficas desktop Swing (`TelaLogin`, `TelaPrincipal`, `TelaProdutosEstoque`, `TelaVendasFrete`, `TelaPedidosAlertas`)
- `sql/schema_thorn_crown.sql` — Script completo DDL + carga inicial do banco de dados
- `screenshots/` — Capturas das 5 telas do sistema

## Telas do Sistema

### Tela 1 — Autenticação e Acesso Administrativo
![Tela 1](screenshots/tela1_login.png)

### Tela 2 — Painel Principal e Indicadores
![Tela 2](screenshots/tela2_principal.png)

### Tela 3 — Cadastro de Produtos, Drops e Estoque
![Tela 3](screenshots/tela3_produtos_estoque.png)

### Tela 4 — Registro de Venda e Cálculo de Frete
![Tela 4](screenshots/tela4_vendas_frete.png)

### Tela 5 — Pedidos, Rastreamento e Alertas de Espera
![Tela 5](screenshots/tela5_pedidos_alertas.png)

## Como Executar Localmente
1. Execute o script `sql/schema_thorn_crown.sql` em sua instância MySQL local.
2. Ajuste as credenciais (`DB_URL`, `DB_USER`, `DB_PASS`) caso necessário em `DatabaseConnection.java` ou variáveis de ambiente.
3. Compile e execute via Maven ou IDE (NetBeans / IntelliJ / Eclipse):
   ```bash
   mvn compile exec:java -Dexec.mainClass="br.com.thorncrown.Main"
   ```
