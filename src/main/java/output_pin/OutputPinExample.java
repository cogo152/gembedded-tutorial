package output_pin;

import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.gpio.*;

public class OutputPinExample {

    public static void run() throws InterruptedException {

        DeviceContext deviceContext = ApplicationContextFactory.getDeviceContextInstance();

        try {
            deviceContext.setupDevice();

            System.out.println(deviceContext.getDeviceName());

            final var outputPin = Pin.GPIO_21;

            GPIOFactory gpioFactory = deviceContext.getGPIOFactoryInstance();

            OutputPin writer = gpioFactory.createOutputPin(
                    OutputPinConfigurator
                            .getBuilder()
                            .pin(outputPin)
                            .initialPinLevel(PinLevel.LOW)
                            .build());

            writer.open();

            for (int i = 0; i < 10; i++) {
                writer.setPin();
                Thread.sleep(500);
                writer.clearPin();
                Thread.sleep(500);
            }

            writer.close();
        } catch (Exception throwable) {
            throwable.printStackTrace();
        } finally {
            deviceContext.shutdownDevice();
        }
    }
}
