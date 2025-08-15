package igor;

import robocode.*;
import java.awt.Color;
import static robocode.util.Utils.normalRelativeAngleDegrees;

public class Robograzi extends Robot
{
    int dist = 50; 

    
    public void run() {
     
        setBodyColor(Color.orange);
        setGunColor(Color.orange);
        setRadarColor(Color.red);
        setScanColor(Color.red);
        setBulletColor(Color.red);

        
        while (true) {
            turnGunRight(5);
        }
    }

   
    public void onScannedRobot(ScannedRobotEvent e) {
       
        if (e.getDistance() < 50 && getEnergy() > 50) {
            fire(3);
        }
        else {
            fire(1);
        }
       
        scan();
    }

   
    public void onHitByBullet(HitByBulletEvent e) {
       
        turnRight(normalRelativeAngleDegrees(90 - (getHeading() - e.getHeading())));
        ahead(dist);
        dist *= -1;
        scan();
    }

   
    public void onHitRobot(HitRobotEvent e) {
   
        double turnGunAmt = normalRelativeAngleDegrees(e.getBearing() + getHeading() - getGunHeading());
        turnGunRight(turnGunAmt);
        fire(3);
    }
}