package io.jfxdevelop.lab4_hard;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    private LineChart<Number, Number> lineChart;

    @FXML
    private NumberAxis xAxis;

    @FXML
    private NumberAxis yAxis;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Настройка осей
        xAxis.setLabel("x");
        yAxis.setLabel("y");

        // Создание серии данных
        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName("y = sin(x)");

        // Генерация точек для графика (от -2π до 2π)
        double step = 0.1;
        for (double x = -2 * Math.PI; x <= 2 * Math.PI; x += step) {
            double y = Math.sin(x);
            series.getData().add(new XYChart.Data<>(x, y));
        }

        // Добавление серии на график
        lineChart.getData().add(series);

        // Опционально: установка диапазона осей
        xAxis.setLowerBound(-2 * Math.PI);
        xAxis.setUpperBound(2 * Math.PI);
        yAxis.setLowerBound(-1.5);
        yAxis.setUpperBound(1.5);
    }
}