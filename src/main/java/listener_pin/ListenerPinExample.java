package listener_pin;

import com.comert.gembedded.api.ApplicationContextFactory;
import com.comert.gembedded.api.device.DeviceContext;
import com.comert.gembedded.api.device.DeviceIOException;
import com.comert.gembedded.api.device.gpio.*;

class CallBack implements ListenerCallBack {

    private boolean risingOccurred;
    private boolean fallingOccurred;
    private boolean timeoutOccurred;

    private long timeStamp;
    private int sequenceNumber;

    @Override
    public void onFallingEdge(long timeStamp, int sequenceNumber) {
        fallingOccurred = true;
        this.timeStamp = timeStamp;
        this.sequenceNumber = sequenceNumber;
    }

    @Override
    public void onRisingEdge(long timeStamp, int sequenceNumber) {
        risingOccurred = true;
        this.timeStamp = timeStamp;
        this.sequenceNumber = sequenceNumber;
    }

    @Override
    public void onTimeout() {
        timeoutOccurred = true;
    }

    public boolean isFallingOccurred() {
        final var occurred = fallingOccurred;
        fallingOccurred = false;
        return occurred;
    }

    public boolean isRisingOccurred() {
        final var occurred = risingOccurred;
        risingOccurred = false;
        return occurred;
    }

    public boolean isTimeoutOccurred() {
        final var occurred = timeoutOccurred;
        timeoutOccurred = false;
        return occurred;
    }

    public long getTimeStamp() {
        final var value = timeStamp;
        timeStamp = 0;
        return value;
    }

    public int getSequenceNumber() {
        final var value = sequenceNumber;
        sequenceNumber = 0;
        return value;
    }
}

public class ListenerPinExample {

    public static void run() {

        final var deviceContext = ApplicationContextFactory.getDeviceContextInstance();

        try {
            deviceContext.setupDevice();

            final var triggerPin = Pin.PIN_20;
            final var listenerPin = Pin.PIN_21;
            final var callBack = new CallBack();

            final var timeout = 100;

            final var gpioFactory = deviceContext.getGPIOFactoryInstance();

            final var trigger = gpioFactory.createOutputPin(
                    OutputPinConfigurator
                            .getBuilder()
                            .pin(triggerPin)
                            .initialPinLevel(PinLevel.PINLEVEL_LOW)
                            .build());

            final var listener = gpioFactory.createListenerPin(
                    ListenerPinConfigurator
                            .getBuilder()
                            .pin(listenerPin)
                            .pinPullUpDown(PinPullUpDown.PINPULLUPDOWN_NONE)
                            .pinEvent(PinEvent.PINEVENT_BOTH_EDGES)
                            .callBack(callBack)
                            .build());

            trigger.open();
            listener.open();

            System.out.println();
            System.out.println("***STARTED***");

            // Rising edge test
            System.out.println();
            System.out.println("***TRIG RISING***");

            trigger.write(PinLevel.PINLEVEL_HIGH);
            listener.waitForEvent(timeout);

            System.out.println(
                    "Is rising occurred : " + callBack.isRisingOccurred()
                            + ", Timestamp : " + callBack.getTimeStamp()
                            + ", SequenceNumber : " + callBack.getSequenceNumber());

            System.out.println(
                    "Is falling occurred : " + callBack.isFallingOccurred());

            System.out.println(
                    "Is timeout occurred : " + callBack.isTimeoutOccurred());

            // Falling edge test
            System.out.println();
            System.out.println("***TRIG FALLING***");

            trigger.write(PinLevel.PINLEVEL_LOW);
            listener.waitForEvent(timeout);

            System.out.println(
                    "Is falling occurred : " + callBack.isFallingOccurred()
                            + ", Timestamp : " + callBack.getTimeStamp()
                            + ", SequenceNumber : " + callBack.getSequenceNumber());

            System.out.println(
                    "Is rising occurred : " + callBack.isRisingOccurred());

            System.out.println(
                    "Is timeout occurred : " + callBack.isTimeoutOccurred());

            // Timeout test
            System.out.println();
            System.out.println("***TIMEOUT***");

            listener.waitForEvent(timeout);

            System.out.println(
                    "Is timeout occurred : " + callBack.isTimeoutOccurred());

            System.out.println(
                    "Is rising occurred : " + callBack.isRisingOccurred());

            System.out.println(
                    "Is falling occurred : " + callBack.isFallingOccurred());

            trigger.close();
            listener.close();

            System.out.println();
            System.out.println("***STOPPED***");

        } catch (Exception throwable) {
            throwable.printStackTrace();
        } finally {
            deviceContext.shutdownDevice();
        }
    }
}