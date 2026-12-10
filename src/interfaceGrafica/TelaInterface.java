package interfaceGrafica;

import java.awt.*;
import javax.swing.*;
import equipamentos.*;
import trabalho.*;

public class TelaInterface extends JFrame {

    private Cadastro cadastro;

    private JComboBox<String> comboCategoria;
    private JTextField campoCodigo;
    private JTextField campoDescricao;
    private JTextField campoDiaria;
    private JTextField campoPotenciaOuLumens;
    private JTextField campoExtra; // canais, tipo ou resolucao
    private JTextArea areaTexto;

    public TelaInterface(Cadastro cadastro) {
        this.cadastro = cadastro;

        setTitle("Locação");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //desligar o programa ao fechar a janela
        setLayout(new FlowLayout(FlowLayout.CENTER, 8, 8));

        comboCategoria = new JComboBox<>(new String[]{"Som", "Iluminação", "Projeção"});
        campoCodigo = new JTextField(6);
        campoDescricao = new JTextField(14);
        campoDiaria = new JTextField(7);
        campoPotenciaOuLumens = new JTextField(7);
        campoExtra = new JTextField(10);

        JButton btnCadastrarEq = new JButton("Cadastrar Equip.");
        JButton btnListarEq = new JButton("Listar Equip.");
        JButton btnCadastrarCli = new JButton("Cadastrar Cliente");
        JButton btnListarCli = new JButton("Listar Clientes");

        areaTexto = new JTextArea(12, 45);
        areaTexto.setEditable(false);

        add(new JLabel("Categoria:"));
        add(comboCategoria);
        add(new JLabel("ID:"));
        add(campoCodigo);
        add(new JLabel("Descrição:"));
        add(campoDescricao);
        add(new JLabel("Diária R$:"));
        add(campoDiaria);
        add(new JLabel("Potência/Lúmens:"));
        add(campoPotenciaOuLumens);
        add(new JLabel("Canais/Tipo/Res.:"));
        add(campoExtra);

        add(btnCadastrarEq);
        add(btnListarEq);
        add(btnCadastrarCli);
        add(btnListarCli);
        add(new JScrollPane(areaTexto));

        btnListarEq.addActionListener(e -> listarEquipamentos());
        btnCadastrarCli.addActionListener(e -> cadastrarCliente());
        btnCadastrarEq.addActionListener(e -> cadastrarEquipamento());
        btnListarCli.addActionListener(e -> listarClientes());
    }

    private void listarEquipamentos() {
        areaTexto.setText("");
        for (Equipamento eq : cadastro.getEquipamentos()) {
            areaTexto.append("Código: " + eq.getCodigo() + "; " + "Descrição: " + eq.getDescricao() + "; " + eq.toString() + "\n");
        }
    }

    private void cadastrarCliente() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "ID do cliente:"));
            String nome = JOptionPane.showInputDialog(this, "Nome do cliente:");
            String telefone = JOptionPane.showInputDialog(this, "Telefone:");
            String email = JOptionPane.showInputDialog(this, "Email:");

            Cliente c = new Cliente();
            c.alteraId(id);
            c.alteraNome(nome);
            c.alteraTelefone(telefone);
            c.alteraEmail(email);

            cadastro.cadastraCliente(c);
            areaTexto.setText("Cliente cadastrado!\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar cliente.");
        }
    }

    private void cadastrarEquipamento() {
        try {
            String cat = (String) comboCategoria.getSelectedItem();
            int codigo = Integer.parseInt(campoCodigo.getText().trim());
            String desc = campoDescricao.getText().trim();
            double diaria = Double.parseDouble(campoDiaria.getText().trim());
            double valor1 = Double.parseDouble(campoPotenciaOuLumens.getText().trim());
            String extra = campoExtra.getText().trim();

            Equipamento eq;
            if ("Som".equals(cat)) {
                int canais = Integer.parseInt(extra);
                eq = new EquipamentoSom(codigo, desc, diaria, valor1, canais);
            } else if ("Iluminação".equals(cat)) {
                eq = new EquipamentoIluminacao(codigo, desc, diaria, extra, valor1);
            } else {
                eq = new EquipamentoProjecao(codigo, desc, diaria, extra, valor1);
            }

            cadastro.cadastraEquipamento(eq);
            areaTexto.setText("Equipamento cadastrado!\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite números válidos.");
        }
    }
    
    private void listarClientes() {
        areaTexto.setText("");
        for (Cliente c : cadastro.getClientes()) {
            areaTexto.append("Nome: " + c.getNome() + "; " + "Id: " + c.getId() + "; " + c.toString() + "\n");
        }
    }
}