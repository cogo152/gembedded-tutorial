package i2c;

import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceConfigurationException;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.DeviceIOException;
import com.comert.gembedded.api.device.gpio.Pin;
import com.comert.gembedded.api.device.i2c.I2CSlaveFactory;
import com.comert.gembedded.device.component.AD5272;
import com.comert.gembedded.device.component.LCD1602;

public class I2CExample {

    public static void run() {
        try (DeviceContext deviceContext = ApplicationContextFactory.getDeviceContext()) {
            deviceContext.open();
            System.out.println(deviceContext.getDeviceName());

            try (I2CSlaveFactory i2cSlaveFactory = deviceContext.getI2CSlaveFactory()) {
                i2cSlaveFactory.open();

                final var sdaPin = Pin.GPIO_2;
                final var sclPin = Pin.GPIO_3;
                // run_AD5272(i2cSlaveFactory, sdaPin, sclPin);
                run_LCD1602(i2cSlaveFactory, sdaPin, sclPin);
            }
        } catch (DeviceConfigurationException e) {
            e.printStackTrace();
        } catch (DeviceIOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void run_AD5272(final I2CSlaveFactory i2cSlaveFactory, Pin sdaPin, Pin sclPin)
            throws DeviceConfigurationException, DeviceIOException, InterruptedException {
        try (AD5272 ad5272 = new AD5272(i2cSlaveFactory, (byte) 0x2e, sdaPin, sclPin)) {
            ad5272.open();

            for (int i = 0; i < 1; i++) {
                ad5272.setTemperature(-21.0);
                Thread.sleep(5000);
                ad5272.setTemperature(49.9);
                Thread.sleep(5000);
            }
        }
    }

    private static void run_LCD1602(final I2CSlaveFactory i2cSlaveFactory, Pin sdaPin, Pin sclPin)
            throws DeviceConfigurationException, DeviceIOException, InterruptedException {
        try (LCD1602 lcd1602 = new LCD1602(i2cSlaveFactory, (byte) 0x27, sdaPin, sclPin)) {
            lcd1602.open();

            for (int i = 0; i < 5; i++) {
                lcd1602.display("Akin Comert", 1);
                Thread.sleep(1000);
                lcd1602.display("           ", 1);
                Thread.sleep(1000);
                lcd1602.display("Akin Comert", 1);
                Thread.sleep(1000);
                lcd1602.display("kin Comert ", 1);
                Thread.sleep(100);
                lcd1602.display("in Comert ", 1);
                Thread.sleep(100);
                lcd1602.display("n Comert ", 1);
                Thread.sleep(100);
                lcd1602.display(" Comert ", 1);
                Thread.sleep(100);
                lcd1602.display("Comert ", 1);
                Thread.sleep(100);
                lcd1602.display("omert ", 1);
                Thread.sleep(100);
                lcd1602.display("mert ", 1);
                Thread.sleep(100);
                lcd1602.display("ert ", 1);
                Thread.sleep(100);
                lcd1602.display("rt ", 1);
                Thread.sleep(100);
                lcd1602.display("t ", 1);
                Thread.sleep(100);
                lcd1602.display(" ", 1);
                Thread.sleep(100);
            }
        }
    }

}