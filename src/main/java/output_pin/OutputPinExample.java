package output_pin;

import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceConfigurationException;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.DeviceIOException;
import com.comert.gembedded.api.device.gpio.*;

public class OutputPinExample {

    public static void run() {
        try (DeviceContext deviceContext = ApplicationContextFactory.getDeviceContext()) {
            deviceContext.open();
            System.out.println(deviceContext.getDeviceName());

            try (GPIOFactory gpioFactory = deviceContext.getGPIOFactory()) {
                gpioFactory.open();

                final var outputPin = Pin.GPIO_21;
                try (OutputPin writer = gpioFactory.createOutputPin(
                        OutputPinConfigurator
                                .getBuilder()
                                .pin(outputPin)
                                .initialPinLevel(PinLevel.LOW)
                                .build())) {
                    writer.open();

                    for (int i = 0; i < 10; i++) {
                        writer.setPin();
                        Thread.sleep(500);
                        writer.clearPin();
                        Thread.sleep(500);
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
