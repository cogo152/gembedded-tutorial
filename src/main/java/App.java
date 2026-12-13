import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceConfigurationException;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.DeviceIOException;
import com.comert.gembedded.api.device.gpio.Pin;
import com.comert.gembedded.component.device.i2c.LCD1602;

public class App {

    public static void main(String[] args) {

        try (DeviceContext deviceContext = ApplicationContextFactory.getDeviceContext()) {
            deviceContext.open();

            LCD1602 lcd1602 = new LCD1602(deviceContext.getI2CSlaveFactory(), (byte) 0x27, Pin.GPIO_2, Pin.GPIO_3);

            lcd1602.enable();

            lcd1602.display("Hello World", 1);
            lcd1602.display("Akin Comert", 2);

            lcd1602.disable();

        } catch (DeviceConfigurationException e) {
            e.printStackTrace();
        } catch (DeviceIOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

}
