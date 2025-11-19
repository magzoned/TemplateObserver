package org.example.observertemplate.ObserverApp;

public class InfraredDetector implements IDetector {
    protected double sensitiveArea =  0.7;
    protected int roomNumber;



    @Override
    public void updateStatus(){

    }

    @Override
    public String getInfo(){
        return  null;
    }
}
