package tutorial;

import output_pin.OutputPinExample;
import i2c.I2CExample;
import input_pin.InputPinExample;
import listener_pin.ListenerPinExample;
import pwm.PWMPinExample;

//import i2c.I2CExample;

public class Tutorial {

    public static void main(String[] args) throws InterruptedException {
        // OutputPinExample.run();
        // InputPinExample.run();
        // ListenerPinExample.run();
        // PWMPinExample.run();

        I2CExample.run();
    }

}
