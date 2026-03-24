package fr.restiloc.controller;

import fr.restiloc.model.Mission;
import fr.restiloc.service.RestiClient;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MissionsController {
    @FXML private TableView<Mission> tableMissions;
    @FXML private TableColumn<Mission, String> colHeure, colVille, colGarage, colImmat;

    @FXML
    public void initialize() {
        colHeure.setCellValueFactory(new PropertyValueFactory<>("heureDebut"));
        colVille.setCellValueFactory(new PropertyValueFactory<>("ville"));
        colGarage.setCellValueFactory(new PropertyValueFactory<>("nomGarage"));
        colImmat.setCellValueFactory(new PropertyValueFactory<>("immatriculation"));
        chargerDonnees();
    }

    @FXML
    private void chargerDonnees() {
        try {
            tableMissions.getItems().setAll(RestiClient.fetchMissions(1));
        } catch (Exception e) { e.printStackTrace(); }
    }
}