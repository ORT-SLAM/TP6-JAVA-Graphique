package sio.tp6.controllers;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import org.springframework.stereotype.Component;
import java.net.URL;
import java.util.ResourceBundle;

@Component
public class TP6Controller implements Initializable {


    @FXML
    private Button cmdGraph1;
    @FXML
    private Button cmdGraph2;
    @FXML
    private Button cmdGraph3;
    @FXML
    private Button cmdGraph4;
    @FXML
    private AnchorPane apGraph1;
    @FXML
    private AnchorPane apGraph2;
    @FXML
    private AnchorPane apGraph3;
    @FXML
    private AnchorPane apGraph4;
    @FXML
    private Label lblTitre;
    @FXML
    private LineChart graph1;
    @FXML
    private PieChart graph2;
    @FXML
    private BarChart graph3;
    @FXML
    private BarChart graph4;

    public TP6Controller()
    {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        lblTitre.setText("TP6 : Graphique n°1");
        apGraph1.toFront();
        Graphique1();
    }

    @FXML
    public void menuClicked(Event event)  {
        if(event.getSource() == cmdGraph1)
        {
            lblTitre.setText("TP6 : Graphique n°1");
            apGraph1.toFront();
            Graphique1();
        }
        if(event.getSource() == cmdGraph2)
        {
            lblTitre.setText("TP6 : Graphique n°2");
            apGraph2.toFront();


        }
        if(event.getSource() == cmdGraph3)
        {
            lblTitre.setText("TP6 : Graphique n°3");
            apGraph3.toFront();



        }
        if(event.getSource() == cmdGraph4)
        {
            lblTitre.setText("TP6 : Graphique n°4");
            apGraph4.toFront();


        }
    }

    public void Graphique1()
    {

    }
}