
import information.user;

import java.sql.*;
import javax.swing.*;
import java.awt.*;

public class main {
    public static final int WINDOW_WIDTH = 512;
    public static final int WINDOW_HEIGHT = 768;
    public static final Object MAIN_LOCK = new Object();
    public static final boolean flag = false;
    public static final int mark = 0;
    public static dao D = new dao();
    public static user person = new user();

    public static void main(String[] args) throws ClassNotFoundException,SQLException {


        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        JFrame frame = new JFrame("外卖系统");
        frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setResizable(false);
        //设置窗口的大小和位置,居中放置
        frame.setBounds(((int) screenSize.getWidth() - WINDOW_WIDTH) / 2, 0,
                WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        start begin = new start();
        frame.setContentPane(begin.getMainPanel());
        frame.setVisible(true);
        synchronized (MAIN_LOCK) {
            while (begin.getMainPanel().isVisible()) {
                // 主线程等待菜单面板关闭
                try {
                    MAIN_LOCK.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        frame.remove(begin.getMainPanel());
        System.out.println(person.gettype());
        if(person.gettype() == 1){
            users stu = new users();
            frame.setContentPane(stu.getMainPanel());
            frame.setVisible(true);
            synchronized (MAIN_LOCK) {
                while (stu.getMainPanel().isVisible()) {
                    // 主线程等待菜单面板关闭
                    try {
                        MAIN_LOCK.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }else if(person.gettype() == 2){
            seller sel = new seller();
            frame.setContentPane(sel.getMainPanel());
            frame.setVisible(true);
            synchronized (MAIN_LOCK) {
                while (sel.getMainPanel().isVisible()) {
                    // 主线程等待菜单面板关闭
                    try {
                        MAIN_LOCK.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }else if(person.gettype() == 3){
            canteen cant = new canteen();
            frame.setContentPane(cant.getMainPanel());
            frame.setVisible(true);
            synchronized (MAIN_LOCK) {
                while (cant.getMainPanel().isVisible()) {
                    // 主线程等待菜单面板关闭
                    try {
                        MAIN_LOCK.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        frame.setVisible(false);
        return;
    }
}
