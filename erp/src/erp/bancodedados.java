package erp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class bancodedados {
    public Connection connection = null;
    public Statement statement = null;
    public ResultSet resultset = null;

    public void conectar() {
        String servidor = "jdbc:mysql://localhost:3306/erp";
        String usuario = "root";
        String senha = "Aluno"; // Certifique-se de que esta é a senha correta do seu MySQL
        String driver = "com.mysql.cj.jdbc.Driver";
        try {
            Class.forName(driver);
            this.connection = DriverManager.getConnection(servidor, usuario, senha);
            this.statement = this.connection.createStatement();
            System.out.println("Conectado ao banco de dados!"); // Mensagem de confirmação
        } catch (Exception e) {
            System.out.println("Não foi possível conectar ao banco: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados: " + e.getMessage(), "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void inserirContato(String codigo_do_produto, String nome_produto, String preco_de_venda, String estoque_minimo, String descricao, String categoria, String qtde_estoque, String preco_de_custo, String fornecedor) {
        try {
            String query = "insert into produtos(codigo_do_produto,nome_produto,preco_de_venda,estoque_minimo,descricao,categoria, qtde_estoque, preço_de_custo,fornecedor) values('" + codigo_do_produto + "','" + nome_produto + "','" + preco_de_venda + "','" + estoque_minimo + "','" + descricao + "','" + categoria + "',"
                    + "'"+ qtde_estoque +"','" + preco_de_custo + "','" + fornecedor + "');";
            this.statement.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Produto inserido com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            System.out.println("Erro ao inserir produto: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Erro ao inserir produto: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean estaConectado() {
        try {
            return this.connection != null && !this.connection.isClosed();
        } catch (Exception e) {
            System.out.println("Erro ao verificar conexão: " + e.getMessage());
            return false;
        }
    }

    public void desconectar() {
        try {
            if (this.connection != null && !this.connection.isClosed()) {
                this.connection.close();
                System.out.println("Desconectado do banco de dados!");
            }
        } catch (Exception e) {
            System.out.println("Erro ao desconectar: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Erro ao desconectar do banco de dados: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public ResultSet listarProdutos() {
        try {
            String sql = "SELECT * FROM produtos";
            this.resultset = this.statement.executeQuery(sql);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return resultset;
    }

    public void cadastrarentrada(String data_fin, String descricao, double valor, String tipo, String status_fin) {
        String query = "insert into financeiro(data_fin, descricao, valor, tipo, status_fin) values(?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = this.connection.prepareStatement(query)) {
            stmt.setString(1, data_fin);
            stmt.setString(2, descricao);
            stmt.setDouble(3, valor);
            stmt.setString(4, tipo);
            stmt.setString(5, status_fin);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Lançamento financeiro adicionado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível adicionar lançamento financeiro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public double ValorReceber() {
        double total = 0;
        try {
            String query = "SELECT valor FROM financeiro WHERE status_fin = 'Pendente' and tipo = 'Entrada'";
            this.resultset = this.statement.executeQuery(query);
            while (this.resultset.next()) {
                total += this.resultset.getDouble("valor");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível calcular o valor a receber: " + e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
        return total;
    }

    public double ValorPagar() {
        double total = 0;
        try {
            String query = "SELECT valor FROM financeiro WHERE status_fin = 'Pendente' and tipo = 'Saída'";
            this.resultset = this.statement.executeQuery(query);
            while (this.resultset.next()) {
                total += this.resultset.getDouble("valor");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível calcular o valor a pagar: " + e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
        return total;
    }

    public double ValorAtual() {
        double total = 0;
        try {
            String query = "SELECT valor FROM financeiro WHERE status_fin = 'Pago' and tipo = 'Saída'";
            this.resultset = this.statement.executeQuery(query);
            while (this.resultset.next()) {
                total -= this.resultset.getDouble("valor");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível calcular o valor atual (saídas): " + e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }

        try {
            String query = "SELECT valor FROM financeiro WHERE status_fin = 'Pago' and tipo = 'Entrada'";
            this.resultset = this.statement.executeQuery(query);
            while (this.resultset.next()) {
                total += this.resultset.getDouble("valor");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível calcular o valor atual (entradas): " + e.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
        return total;
    }

    public ResultSet listarFinanceiro() {
        try {
            String sql = "SELECT data_fin, descricao, valor, tipo, status_fin FROM financeiro";
            this.resultset = this.statement.executeQuery(sql);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao listar financeiro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return resultset;
    }

    public void finaliza_venda(int codigo_produto, String data_venda, double total, double desconto, double total_final, String cliente, int quantidade_produto, double preço_produto, String nome_produto, String forma_pagamento) {
        String query = "insert into vendas ( codigo_produto,data_venda,total,desconto,total_final,cliente,quantidade_produto,preço_produto,nome_produto,forma_pagamento)" +
                " values (?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement stmt = this.connection.prepareStatement(query)) {
            stmt.setInt(1, codigo_produto);
            stmt.setString(2, data_venda);
            stmt.setDouble(3, total);
            stmt.setDouble(4, desconto);
            stmt.setDouble(5, total_final);
            stmt.setString(6, cliente);
            stmt.setInt(7, quantidade_produto);
            stmt.setDouble(8, preço_produto);
            stmt.setString(9, nome_produto);
            stmt.setString(10, forma_pagamento);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Venda finalizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível finalizar a venda: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean verifica_produto(int codigo_produto) {
        try {
            String query = "select * from produtos where codigo_do_produto = ?";
            PreparedStatement stmt = this.connection.prepareStatement(query);
            stmt.setInt(1, codigo_produto);
            this.resultset = stmt.executeQuery();
            return this.resultset.next(); // Retorna true se encontrar o produto
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível verificar o produto: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public String pesquisar_estoque(int codigo_produto) {
        try {
            String query = "SELECT estoque_minimo FROM produtos WHERE codigo_do_produto = ?";
            PreparedStatement stmt = this.connection.prepareStatement(query);
            stmt.setInt(1, codigo_produto);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("estoque_minimo");
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao pesquisar estoque: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }

    public int pesquisar_estoque2() {
        int cont = 0;
        try {
            String query = "SELECT estoque_minimo FROM produtos";
            PreparedStatement stmt = this.connection.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) { // Mude de if para while para somar todos os estoques
                int valor = Integer.parseInt(rs.getString("estoque_minimo"));
                cont += valor;
            }
            return cont;
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao pesquisar estoque total: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return 0;
    }

    public ArrayList<String> informacoes_produto(int codigo_produto) {
        try {
            String query = "select * from produtos where codigo_do_produto = ?";
            PreparedStatement stmt = this.connection.prepareStatement(query);
            stmt.setInt(1, codigo_produto);
            this.resultset = stmt.executeQuery();
            if (this.resultset.next()) {
                ArrayList<String> lista = new ArrayList<>();
                lista.add(this.resultset.getString("nome_produto"));
                lista.add(this.resultset.getString("preco_de_venda"));
                return lista;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível acessar as informações do produto: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }

    public void atualizarestoque(int codigoProduto, int estoque) {
        try {
            String query = "UPDATE produtos SET estoque_minimo = ? WHERE codigo_do_produto = ?";
            PreparedStatement stmt = this.connection.prepareStatement(query);
            stmt.setInt(1, estoque);
            stmt.setInt(2, codigoProduto);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Estoque atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            System.out.println("Erro ao atualizar estoque: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Erro ao atualizar estoque: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Novo método para somar o total de vendas na data de hoje.
     *
     * @param dataHoje A data no formato 'YYYY-MM-DD' (ou o formato da sua coluna data_venda).
     * @return O valor total das vendas na data especificada.
     */
    public double somarVendasDoDia(String dataHoje) {
        double totalVendas = 0;
        try {
            String query = "SELECT total_final FROM vendas WHERE data_venda = ?";
            try (PreparedStatement stmt = this.connection.prepareStatement(query)) {
                stmt.setString(1, dataHoje);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        totalVendas += rs.getDouble("total_final");
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível somar as vendas do dia: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return totalVendas;
    }

    /**
     * Novo método para contar produtos com estoque abaixo de um limite.
     *
     * @param limiteEstoque O valor limite para verificar o estoque.
     * @return A quantidade de produtos com estoque abaixo do limite.
     */
    public int contarProdutosEstoqueBaixo(int limiteEstoque) {
        int count = 0;
        try {
            String query = "SELECT COUNT(*) AS total_produtos FROM produtos WHERE CAST(estoque_minimo AS UNSIGNED) < ?";
            try (PreparedStatement stmt = this.connection.prepareStatement(query)) {
                stmt.setInt(1, limiteEstoque);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        count = rs.getInt("total_produtos");
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Não foi possível contar produtos com estoque baixo: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
        return count;
    }
    
}