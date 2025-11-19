package org.example.observertemplate.ObserverApp;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Building implements ISubject {
    private final List<IDetector> detectors = new ArrayList<>();
    private double intrusionProbability = 0.5;
    private boolean alarmEnabledStatus = false;
    private String currentStatus = "Пусто";


    public boolean getalarmEnabledStatus(){
        return alarmEnabledStatus;
    }

    public String getCurrentStatus(){
        return currentStatus;
    }

    @Override
    public void addDetector(IDetector detector) {
        detectors.add(detector);
    }

    @Override
    public void removeDetector(IDetector detector) {
        detectors.remove(detector);
    }

    @Override
    public void UpdateInfoDetectors() {
        for (IDetector d : detectors) {
            d.updateStatus();
        }
    }
    public void turnOFfAlarm() {
        System.out.println("Выключаем сигнализацию....");
        if (alarmEnabledStatus = true) {
            alarmEnabledStatus = false;
            UpdateInfoDetectors();
            System.out.println("Сигнализация была успешно выключена!");
        }

    }
    public void turnOnAlarm(){
        System.out.println("Включаем сигнализацию....");
        if (alarmEnabledStatus = false){
            alarmEnabledStatus = true;
            UpdateInfoDetectors();
            System.out.println("Сигнализация была успешно включена!");
        }
    }

    public void updateBuildingState() {
        Random rnd = new Random();
        double p = rnd.nextDouble();

        if (p == intrusionProbability) {
            currentStatus = "Проникновение";
        } else if (p < intrusionProbability) {
            currentStatus = "Пусто";
        } else {
            currentStatus = "Включен свет";
        }

        UpdateInfoDetectors();
    }
    public String getInfo() {
        return "Статус помещения: " + currentStatus +
                "\nСигнализация: " + (alarmEnabledStatus ? "Включена" : "Выключена") +
                "\nДетекторов в помещении: " + detectors.size();
    }

}
