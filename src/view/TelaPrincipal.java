package src.view;

import src.model.Piloto;
import src.model.Equipe;
import src.service.PilotoService;
import src.service.EquipeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    private final PilotoService pilotoService;
    private final EquipeService equipeService;

    public TelaPrincipal(PilotoService pilotoService, EquipeService equipeService) {
        this.pilotoService = pilotoService;
        this.equipeService = equipeService;
        setTitle("F1 Manager - Gerenciador de Fórmula 1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("F1 MANAGER", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setBorder(BorderFactory.createEmptyBorder(18, 10, 18, 10));
        add(titulo, BorderLayout.NORTH);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Pilotos", criarPainelPilotos());
        abas.addTab("Equipes", criarPainelEquipes());
        add(abas, BorderLayout.CENTER);

        JLabel rodape = new JLabel("  F1 Manager | Dados salvos localmente em arquivos TXT");
        rodape.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        add(rodape, BorderLayout.SOUTH);
    }

    private JPanel criarPainelPilotos() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Número", "Nome", "Nacionalidade", "Equipe", "Ativo"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable tabela = new JTable(modelo);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton cadastrar = new JButton("Cadastrar");
        JButton editar = new JButton("Editar selecionado");
        JButton excluir = new JButton("Excluir selecionado");
        JButton buscar = new JButton("Buscar por número");
        JButton atualizar = new JButton("Atualizar lista");
        botoes.add(cadastrar); botoes.add(editar); botoes.add(excluir);
        botoes.add(buscar); botoes.add(atualizar);
        painel.add(botoes, BorderLayout.SOUTH);

        Runnable carregar = () -> {
            modelo.setRowCount(0);
            for (Piloto p : pilotoService.listarPilotos())
                modelo.addRow(new Object[]{p.getNumero(), p.getNome(), p.getNacionalidade(), p.getEquipe(),
                        p.isAtivo() ? "Sim" : "Não"});
        };
        carregar.run();
        cadastrar.addActionListener(e -> {
            Piloto p = formularioPiloto(null);
            if (p != null) executar(() -> pilotoService.cadastrarPiloto(p), carregar);
        });
        editar.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) { aviso("Selecione um piloto na tabela."); return; }
            int numero = (int) modelo.getValueAt(row, 0);
            Piloto atual = pilotoService.buscarPorNumero(numero);
            Piloto novo = formularioPiloto(atual);
            if (novo != null) executar(() -> pilotoService.editarPiloto(numero, novo), carregar);
        });
        excluir.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) { aviso("Selecione um piloto na tabela."); return; }
            int numero = (int) modelo.getValueAt(row, 0);
            if (confirmar("Deseja excluir o piloto selecionado?"))
                executar(() -> pilotoService.deletarPiloto(numero), carregar);
        });
        buscar.addActionListener(e -> {
            String valor = JOptionPane.showInputDialog(this, "Número do piloto:");
            if (valor == null) return;
            try {
                Piloto p = pilotoService.buscarPorNumero(Integer.parseInt(valor.trim()));
                modelo.setRowCount(0);
                if (p != null) modelo.addRow(new Object[]{p.getNumero(), p.getNome(), p.getNacionalidade(),
                        p.getEquipe(), p.isAtivo() ? "Sim" : "Não"});
                else aviso("Piloto não encontrado.");
            } catch (NumberFormatException ex) { aviso("Digite um número válido."); }
        });
        atualizar.addActionListener(e -> carregar.run());
        return painel;
    }

    private JPanel criarPainelEquipes() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Nome", "País", "Chefe", "Ano de fundação", "Títulos"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable tabela = new JTable(modelo);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton cadastrar = new JButton("Cadastrar");
        JButton editar = new JButton("Editar selecionada");
        JButton excluir = new JButton("Excluir selecionada");
        JButton buscar = new JButton("Buscar por nome");
        JButton atualizar = new JButton("Atualizar lista");
        botoes.add(cadastrar); botoes.add(editar); botoes.add(excluir);
        botoes.add(buscar); botoes.add(atualizar);
        painel.add(botoes, BorderLayout.SOUTH);

        Runnable carregar = () -> {
            modelo.setRowCount(0);
            for (Equipe e : equipeService.listarEquipes())
                modelo.addRow(new Object[]{e.getNome(), e.getPais(), e.getChefe(),
                        e.getAnoFundacao(), e.getTitulos()});
        };
        carregar.run();
        cadastrar.addActionListener(e -> {
            Equipe equipe = formularioEquipe(null);
            if (equipe != null) executar(() -> equipeService.cadastrarEquipe(equipe), carregar);
        });
        editar.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) { aviso("Selecione uma equipe na tabela."); return; }
            String nome = modelo.getValueAt(row, 0).toString();
            Equipe atual = equipeService.buscarPorNome(nome);
            Equipe nova = formularioEquipe(atual);
            if (nova != null) executar(() -> equipeService.editarEquipe(nome, nova), carregar);
        });
        excluir.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) { aviso("Selecione uma equipe na tabela."); return; }
            String nome = modelo.getValueAt(row, 0).toString();
            if (confirmar("Deseja excluir a equipe selecionada?"))
                executar(() -> equipeService.deletarEquipe(nome), carregar);
        });
        buscar.addActionListener(e -> {
            String nome = JOptionPane.showInputDialog(this, "Nome da equipe:");
            if (nome == null) return;
            Equipe equipe = equipeService.buscarPorNome(nome);
            modelo.setRowCount(0);
            if (equipe != null) modelo.addRow(new Object[]{equipe.getNome(), equipe.getPais(),
                    equipe.getChefe(), equipe.getAnoFundacao(), equipe.getTitulos()});
            else aviso("Equipe não encontrada.");
        });
        atualizar.addActionListener(e -> carregar.run());
        return painel;
    }

    private Piloto formularioPiloto(Piloto atual) {
        JTextField nome = new JTextField(atual == null ? "" : atual.getNome());
        JTextField numero = new JTextField(atual == null ? "" : String.valueOf(atual.getNumero()));
        JTextField nacionalidade = new JTextField(atual == null ? "" : atual.getNacionalidade());
        JComboBox<String> equipe = new JComboBox<>();
        equipe.addItem("Não definida");
        for (Equipe e : equipeService.listarEquipes()) equipe.addItem(e.getNome());
        if (atual != null) equipe.setSelectedItem(atual.getEquipe().isBlank() ? "Não definida" : atual.getEquipe());
        JCheckBox ativo = new JCheckBox("Piloto ativo", atual == null || atual.isAtivo());

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Nome:")); form.add(nome);
        form.add(new JLabel("Número:")); form.add(numero);
        form.add(new JLabel("Nacionalidade:")); form.add(nacionalidade);
        form.add(new JLabel("Equipe:")); form.add(equipe);
        form.add(new JLabel("Status:")); form.add(ativo);

        while (true) {
            int result = JOptionPane.showConfirmDialog(this, form,
                    atual == null ? "Cadastrar piloto" : "Editar piloto",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION) return null;
            try {
                String n = nome.getText().trim();
                String nat = nacionalidade.getText().trim();
                if (n.isEmpty() || nat.isEmpty()) throw new IllegalArgumentException("Preencha nome e nacionalidade.");
                int num = Integer.parseInt(numero.getText().trim());
                if (num < 1 || num > 99) throw new IllegalArgumentException("O número deve estar entre 1 e 99.");
                String eq = equipe.getSelectedItem().toString();
                if (eq.equals("Não definida")) eq = "";
                return new Piloto(n, num, nat, eq, ativo.isSelected());
            } catch (NumberFormatException ex) { aviso("O número deve ser inteiro."); }
            catch (IllegalArgumentException ex) { aviso(ex.getMessage()); }
        }
    }

    private Equipe formularioEquipe(Equipe atual) {
        JTextField nome = new JTextField(atual == null ? "" : atual.getNome());
        JTextField pais = new JTextField(atual == null ? "" : atual.getPais());
        JTextField chefe = new JTextField(atual == null ? "" : atual.getChefe());
        JTextField ano = new JTextField(atual == null ? "" : String.valueOf(atual.getAnoFundacao()));
        JTextField titulos = new JTextField(atual == null ? "0" : String.valueOf(atual.getTitulos()));
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Nome da equipe:")); form.add(nome);
        form.add(new JLabel("País:")); form.add(pais);
        form.add(new JLabel("Chefe da equipe:")); form.add(chefe);
        form.add(new JLabel("Ano de fundação:")); form.add(ano);
        form.add(new JLabel("Títulos:")); form.add(titulos);

        while (true) {
            int result = JOptionPane.showConfirmDialog(this, form,
                    atual == null ? "Cadastrar equipe" : "Editar equipe",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION) return null;
            try {
                String n = nome.getText().trim(), p = pais.getText().trim(), c = chefe.getText().trim();
                if (n.isEmpty() || p.isEmpty() || c.isEmpty())
                    throw new IllegalArgumentException("Preencha nome, país e chefe.");
                int a = Integer.parseInt(ano.getText().trim());
                int t = Integer.parseInt(titulos.getText().trim());
                if (a < 1900 || a > 2100) throw new IllegalArgumentException("Ano de fundação inválido.");
                if (t < 0) throw new IllegalArgumentException("Títulos não pode ser negativo.");
                return new Equipe(n, p, c, a, t);
            } catch (NumberFormatException ex) { aviso("Ano e títulos devem ser números inteiros."); }
            catch (IllegalArgumentException ex) { aviso(ex.getMessage()); }
        }
    }

    private void executar(Runnable acao, Runnable atualizar) {
        try { acao.run(); atualizar.run(); }
        catch (RuntimeException ex) { aviso(ex.getMessage()); }
    }

    private boolean confirmar(String mensagem) {
        return JOptionPane.showConfirmDialog(this, mensagem, "Confirmação",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private void aviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "F1 Manager", JOptionPane.INFORMATION_MESSAGE);
    }
}
