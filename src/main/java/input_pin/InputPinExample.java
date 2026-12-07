// package input_pin;

// import com.comert.gembedded.api.ApplicationContextFactory;
// import com.comert.gembedded.api.device.DeviceContext;
// import com.comert.gembedded.api.device.gpio.*;

// public class InputPinExample {

//     public static void run() throws InterruptedException {

//         DeviceContext deviceContext = ApplicationContextFactory.getDeviceContextInstance();

//         try {
//             deviceContext.setupDevice();

//             System.out.println(deviceContext.getDeviceName());

//             final var outputPin = Pin.GPIO_21;
//             final var inputPin = Pin.GPIO_20;

//             GPIOFactory gpioFactory = deviceContext.getGPIOFactoryInstance();

//             OutputPin writer = gpioFactory.createOutputPin(
//                     OutputPinConfigurator
//                             .getBuilder()
//                             .pin(outputPin)
//                             .initialPinLevel(PinLevel.LOW)
//                             .build());

//             InputPin reader = gpioFactory.createInputPin(
//                     InputPinConfigurator
//                             .getBuilder()
//                             .pin(inputPin)
//                             .pinPullUpDown(PinPullUpDown.NONE)
//                             .build());

//             writer.open();
//             reader.open();

//             for (int i = 0; i < 10; i++) {
//                 writer.setPin();
//                 System.out.println(reader.readPin().getText());
//                 Thread.sleep(500);
//                 writer.clearPin();
//                 System.out.println(reader.readPin().getText());
//                 Thread.sleep(500);
//             }

//             reader.close();
//             writer.close();
//         } catch (Exception throwable) {
//             throwable.printStackTrace();
//         } finally {
//             deviceContext.shutdownDevice();
//         }
//     }
// }
