package bank_sampah;

import javax.swing.*;
import java.util.Timer;
import java.util.TimerTask;

public class SessionManager {

    private static Timer timer;

    public static void startSession() {

        if(timer != null){
            timer.cancel();
        }

        timer = new Timer();

        timer.schedule(
                new TimerTask() {

                    @Override
                    public void run() {
                        JOptionPane.showMessageDialog(null, "Session Timeout"
                        );

                        System.exit(0);
                    }

                },
                300000
        ); // 5 menit
    }

    public static void refresh() {

        startSession();
    }
}