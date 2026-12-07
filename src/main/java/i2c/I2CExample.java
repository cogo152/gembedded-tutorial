// package i2c;

// import com.comert.gembedded.api.ApplicationContextFactory;
// import com.comert.gembedded.api.ApplicationException;
// import com.comert.gembedded.api.device.DeviceContext;
// import com.comert.gembedded.api.device.gpio.Pin;
// import com.comert.gembedded.device.component.LCD1602;

// public class I2CExample {

//     public static void run() throws InterruptedException {
//         try (DeviceContext deviceContext = ApplicationContextFactory.getDeviceContextInstance()) {

//             deviceContext.setUp();

//             System.out.println(deviceContext.getDeviceName());

//             try (LCD1602 lcd1602 = new LCD1602((byte) 0x27, Pin.GPIO_2, Pin.GPIO_3)) {
//                 lcd1602.open();

//                 for (int i = 0; i < 5; i++) {
//                     lcd1602.display("Akin Comert", 1);
//                     Thread.sleep(1000);
//                     lcd1602.display("           ", 1);
//                     Thread.sleep(1000);
//                     lcd1602.display("Akin Comert", 1);
//                     Thread.sleep(1000);
//                     lcd1602.display("kin Comert ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("in Comert  ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("n Comert   ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display(" Comert    ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("Comert     ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("omert      ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("mert       ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("ert        ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("rt         ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("t          ", 1);
//                     Thread.sleep(100);
//                     lcd1602.display("           ", 1);
//                     Thread.sleep(100);
//                 }
//                 lcd1602.close();
//             }

//             // deviceContext.shutDown();
//         } catch (ApplicationException e) {
//             e.printStackTrace();
//         }

//     }
// }
