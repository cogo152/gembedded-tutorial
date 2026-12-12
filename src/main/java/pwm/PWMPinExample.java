package pwm;

import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceConfigurationException;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.DeviceIOException;
import com.comert.gembedded.api.device.gpio.Pin;
import com.comert.gembedded.api.device.pwm.*;

public class PWMPinExample {

    public static void run() {
        try (DeviceContext deviceContext = ApplicationContextFactory.getDeviceContext()) {
            deviceContext.open();
            System.out.println(deviceContext.getDeviceName());

            try (PWMFactory pwmFactory = deviceContext.getPWMFactory()) {
                pwmFactory.open();

                final var pwmOutputPin = Pin.GPIO_12;
                // final var pwmOutputPin = Pin.GPIO_13;
                try (PWMOutputPin waver = pwmFactory.createPWMOutputPin(
                        PWMOutputPinConfigurator
                                .getBuilder()
                                .pin(pwmOutputPin)
                                .build())) {
                    waver.open();

                    // Minimum -> Maximum
                    for (int i = 0; i <= 10; i++) {
                        waver.setPinWaveForm(20000000L, 500000L + i * 200000L, 0L);
                        Thread.sleep(1000);
                    }

                    // Maximum -> Minimum
                    for (int i = 9; i >= 0; i--) {
                        waver.setPinWaveForm(20000000L, 500000L + i * 200000L, 0L);
                        Thread.sleep(1000);
                    }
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
