package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController implements SamochodListener {
    public TextField sprzegloNazwaTextField;
    public TextField sprzegloCenaTextField;
    public TextField sprzegloWagaTextField;
    public TextField sprzegloStanTextField;
    public Button wcisnijButton;
    public Button zwolnijButton;
    public ComboBox<Samochód> carComboBox;
    public Button dodajNowyButton;
    public Button usunButton;
    public Button ujmijGazuButton;
    public Button dodajGazuButton;
    public TextField obrotyTextField;
    public TextField silnikWagaTextField;
    public TextField silnikCenaTextField;
    public TextField silnikNazwaTextField;
    public Button zmniejszBiegButton;
    public Button zwiekszBiegButton;
    public TextField biegTextField;
    public TextField skrzyniaWagaTextField;
    public TextField skrzyniaCenaTextField;
    public TextField skrzyniaNazwaTextField;
    public Button wylaczButton;
    public Button wlaczButton;
    public TextField stanTextField;
    public TextField predkoscTextField;
    public TextField wagaTextField;
    public TextField nrRejestracyjnyTextField;
    public TextField modelTextField;
    public Pane mapPane;
    public ImageView carImageView;

    Samochód samochód;
    ObservableList<Samochód> samochody = FXCollections.observableArrayList();

    @Override
    public void update() {
        refresh();
    }
    private void ustawAktywny(Samochód nowy) {
        if (samochód != null) samochód.removeListener(this);
        samochód = nowy;
        if (samochód != null) samochód.addListener(this);
        refresh();
    }
    @FXML
    public void initialize() {
        samochody.add(stworzSamochod("Fiat Panda", "KR 12345", "1.2", 2000, 5));
        samochody.add(stworzSamochod("Audi A4", "KR 67890", "2.0 TDI", 4500, 6));
        samochody.add(stworzSamochod("Opel Astra", "TK 4327", "1.6", 3500, 5));

        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
    }

    private Samochód stworzSamochod(String model, String nrRejest, String silnikNazwa, int maxObroty, int biegi) {
        Sprzęgło sprzęgło = new Sprzęgło("Sachs", 5, 300);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("ZF", 40, 2000, biegi, sprzęgło);
        Silnik silnik = new Silnik(silnikNazwa, 120, 5000, maxObroty);
        return new Samochód(model, nrRejest, silnik, skrzynia, sprzęgło);
    }

    public void onWlaczButton() {
        if (samochód == null) return;
        samochód.włącz();
    }

    public void onWylaczButton() {
        if (samochód == null) return;
        samochód.wyłącz();
    }

    public void onZwiekszBiegButton(ActionEvent actionEvent) {
        if (samochód == null) return;
        try {
            samochód.zwiększBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onZmniejszBiegButton(ActionEvent actionEvent) {
        if (samochód == null) return;
        try {
            samochód.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onDodajGazuButton(ActionEvent actionEvent) {
        if (samochód == null) return;
        samochód.dodajGazu();
    }

    public void onUjmijGazuButton(ActionEvent actionEvent) {
        if (samochód == null) return;
        samochód.ujmijGazu();
    }

    public void onWcisnijButton(ActionEvent actionEvent) {
        if (samochód == null) return;
        samochód.wciśnijSprzęgło();
    }

    public void onZwolnijButton(ActionEvent actionEvent) {
        if (samochód == null) return;
        samochód.zwolnijSprzęgło();
    }

    public void onUsunButton(ActionEvent actionEvent) {
        if (samochód == null) return;
        samochody.remove(samochód);
        if (samochody.isEmpty()) {
            ustawAktywny(null);
        } else {
            carComboBox.getSelectionModel().selectFirst();
            ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        }
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    private void pokazKomponent(Komponent k, TextField nazwa, TextField cena, TextField waga) {
        nazwa.setText(k.getNazwa());
        cena.setText(String.valueOf(k.getCena()));
        waga.setText(String.valueOf(k.getWaga()));
    }

    private void refresh() {
        if (samochód == null) {
            TextField[] pola = {modelTextField, nrRejestracyjnyTextField, wagaTextField, predkoscTextField,
                    stanTextField, skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField,
                    biegTextField, silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField,
                    obrotyTextField, sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField,
                    sprzegloStanTextField};
            for (TextField pole : pola) {
                pole.setText("");
            }
            carImageView.setVisible(false);
            return;
        }

        modelTextField.setText(samochód.getModel());
        nrRejestracyjnyTextField.setText(samochód.getNrRejest());
        wagaTextField.setText(String.valueOf(samochód.getWaga()));
        predkoscTextField.setText(String.valueOf(samochód.getAktPrędkość()));
        if (samochód.isWłączony()) {
            stanTextField.setText("włączony");
        } else {
            stanTextField.setText("wyłączony");
        }

        pokazKomponent(samochód.getSkrzynia(), skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField);
        biegTextField.setText(String.valueOf(samochód.getSkrzynia().getBieg()));

        pokazKomponent(samochód.getSilnik(), silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField);
        obrotyTextField.setText(String.valueOf(samochód.getSilnik().getObroty()));

        pokazKomponent(samochód.getSprzęgło(), sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField);
        if (samochód.getSprzęgło().isWciśnięte()) {
            sprzegloStanTextField.setText("wciśnięte");
        } else {
            sprzegloStanTextField.setText("zwolnione");
        }

        carImageView.setVisible(true);
        carImageView.setTranslateX(samochód.getAktPozycja().getX());
        carImageView.setTranslateY(samochód.getAktPozycja().getY());
    }
}
