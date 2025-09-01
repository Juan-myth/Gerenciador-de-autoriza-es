package br.com.main;

import javax.swing.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * GUI principal do sistema de convênios, integrando as classes de domínio:
 * Operador, Gestor, Paciente, Solicitacao e Status.
 */
public class TelaPrincipal extends JFrame {

    // ======== "Repositório" em memória (integra suas classes POO) ========
    private final List<Operador> operadores = new ArrayList<>();
    private final List<Gestor> gestores = new ArrayList<>();
    private final List<Paciente> pacientes = new ArrayList<>();
    private final List<Solicitacao> solicitacoes = new ArrayList<>();

    // ======== Modelos de lista para atualização da UI ========
    private final DefaultListModel<String> modeloOperadores = new DefaultListModel<>();
    private final DefaultListModel<String> modeloGestores = new DefaultListModel<>();
    private final DefaultListModel<Paciente> modeloPacientes = new DefaultListModel<>();
    private final DefaultListModel<Solicitacao> modeloSolicitacoes = new DefaultListModel<>();

    // ======== Combos usados para criar/gerenciar solicitações ========
    private final JComboBox<Operador> cbOperadores = new JComboBox<>();
    private final JComboBox<Paciente> cbPacientes = new JComboBox<>();
    private final JComboBox<Gestor> cbGestoresGerenciar = new JComboBox<>();

    // ======== Lista de solicitações para gerenciamento ========
    private final JList<Solicitacao> lstSolicitacoes = new JList<>(modeloSolicitacoes);

    public TelaPrincipal() {
        super("Sistema de Gerenciamento de Solicitações - Convênios");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        setJMenuBar(criarMenu());
        add(criarTopo(), BorderLayout.NORTH);
        add(criarAbas(), BorderLayout.CENTER);
    }

