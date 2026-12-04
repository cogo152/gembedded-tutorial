// package input_pin;

// import com.comert.gembedded.api.ApplicationContextFactory;
// import com.comert.gembedded.api.device.DeviceContext;
// import com.comert.gembedded.api.device.gpio.*;

// public class InputPinExample {

//     public static void run() throws InterruptedException {

//         DeviceContext deviceContext = ApplicationContextFactory.getDeviceContextInstance();
//         try {
//             deviceContext.setupDevice();

//             final var outputPin = Pin.PIN_20;
//             final var inputPin = Pin.PIN_21;

//             GPIOFactory gpioFactory = deviceContext.getGPIOFactoryInstance();

//             OutputPin writer = gpioFactory.createOutputPin(
//                     OutputPinConfigurator
//                             .getBuilder()
//                             .pin(outputPin)
//                             .initialPinLevel(PinLevel.PINLEVEL_LOW)
//                             .build());
//             InputPin reader = gpioFactory.createInputPin(
//                     InputPinConfigurator
//                             .getBuilder()
//                             .pin(inputPin)
//                             .pinPullUpDown(PinPullUpDown.PINPULLUPDOWN_NONE)
//                             .build());

//             writer.write(PinLevel.PINLEVEL_HIGH);
//             System.out.println(reader.read().getDigit());
//             Thread.sleep(1000);
//             writer.write(PinLevel.PINLEVEL_LOW);
//             System.out.println(reader.read().getDigit());

//         } catch (Throwable throwable) {
//             throwable.printStackTrace();
//             throw throwable;
//         } finally {
//             deviceContext.shutdownDevice();
//         }
//     }
// }
