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
        setSize(550, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //desligar o programa ao fechar a janela
        setLayout(new FlowLayout(FlowLayout.LEFT, 8, 8));

        comboCategoria = new JComboBox<>(new String[]{"Som", "Iluminação", "Projeção"});
        campoCodigo = new JTextField(6);
        campoDescricao = new JTextField(16);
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
        add(new JLabel("Código:"));
        add(campoCodigo);
        add(new JLabel("Descrição:"));
        add(campoDescricao);
        add(new JLabel("Diária:"));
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
            areaTexto.append("Código: " + "; "  + eq.getCodigo() + "Descrição: " + eq.getDescricao() + "; " + eq.toString() + "\n");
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
            int codigo = Integer.valueOf(campoCodigo.getText());    
            String Descricao = campoDescricao.getText();
            double diaria = Double.valueOf(campoDiaria.getText());
            String selecionado = (String) comboCategoria.getSelectedItem();
            double potencia;         
            EquipamentoSom e1 = new EquipamentoSom(0);
            EquipamentoIluminacao e2 = new EquipamentoIluminacao(0);
            EquipamentoProjecao e3 = new EquipamentoProjecao(0);

            switch (selecionado) {
                case "Som":
                    potencia = Double.valueOf(campoPotenciaOuLumens.getText());
                    int canais = Integer.valueOf(campoExtra.getText());
                    e1.alteraCanais(canais);
                    e1.alteraPotencia(potencia);
                    e1.alteraCodigo(codigo);
                    e1.alteraDescricao(Descricao);
                    e1.alteraDiaria(diaria);                    
                    cadastro.cadastraEquipamento(e1);
                    break;
                case "Iluminação":
                    potencia = Double.valueOf(campoPotenciaOuLumens.getText());
                    String tipo = campoExtra.getText();
                    e2.alteraTipo(tipo);
                    e2.alteraPotencia(potencia);
                    e2.alteraCodigo(codigo);
                    e2.alteraDescricao(Descricao);
                    e2.alteraDiaria(diaria);                    
                    cadastro.cadastraEquipamento(e2);
                    break;
                case "Projeção":
                    String res = campoExtra.getText();
                    double lum = Double.valueOf(campoPotenciaOuLumens.getText());
                    e3.alteraResolucao(res);
                    e3.alteraLuminosidade(lum);
                    e3.alteraCodigo(codigo);
                    e3.alteraDescricao(Descricao);
                    e3.alteraDiaria(diaria);                    
                    cadastro.cadastraEquipamento(e3);
                    break;
                default:
                    break;
            }

            areaTexto.setText("Equipamento cadastrado!\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar equipamento.");
        }
    }
    
    private void listarClientes() {
        areaTexto.setText("");
        for (Cliente c : cadastro.getClientes()) {
            areaTexto.append("Nome: " + c.getNome() + "; " + "Id: " + c.getId() + "; " + c.toString() + "\n");
        }
    }
}