    // ===================== MENU =====================
    private JMenuBar criarMenu() {
        JMenuBar bar = new JMenuBar();

        JMenu mArquivo = new JMenu("Arquivo");
        JMenuItem miSair = new JMenuItem("Sair");
        miSair.addActionListener(e -> System.exit(0));
        mArquivo.add(miSair);

        JMenu mAjuda = new JMenu("Ajuda");
        JMenuItem miSobre = new JMenuItem("Sobre");
        miSobre.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Sistema de Convênios\nInterface Swing integrada a POO.",
                        "Sobre", JOptionPane.INFORMATION_MESSAGE)
        );
        mAjuda.add(miSobre);

        bar.add(mArquivo);
        bar.add(mAjuda);
        return bar;
    }

    // ===================== TOPO =====================
    private JComponent criarTopo() {
        JPanel topo = new JPanel(new BorderLayout());
        topo.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("Gerenciamento de Solicitações de Convênios");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 18f));
        topo.add(titulo, BorderLayout.WEST);

        return topo;
    }

    // ===================== ABAS =====================
    private JTabbedPane criarAbas() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Colaboradores", criarAbaColaboradores());
        tabs.addTab("Pacientes", criarAbaPacientes());
        tabs.addTab("Solicitações", criarAbaSolicitacoes());
        tabs.addTab("Gerenciar", criarAbaGerenciar());
        return tabs;
    }

    // ===================== ABA: COLABORADORES =====================
    private JComponent criarAbaColaboradores() {
        JPanel root = painelMargin();
        root.setLayout(new GridBagLayout());
        GridBagConstraints c = gbc();

        // Formulário
        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));
        form.setBorder(borda("Cadastro de Colaborador"));

        JTextField tfNome = new JTextField();
        JRadioButton rbOperador = new JRadioButton("Operador", true);
        JRadioButton rbGestor = new JRadioButton("Gestor");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbOperador);
        grupo.add(rbGestor);

        JButton btnAdicionar = new JButton("Adicionar");

        form.add(new JLabel("Nome do colaborador:"));
        form.add(tfNome);
        form.add(new JLabel("Função:"));
        JPanel funcoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        funcoes.add(rbOperador);
        funcoes.add(rbGestor);
        form.add(funcoes);
        form.add(btnAdicionar);

        // Listas
        JPanel listas = new JPanel(new GridLayout(1, 2, 10, 10));
        listas.setBorder(borda("Colaboradores Cadastrados"));

        JList<String> lstOperadores = new JList<>(modeloOperadores);
        JList<String> lstGestores = new JList<>(modeloGestores);
        listas.add(scrollComTitulo("Operadores", lstOperadores));
        listas.add(scrollComTitulo("Gestores", lstGestores));

        // Ação: adicionar colaborador
        btnAdicionar.addActionListener(e -> {
            String nome = tfNome.getText().trim();
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o nome.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (rbOperador.isSelected()) {
                Operador op = new Operador(nome);
                operadores.add(op);
                modeloOperadores.addElement(op.getNome());
            } else {
                Gestor g = new Gestor(nome);
                gestores.add(g);
                modeloGestores.addElement(g.getNome());
                cbGestoresGerenciar.addItem(g); // já atualiza combo de gerenciamento
                cbGestoresGerenciar.repaint();
            }
            atualizarCombosOperadoresEPacientes();
            tfNome.setText("");
        });

        // Layout
        c.gridx = 0; c.gridy = 0; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        root.add(form, c);
        c.gridy = 1; c.weighty = 1; c.fill = GridBagConstraints.BOTH;
        root.add(listas, c);

        return root;
    }

    // ===================== ABA: PACIENTES =====================
    private JComponent criarAbaPacientes() {
        JPanel root = painelMargin();
        root.setLayout(new GridBagLayout());
        GridBagConstraints c = gbc();

        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));
        form.setBorder(borda("Cadastro de Paciente"));

        JTextField tfNome = new JTextField();
        JTextField tfTelefone = new JTextField();
        JTextField tfConvenio = new JTextField();
        JTextField tfCarteirinha = new JTextField();

        JButton btnSalvar = new JButton("Cadastrar Paciente");

        form.add(new JLabel("Nome:"));
        form.add(tfNome);
        form.add(new JLabel("Telefone:"));
        form.add(tfTelefone);
        form.add(new JLabel("Convênio:"));
        form.add(tfConvenio);
        form.add(new JLabel("Nº Carteirinha:"));
        form.add(tfCarteirinha);
        form.add(btnSalvar);

        JList<Paciente> lstPacientes = new JList<>(modeloPacientes);
        lstPacientes.setVisibleRowCount(12);
        JScrollPane scrollPac = new JScrollPane(lstPacientes);
        scrollPac.setBorder(BorderFactory.createTitledBorder("Pacientes cadastrados"));

        btnSalvar.addActionListener(e -> {
            String nome = tfNome.getText().trim();
            String tel = tfTelefone.getText().trim();
            String conv = tfConvenio.getText().trim();
            String cart = tfCarteirinha.getText().trim();

            if (nome.isEmpty() || conv.isEmpty() || cart.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome, Convênio e Carteirinha são obrigatórios.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Paciente p = new Paciente(nome, tel, conv, cart);
            pacientes.add(p);
            modeloPacientes.addElement(p);
            atualizarCombosOperadoresEPacientes();

            tfNome.setText(""); tfTelefone.setText(""); tfConvenio.setText(""); tfCarteirinha.setText("");
        });

        c.gridx = 0; c.gridy = 0; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        root.add(form, c);
        c.gridy = 1; c.weighty = 1; c.fill = GridBagConstraints.BOTH;
        root.add(scrollPac, c);

        return root;
    }

    // ===================== ABA: SOLICITAÇÕES (CRIAR) =====================
    private JComponent criarAbaSolicitacoes() {
        JPanel root = painelMargin();
        root.setLayout(new GridBagLayout());
        GridBagConstraints c = gbc();

        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));
        form.setBorder(borda("Criar Solicitação"));

        // Renderizadores para mostrar nomes nos combos
        cbOperadores.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Operador op) setText(op.getNome());
                return this;
            }
        });
        cbPacientes.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Paciente p) setText(p.getNome() + " (" + p.getConvenio() + ")");
                return this;
            }
        });

        JButton btnCriar = new JButton("Criar Solicitação");

        form.add(new JLabel("Operador responsável:"));
        form.add(cbOperadores);
        form.add(new JLabel("Paciente:"));
        form.add(cbPacientes);
        form.add(btnCriar);

        // Lista de solicitações criadas
        JList<Solicitacao> lst = new JList<>(modeloSolicitacoes);
        lst.setVisibleRowCount(12);
        JScrollPane scroll = new JScrollPane(lst);
        scroll.setBorder(BorderFactory.createTitledBorder("Solicitações"));

        btnCriar.addActionListener(e -> {
            Operador op = (Operador) cbOperadores.getSelectedItem();
            Paciente p = (Paciente) cbPacientes.getSelectedItem();

            if (op == null || p == null) {
                JOptionPane.showMessageDialog(this, "Selecione Operador e Paciente.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Solicitacao s = op.criarSolicitacao(p);
            solicitacoes.add(s);
            modeloSolicitacoes.addElement(s);
            JOptionPane.showMessageDialog(this, "Solicitação criada com sucesso!");
        });

        c.gridx = 0; c.gridy = 0; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        root.add(form, c);
        c.gridy = 1; c.weighty = 1; c.fill = GridBagConstraints.BOTH;
        root.add(scroll, c);

        return root;
    }

    // ===================== ABA: GERENCIAR (AUTORIZAR/NEGAR) =====================
    private JComponent criarAbaGerenciar() {
        JPanel root = painelMargin();
        root.setLayout(new GridBagLayout());
        GridBagConstraints c = gbc();

        JPanel topo = new JPanel(new GridLayout(0, 1, 6, 6));
        topo.setBorder(borda("Gerenciamento por Gestor"));

        // Renderer para mostrar nomes no combo de gestores
        cbGestoresGerenciar.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Gestor g) setText(g.getNome());
                return this;
            }
        });

        JButton btnAutorizar = new JButton("Autorizar");
        JButton btnNegar = new JButton("Negar");

        topo.add(new JLabel("Selecione um Gestor:"));
        topo.add(cbGestoresGerenciar);
        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        acoes.add(btnAutorizar);
        acoes.add(btnNegar);
        topo.add(acoes);

        // Lista de solicitações (reaproveita o modelo compartilhado)
        lstSolicitacoes.setVisibleRowCount(14);
        JScrollPane scroll = new JScrollPane(lstSolicitacoes);
        scroll.setBorder(BorderFactory.createTitledBorder("Solicitações (clique para selecionar)"));

        btnAutorizar.addActionListener(e -> {
            Gestor gestor = (Gestor) cbGestoresGerenciar.getSelectedItem();
            Solicitacao sel = lstSolicitacoes.getSelectedValue();
            if (gestor == null) {
                JOptionPane.showMessageDialog(this, "Cadastre e selecione um Gestor.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (sel == null) {
                JOptionPane.showMessageDialog(this, "Selecione uma solicitação.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            gestor.autorizarSolicitacao(sel);
            lstSolicitacoes.repaint();
        });

        btnNegar.addActionListener(e -> {
            Gestor gestor = (Gestor) cbGestoresGerenciar.getSelectedItem();
            Solicitacao sel = lstSolicitacoes.getSelectedValue();
            if (gestor == null) {
                JOptionPane.showMessageDialog(this, "Cadastre e selecione um Gestor.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (sel == null) {
                JOptionPane.showMessageDialog(this, "Selecione uma solicitação.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            gestor.negarSolicitacao(sel);
            lstSolicitacoes.repaint();
        });

        c.gridx = 0; c.gridy = 0; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        root.add(topo, c);
        c.gridy = 1; c.weighty = 1; c.fill = GridBagConstraints.BOTH;
        root.add(scroll, c);

        return root;
    }

    // ===================== Utilitários de UI =====================
    private JPanel painelMargin() {
        JPanel p = new JPanel();
        p.setBorder(new EmptyBorder(10, 10, 10, 10));
        return p;
    }

    private GridBagConstraints gbc() {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.NORTHWEST;
        return c;
    }

    private javax.swing.border.TitledBorder borda(String titulo) {
        return BorderFactory.createTitledBorder(titulo);
    }

    private JScrollPane scrollComTitulo(String titulo, JList<?> list) {
        JScrollPane sp = new JScrollPane(list);
        sp.setBorder(BorderFactory.createTitledBorder(titulo));
        return sp;
    }

    private void atualizarCombosOperadoresEPacientes() {
        // Operadores
        cbOperadores.removeAllItems();
        for (Operador op : operadores) cbOperadores.addItem(op);

        // Pacientes
        cbPacientes.removeAllItems();
        for (Paciente p : pacientes) cbPacientes.addItem(p);
    }

    // ===================== MAIN (para rodar a GUI diretamente) =====================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}
