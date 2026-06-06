package com.example.kafka_consumer_vehicle_speed_mock;

import com.fazecast.jSerialComm.SerialPort;
import org.springframework.stereotype.Service;

import java.io.OutputStream;

@Service
public class ArduinoService {

    private final SerialPort serialPort;

    public ArduinoService() {
        serialPort =
                SerialPort.getCommPort(
                        "/dev/cu.usbserial-130");
        serialPort.setBaudRate(9600);
        serialPort.openPort();
    }

    public void triggerAlert() {
        try {
            OutputStream os =
                    serialPort.getOutputStream();
            os.write("ALERT\n".getBytes());
            os.flush();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}