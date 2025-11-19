package org.example.observertemplate.ObserverApp;

public interface ISubject {
       void addDetector(IDetector detector);
       void removeDetector(IDetector detector);
       void UpdateInfoDetectors();

}
