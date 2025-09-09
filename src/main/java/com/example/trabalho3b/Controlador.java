package com.example.trabalho3b;

import com.example.trabalho3b.util.Buscador;
import com.example.trabalho3b.util.Cliente;
import com.example.trabalho3b.util.Endereco;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class Controlador {

    @FXML
    private TextField campoNome, campoCEP, campoRua, campoCidade, campoEstado, campoNumero, campoTelefone;
    @FXML
    private Button botaoBuscar, botaoCadastrar, botaoLimpar;
    @FXML
    private TableView<Cliente> tabelaClientes;
    @FXML
    private TableColumn<Cliente, Integer> colunaCodigo;
    @FXML
    private TableColumn<Cliente, String> colunaNome;
    @FXML
    private TableColumn<Cliente, String> colunaCidade;
    @FXML
    private TableColumn<Cliente, String> colunaEstado;
    @FXML
    private TableColumn<Cliente, String> colunaTelefone;

    private ArrayList<Cliente> listaClientes;
    private Buscador buscador;

    @FXML
    private void initialize() {
        buscador = new Buscador();
        listaClientes = new ArrayList();
        colunaCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colunaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colunaCidade.setCellValueFactory(cid -> {
                    return new SimpleStringProperty(
                            cid.getValue().getEndereco().getCidade()
                    );

                }
        );
        colunaEstado.setCellValueFactory(cid -> {
                    return new SimpleStringProperty(
                            cid.getValue().getEndereco().getEstado()
                    );

                }
        );
        colunaTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));

        atualizarTabela();

        botaoBuscar.setOnAction(e -> buscarCep());
        botaoCadastrar.setOnAction(e -> cadastrarCliente());
        botaoLimpar.setOnAction(e -> limparCampos());
    }

    private void atualizarTabela() {
        tabelaClientes.setItems(FXCollections.observableArrayList(listaClientes));
    }

    @FXML
    private void buscarCep() {
        String cep = campoCEP.getText();
        try {
            Endereco endereco = buscador.buscar(cep);
            campoRua.setText(endereco.getRua());
            campoCidade.setText(endereco.getCidade());
            campoEstado.setText(endereco.getEstado());
        } catch (Exception e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro");
            alerta.setHeaderText("CEP inválido ou inexistente");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();

        }
    }

    @FXML
    private void cadastrarCliente() {
        if (campoNome.getText().isEmpty() || campoCEP.getText().isEmpty() || campoTelefone.getText().isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Aviso");
            alerta.setHeaderText("Campos obrigatórios não preenchidos");
            alerta.setContentText("Nome, CEP e Telefone são obrigatórios!");
            alerta.showAndWait();
            return;
        }

        try {
            Endereco endereco = new Endereco(
                    campoCEP.getText(),
                    campoRua.getText(),
                    campoNumero.getText(),
                    campoCidade.getText(),
                    campoEstado.getText()
            );
            Cliente cliente = new Cliente(campoNome.getText(), endereco, campoTelefone.getText());
            listaClientes.add(cliente);
            atualizarTabela();
            limparCampos();
        } catch (Exception e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro ao cadastrar");
            alerta.setHeaderText("Ocorreu um problema ao criar o cliente");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void limparCampos() {
        campoNome.clear();
        campoCEP.clear();
        campoRua.clear();
        campoCidade.clear();
        campoEstado.clear();
        campoNumero.clear();
        campoTelefone.clear();
    }
}