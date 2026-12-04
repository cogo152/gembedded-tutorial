package output_pin;

import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.DeviceIOException;
import com.comert.gembedded.api.device.gpio.*;

public class OutputPinExample {

    public static void run() throws InterruptedException {

        DeviceContext deviceContext = ApplicationContextFactory.getDeviceContextInstance();

        try {
            deviceContext.setupDevice();

            final var outputPin = Pin.PIN_21;
            GPIOFactory gpioFactory = deviceContext.getGPIOFactoryInstance();
            OutputPin writer = gpioFactory.createOutputPin(
                    OutputPinConfigurator
                            .getBuilder()
                            .pin(outputPin)
                            .initialPinLevel(PinLevel.PINLEVEL_LOW)
                            .build());

            for (int i = 0; i < 5; i++) {
                writer.write(PinLevel.PINLEVEL_HIGH);
                Thread.sleep(100);
                writer.write(PinLevel.PINLEVEL_LOW);
                Thread.sleep(100);
            }

        } catch (DeviceIOException throwable) {
            throwable.printStackTrace();
        } finally {
            deviceContext.shutdownDevice();
        }
    }
}
