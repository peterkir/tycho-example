package com.example.bundle;

import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.common.MqttException;

public final class ExampleBundle {

    private ExampleBundle() throws MqttException {
    	new MqttClient(null, null);
    }

    public static String id() {
        return "com.example.bundle";
    }
}