package pwm;

import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceConfigurationException;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.DeviceIOException;
import com.comert.gembedded.api.device.gpio.Pin;
import com.comert.gembedded.api.device.pwm.*;
import com.comert.gembedded.device.component.MS24;

public class PWMPinExample {

    public static void run() {
        try (DeviceContext deviceContext = ApplicationContextFactory.getDeviceContext()) {
            deviceContext.open();
            System.out.println(deviceContext.getDeviceName());

            try (PWMFactory pwmFactory = deviceContext.getPWMFactory()) {
                pwmFactory.open();

                final var pwmOutputPin = Pin.GPIO_12;
                // final var pwmOutputPin = Pin.GPIO_13;
                try (MS24 ms24 = new MS24(pwmFactory, pwmOutputPin)) {
                    ms24.open();

                    ms24.setDegree(0);
                    Thread.sleep(2000);

                    for (int i = 0; i <= 10; i++) {
                        ms24.setDegree(i * 27);
                        Thread.sleep(1000);
                    }

                    ms24.setDegree(0);
                    Thread.sleep(2000);
                }
            }
        } catch (DeviceConfigurationException e) {
            e.printStackTrace();
        } catch (DeviceIOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
