package com.fxui;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import java.time.LocalDateTime;
import java.util.HashMap;

import com.fxui.util.GetUser;

public class WorkoutChartController {

    @FXML
    private BarChart<Number, Number> barChart;

    @FXML
    private NumberAxis xAxis;

    @FXML
    private NumberAxis yAxis;

    public void initialize(){
        xAxis.setLabel("Dager");
        yAxis.setLabel("Minutter");

        HashMap<LocalDateTime, Integer> workoutData = GetUser.getUser().getLast30DaysWorkouts();

        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        for (int i = 0; i < 30; i++){
            LocalDateTime date = LocalDateTime.now().minusDays(i);
            int duration = workoutData.get(date);
            series.getData().add(new XYChart.Data<>(30-i, duration));
        }
        barChart.getData().add(series);
    }
    public void updateChart(){
        HashMap<LocalDateTime, Integer> workoutData = GetUser.getUser().getLast30DaysWorkouts();
        XYChart.Series<Number, Number> series = new XYChart.Series<>();

        for (int i = 0; i < 30; i++){
            LocalDateTime date = LocalDateTime.now().minusDays(i);
            int duration = workoutData.get(date);
            series.getData().add(new XYChart.Data<>(30-i, duration));
        }
        barChart.getData().add(series);

    }
}
