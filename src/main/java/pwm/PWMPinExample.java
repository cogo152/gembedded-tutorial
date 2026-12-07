// package pwm;

// import com.comert.gembedded.api.ApplicationContextFactory;
// import com.comert.gembedded.api.device.DeviceContext;
// import com.comert.gembedded.api.device.gpio.Pin;
// import com.comert.gembedded.api.device.pwm.*;

// public class PWMPinExample {

//     public static void run() throws InterruptedException {

//         DeviceContext deviceContext = ApplicationContextFactory.getDeviceContextInstance();
//         try {
//             deviceContext.setupDevice();

//             System.out.println(deviceContext.getDeviceName());

//             final var pwmOutputPin = Pin.GPIO_12;
//             //final var pwmOutputPin = Pin.GPIO_13;

//             PWMFactory pwmFactory = deviceContext.getPWMFactoryInstance();

//             PWMOutputPin waver = pwmFactory.createPWMOutputPin(
//                     PWMOutputPinConfigurator
//                             .getBuilder()
//                             .pin(pwmOutputPin)
//                             .build());

//             waver.open();

//             // Minimum -> Maximum
//             for (int i = 0; i <= 10; i++) {
//                 waver.setPinWaveForm(20000000L, 500000L + i * 200000L, 0L);
//                 Thread.sleep(1000);
//             }

//             // Maximum -> Minimum
//             for (int i = 9; i >= 0; i--) {
//                 waver.setPinWaveForm(20000000L, 500000L + i * 200000L, 0L);
//                 Thread.sleep(1000);
//             }

//             waver.close();
//         } catch (Exception throwable) {
//             throwable.printStackTrace();
//         } finally {
//             deviceContext.shutdownDevice();
//         }
//     }

// }
