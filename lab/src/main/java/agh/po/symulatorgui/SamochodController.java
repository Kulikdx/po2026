package agh.po.symulatorgui;

import agh.po.symulator.Samochód;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegów;
import agh.po.symulator.Sprzęgło;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class SamochodController {
    public TextField sprzegloNazwaTextField;
    public TextField sprzegloCenaTextField;
    public TextField sprzegloWagaTextField;
    public TextField sprzegloStanTextField;
    public Button wcisnijButton;
    public Button zwolnijButton;
    public ComboBox carComboBox;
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

    Sprzęgło sprzęgło = new Sprzęgło("Sachs", 5, 300);
    SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("ZF", 40, 2000, 6, sprzęgło);
    Silnik silnik = new Silnik("1.2", 120, 5000, 2000);
    Samochód samochód = new Samochód("Fiat", "TK4327", silnik);

    public void onWlaczButton() {
        samochód.włącz();
    }

    public void onWylaczButton() {
        samochód.wyłącz();
    }

    public void onZwiekszBiegButton(ActionEvent actionEvent) {
        try {
            skrzynia.zwiększBieg();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void onZmniejszBiegButton(ActionEvent actionEvent) {
        try {
            skrzynia.zmniejszBieg();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void onDodajGazuButton(ActionEvent actionEvent) {
        silnik.zwiększObroty();
    }

    public void onUjmijGazuButton(ActionEvent actionEvent) {
        silnik.zmniejszObroty();
    }

    public void onWcisnijButton(ActionEvent actionEvent) {
        sprzęgło.wciśnij();
    }

    public void onZwolnijButton(ActionEvent actionEvent) {
        sprzęgło.zwolnij();
    }

    private void refresh() {
        modelTextField.setText(samochód.getModel());
        predkoscTextField.setText(String.valueOf(samochód.getAktPrędkość()));
        biegTextField.setText(String.valueOf(skrzynia.getBieg()));
        obrotyTextField.setText(String.valueOf(silnik.getObroty()));
// ... pozostałe pola z okna, w tym stan sprzęgła
    }

    @FXML
    public void initialize() {
        refresh();
        carImageView.png.setImage(img);
        carImageView.setTranslateX(0);
        carImageView.setTranslateY(0);
        refresh();
    }
}
