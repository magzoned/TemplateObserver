package org.example.observertemplate.ObserverApp;

public class MotionDetector implements IDetector {
    protected boolean roomStatus;
    public Building building;
    public boolean detectorAlarmStatus = false;




    public void useAlarm(){
        System.out.println("Проверяем статус сигнализации....");
        if (building.getalarmEnabledStatus()) {
            detectorAlarmStatus = true;
            System.out.println("Внимаем запускается ТРЕВОГА!!!");
        }
        else {
            System.out.println("Сигнализация выключена, сигнал тревоги отклонён!");
        }
    }

    public void turnOnLight() throws InterruptedException {
        System.out.println("Проверяем статус сигнализации, ожидайте....");
        Thread.sleep(5000);

    }




    @Override
    public void updateStatus(){
        System.out.println("Обновляем статус помещения....");
        System.out.println("Cтатус помещения: " + building.getCurrentStatus());
    }

    @Override
    public String getInfo(){
        return null;
    }
}

