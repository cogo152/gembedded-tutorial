package output_pin;

import com.comert.gembedded.api.ApplicationContextException;
import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.gpio.*;

public class OutputPinExample {

    public static void run() throws InterruptedException {
        try (DeviceContext deviceContext = ApplicationContextFactory.getDeviceContextInstance()) {

            deviceContext.setUp();

            System.out.println(deviceContext.getDeviceName());

            final var outputPin = Pin.GPIO_21;

            GPIOFactory gpioFactory = deviceContext.getGPIOFactoryInstance();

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

                // writer.close();
            }

            // deviceContext.shutDown();
        } catch (ApplicationContextException e) {
            e.printStackTrace();
        }
    }
}
