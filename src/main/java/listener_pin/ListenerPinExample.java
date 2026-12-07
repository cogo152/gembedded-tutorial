// package listener_pin;

// import com.comert.gembedded.api.ApplicationContextFactory;
// import com.comert.gembedded.api.device.gpio.*;

// class CallBack implements ListenerCallBack {

//     private boolean risingOccurred;
//     private boolean fallingOccurred;
//     private boolean timeoutOccurred;

//     private long timeStamp;
//     private int sequenceNumber;

//     @Override
//     public void onFallingEdge(long timeStamp, int sequenceNumber) {
//         fallingOccurred = true;
//         this.timeStamp = timeStamp;
//         this.sequenceNumber = sequenceNumber;
//     }

//     @Override
//     public void onRisingEdge(long timeStamp, int sequenceNumber) {
//         risingOccurred = true;
//         this.timeStamp = timeStamp;
//         this.sequenceNumber = sequenceNumber;
//     }

//     @Override
//     public void onTimeout() {
//         timeoutOccurred = true;
//     }

//     public boolean isFallingOccurred() {
//         final var occurred = fallingOccurred;
//         fallingOccurred = false;
//         return occurred;
//     }

//     public boolean isRisingOccurred() {
//         final var occurred = risingOccurred;
//         risingOccurred = false;
//         return occurred;
//     }

//     public boolean isTimeoutOccurred() {
//         final var occurred = timeoutOccurred;
//         timeoutOccurred = false;
//         return occurred;
//     }

//     public long getTimeStamp() {
//         final var value = timeStamp;
//         timeStamp = 0;
//         return value;
//     }

//     public int getSequenceNumber() {
//         final var value = sequenceNumber;
//         sequenceNumber = 0;
//         return value;
//     }
// }

// public class ListenerPinExample {

//     public static void run() {

//         final var deviceContext = ApplicationContextFactory.getDeviceContextInstance();

//         try {
//             deviceContext.setupDevice();

//             System.out.println(deviceContext.getDeviceName());

//             final var triggerPin = Pin.GPIO_21;
//             final var listenerPin = Pin.GPIO_20;
//             final var callBack = new CallBack();

//             final var timeout = 100;

//             final var gpioFactory = deviceContext.getGPIOFactoryInstance();

//             final var trigger = gpioFactory.createOutputPin(
//                     OutputPinConfigurator
//                             .getBuilder()
//                             .pin(triggerPin)
//                             .initialPinLevel(PinLevel.LOW)
//                             .build());

//             final var listener = gpioFactory.createListenerPin(
//                     ListenerPinConfigurator
//                             .getBuilder()
//                             .pin(listenerPin)
//                             .pinPullUpDown(PinPullUpDown.NONE)
//                             .pinEvent(PinEvent.BOTH_EDGES)
//                             .callBack(callBack)
//                             .build());

//             trigger.open();
//             listener.open();

//             for (int i = 0; i < 10; i++) {
//                 System.out.println("***RISING***");

//                 trigger.setPin();
//                 listener.readPinEvent(timeout);

//                 System.out.println("Is rising occurred : " + callBack.isRisingOccurred());
//                 System.out.println("Is falling occurred : " + callBack.isFallingOccurred());
//                 System.out.println("Is timeout occurred : " + callBack.isTimeoutOccurred());
//                 System.out.println("Timestamp : " + callBack.getTimeStamp());
//                 System.out.println("SequenceNumber : " + callBack.getSequenceNumber());

//                 System.out.println("***FALLING***");

//                 trigger.clearPin();
//                 listener.readPinEvent(timeout);

//                 System.out.println("Is rising occurred : " + callBack.isRisingOccurred());
//                 System.out.println("Is falling occurred : " + callBack.isFallingOccurred());
//                 System.out.println("Is timeout occurred : " + callBack.isTimeoutOccurred());
//                 System.out.println("Timestamp : " + callBack.getTimeStamp());
//                 System.out.println("SequenceNumber : " + callBack.getSequenceNumber());

//                 System.out.println("***TIMEOUT***");

//                 listener.readPinEvent(timeout);

//                 System.out.println("Is rising occurred : " + callBack.isRisingOccurred());
//                 System.out.println("Is falling occurred : " + callBack.isFallingOccurred());
//                 System.out.println("Is timeout occurred : " + callBack.isTimeoutOccurred());
//                 System.out.println("Timestamp : " + callBack.getTimeStamp());
//                 System.out.println("SequenceNumber : " + callBack.getSequenceNumber());

//                 System.out.println();
//                 Thread.sleep(500);
//             }

//             trigger.close();
//             listener.close();
//         } catch (Exception throwable) {
//             throwable.printStackTrace();
//         } finally {
//             deviceContext.shutdownDevice();
//         }
//     }
// }