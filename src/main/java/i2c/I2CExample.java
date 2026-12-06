package i2c;

import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.gpio.Pin;
import com.comert.gembedded.device.component.LCD1602;

public class I2CExample {

    public static void run() throws InterruptedException {

        DeviceContext deviceContext = ApplicationContextFactory.getDeviceContextInstance();
        try {
            deviceContext.setupDevice();

            System.out.println(deviceContext.getDeviceName());

            LCD1602 lcd1602 = new LCD1602((byte) 0x27, Pin.GPIO_2, Pin.GPIO_3);

            lcd1602.open();

            lcd1602.display("Akin", 1);
            lcd1602.display("Cömert", 2);
            Thread.sleep(5000);

            lcd1602.display("Seni", 1);
            lcd1602.display("Seviyorum", 2);
            Thread.sleep(5000);

            lcd1602.close();
        } catch (Exception throwable) {
            throwable.printStackTrace();
        } finally {
            deviceContext.shutdownDevice();
        }

    }
}
