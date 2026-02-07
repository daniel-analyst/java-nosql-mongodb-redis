package br.com.programmerhacker.controller;

import br.com.programmerhacker.dao.ContatoCacheDAO;
import br.com.programmerhacker.dao.ContatoDAO;
import br.com.programmerhacker.model.ContatoModel;
import br.com.programmerhacker.viewmodel.ContatoViewModel;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.bson.types.ObjectId;

import java.io.IOException;
import java.util.List;

public class PrincipalController {

    @FXML
    private TextField nomeTextField;

    @FXML
    private TextField telefoneTextField;

    @FXML
    private TextField emailTextField;

    @FXML
    private TableView<ContatoViewModel> contatoTableView;

    @FXML
    private TableColumn<ContatoViewModel, ObjectId> idTableColumn;

    @FXML
    private TableColumn<ContatoViewModel, String> nomeTableColumn;

    @FXML
    private TableColumn<ContatoViewModel, String> telefoneTableColumn;

    @FXML
    private TableColumn<ContatoViewModel, String> cacheTableColumn;

    private Stage principalStage;
    private ContatoDAO contatoDAO;
    private ContatoCacheDAO contatoCacheDAO;
    private ContatoModel editarContatoModel;
    private boolean isEditar;

    @FXML
    private void initialize() {
        this.contatoDAO = new ContatoDAO();
        this.contatoCacheDAO = new ContatoCacheDAO();

        this.idTableColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        this.nomeTableColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        this.telefoneTableColumn.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        this.cacheTableColumn.setCellValueFactory(new PropertyValueFactory<>("cache"));

        this.preencherTabela();
        this.setarMenuContextoTableColumn();
    }

    @FXML
    public void salvarContato() {
        ContatoModel contatoModel = this.obterContatoModel();

        this.preencherContatoModel(contatoModel);

        this.contatoDAO.cadastrar(contatoModel);
        this.atualizarCache(contatoModel);

        this.limparFormulario();
        this.preencherTabela();
        this.exibirMensagemSucesso(this.buildMensagemSucesso());
    }

    @FXML
    public void cancelar() {
        this.limparFormulario();
        this.isEditar = false;
    }

    @FXML
    public void recarregarTabela() {
        this.preencherTabela();
    }

    public void setarStagePrincipal(Stage stage) {
        this.principalStage = stage;
    }

    private ContatoModel obterContatoModel() {
        return this.isEditar ? editarContatoModel : new ContatoModel();
    }

    private void preencherContatoModel(ContatoModel contatoModel) {
        contatoModel.setEmail(this.emailTextField.getText());
        contatoModel.setNome(this.nomeTextField.getText());
        contatoModel.setTelefone(this.telefoneTextField.getText());
    }

    private void atualizarCache(ContatoModel contatoModel) {
        String idHex = contatoModel.getId().toHexString();
        if (this.isEditar && this.contatoCacheDAO.existe(idHex)) {
            this.contatoCacheDAO.deletarPorId(idHex);
            this.contatoCacheDAO.cadastrar(contatoModel);
        }
    }

    private String buildMensagemSucesso() {
        return "Contato " + (this.isEditar ? "atualizado" : "cadastrado") + " com sucesso.";
    }

    private void preencherTabela() {
        List<ContatoModel> contatoModelList = this.contatoDAO.listarTodos();

        ObservableList<ContatoViewModel> contatoViewModels = FXCollections.observableArrayList();
        for (ContatoModel contatoModel : contatoModelList) {
            ContatoViewModel contatoViewModel = new ContatoViewModel();
            contatoViewModel.setId(contatoModel.getId());
            contatoViewModel.setNome(contatoModel.getNome());
            contatoViewModel.setTelefone(contatoModel.getTelefone());
            contatoViewModel.setCache(this.contatoCacheDAO.existe(contatoModel.getId().toHexString()) ? "SIM" : "NÃO");

            contatoViewModels.add(contatoViewModel);
        }

        this.contatoTableView.setItems(contatoViewModels);
    }

    private void setarMenuContextoTableColumn() {
        this.contatoTableView.setRowFactory(tableView -> {
            TableRow<ContatoViewModel> row = new TableRow<>();
            ContextMenu contextMenu = criarContextMenuParaLinha(row);
            row.contextMenuProperty().bind(
                    Bindings.when(row.emptyProperty())
                            .then((ContextMenu) null)
                            .otherwise(contextMenu)
            );
            return row;
        });
    }

    private ContextMenu criarContextMenuParaLinha(TableRow<ContatoViewModel> row) {
        ContextMenu contextMenu = new ContextMenu();

        MenuItem visualizarItem = new MenuItem("Visualizar");
        visualizarItem.setOnAction(event -> {
            ContatoViewModel contatoViewModel = row.getItem();
            ContatoModel contatoModel = this.carregarContatoModel(contatoViewModel);
            this.contatoCacheDAO.cadastrar(contatoModel);
            this.visualizarDadosContato(contatoModel);
            this.preencherTabela();
        });

        MenuItem editarItem = new MenuItem("Editar");
        editarItem.setOnAction(event -> {
            ContatoViewModel contatoViewModel = row.getItem();
            editarContatoModel = this.contatoDAO.filtrarPorId(contatoViewModel.getId());
            this.isEditar = true;
            this.preencherFormularioComContato(editarContatoModel);
        });

        MenuItem deletarItem = new MenuItem("Deletar");
        deletarItem.setOnAction(event -> {
            ContatoViewModel contatoViewModel = row.getItem();
            this.contatoDAO.deletarPorId(contatoViewModel.getId());
            this.preencherTabela();
            this.exibirMensagemSucesso("Registro removido com sucesso.");
        });

        contextMenu.getItems().addAll(visualizarItem, editarItem, deletarItem);
        return contextMenu;
    }

    private ContatoModel carregarContatoModel(ContatoViewModel contatoViewModel) {
        if (this.contatoCacheDAO.existe(contatoViewModel.getId().toHexString())) {
            return this.contatoCacheDAO.recuperar(contatoViewModel.getId().toHexString());
        } else {
            return this.contatoDAO.filtrarPorId(contatoViewModel.getId());
        }
    }

    private void preencherFormularioComContato(ContatoModel contatoModel) {
        this.nomeTextField.setText(contatoModel.getNome());
        this.telefoneTextField.setText(contatoModel.getTelefone());
        this.emailTextField.setText(contatoModel.getEmail());
    }

    private void limparFormulario() {
        this.emailTextField.clear();
        this.nomeTextField.clear();
        this.telefoneTextField.clear();
    }

    private void visualizarDadosContato(ContatoModel contatoModel) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/visualizarDados.fxml"));
            Parent root = loader.load();
            VisualizarDadosController visualizarDadosController = loader.getController();
            visualizarDadosController.recuperarDadosContato(contatoModel);

            Stage stage = new Stage();
            stage.setTitle("Dados do contato");
            stage.setScene(new Scene(root));
            stage.initOwner(principalStage);
            stage.initModality(Modality.NONE);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void exibirMensagemSucesso(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sucesso");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }


}
