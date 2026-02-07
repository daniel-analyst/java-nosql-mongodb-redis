package br.com.programmerhacker.controller;

import br.com.programmerhacker.model.ContatoModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class VisualizarDadosController {

    @FXML
    private Label idLabel;

    @FXML
    private Label nomeLabel;

    @FXML
    private Label telefoneLabel;

    @FXML
    private Label emailLabel;

    public void recuperarDadosContato(ContatoModel contatoModel) {
        this.idLabel.setText(contatoModel.getId().toHexString());
        this.nomeLabel.setText(contatoModel.getNome());
        this.telefoneLabel.setText(contatoModel.getTelefone());
        this.emailLabel.setText(contatoModel.getEmail());
    }

}
