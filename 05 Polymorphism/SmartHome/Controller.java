package SmartHome;
import java.util.List;
import java.util.ArrayList;

public class Controller {
    
    // arraylist of SmartDevice
    private List<SmartDevice> devices;

    // constructor
    public Controller(){
        devices = new ArrayList<>();
    }


    // method to add device
    public void addDevice(SmartDevice device){
        devices.add(device);
    }

    // method to turn on all devices
    public void turnOnAllDevices(){
        for(SmartDevice sd : devices){
            sd.turnOn();
        }
    }

    // method to control TV
    public void controlTV(SmartDevice deviceName, int channel){
        
        if(deviceName instanceof SmartTV){
            // means the device passed is SamrtTV
            SmartTV tv;

            // // now find it in array list
            // for(SmartDevice sd : devices){
            //     if(sd == deviceName){
            //         // as we find the passed TV, we'll downcast it
            //         tv = (SmartTV)sd;

            //         tv.changeChannel(45);// doing this here, the draw bback of doing outside is what if you do not find tv
            //         break;
            //     }
            // }

            
            tv = (SmartTV)deviceName;
            tv.changeChannel(channel);
        }
        else{
            System.out.println(deviceName + " is not available.");
        }
                
    }

    // method to dim lights
    public void dimLights(SmartDevice deviceName, int level){
        
        if(deviceName instanceof SmartLight){
            SmartLight light = (SmartLight)deviceName;

            light.setBrightness(level);

            
        }
    }

    // method for nightMode feature
    /*
     * Turns off all TVs
     * Sets all lights to 20% brightness with "warm white" color
     * Sets thermostat to 22°C in "auto" mode
     * Sets all speakers to volume 10
     */
    
    public void nightMode(){
        for(SmartDevice sd : devices){
            if(sd instanceof SmartTV){
                sd.turnOff();
            }
            else if(sd instanceof SmartLight){
                SmartLight light = (SmartLight)sd;
                light.setBrightness(20);
                light.setColor("warm white");
            }
            else if(sd instanceof SmartSpeaker){
                SmartSpeaker speaker = (SmartSpeaker)sd;
                speaker.adjustVolume(10);
            }
        }
    }

}
