package a_errorControl;

import java.awt.SystemTray;
import java.awt.Toolkit;
import java.awt.TrayIcon;

public class Tray_1 {

	public static void main(String[] args) {
		SystemTray tray = SystemTray.getSystemTray();
		TrayIcon trayIcon = new TrayIcon(Toolkit.getDefaultToolkit().getImage("Home.png"));
		try {
			tray.add(trayIcon);
			trayIcon.displayMessage("TrayIcon", "환영합니다", TrayIcon.MessageType.INFO);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}