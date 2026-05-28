import com.sun.tools.javac.Main;
import information.cante;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class start {
    private JButton Button1;
    private JPanel mainPanel;
    private JButton Button3;
    private JButton Button2;
    public start(){
        Button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = JOptionPane.showInputDialog(null,"Please enter your name\n","登录",JOptionPane.PLAIN_MESSAGE);
                String pass = JOptionPane.showInputDialog(null,"Please enter your password\n","登录",JOptionPane.PLAIN_MESSAGE);
                int id = -1;
                try {
                    id  = main.D.checkuser(name,pass);
                    main.person.setid(id);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                if(id == -1){

                    Component jPanel = null;
                    JOptionPane.showMessageDialog(jPanel, "错误", "错误",JOptionPane.WARNING_MESSAGE);
                }else{
                    System.out.println("成功登录");
                    mainPanel.setVisible(false);
                    synchronized (main.MAIN_LOCK){

                        main.MAIN_LOCK.notify();
                    }
                }
            }
        });
        Button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = JOptionPane.showInputDialog(null,"Please enter your name\n","注册",JOptionPane.PLAIN_MESSAGE);
                String pass = JOptionPane.showInputDialog(null,"Please enter your password\n","注册",JOptionPane.PLAIN_MESSAGE);
                Object[] obj2 ={ "学生", "商户", "食堂管理" };

                String s = (String) JOptionPane.showInputDialog(null,"请选择你的职业:\n", "职业", JOptionPane.PLAIN_MESSAGE, new ImageIcon("icon.png"), obj2, "足球");
                int type = -1;
                System.out.println(s);
                if(s.equals("学生")){
                    type = 1;
                }else if(s.equals("商户")){
                    type = 2;
                }else if(s.equals("食堂管理")){
                    type = 3;
                }
                String phone = JOptionPane.showInputDialog(null,"Please enter your phone\n","注册",JOptionPane.PLAIN_MESSAGE);
                try {
                    main.person.setid(main.D.get_bigestid()+1);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                main.person.setname(name);
                main.person.setPass(pass);
                main.person.setphone(phone);
                main.person.settype(type);
                try {
                    main.D.adduser(main.person);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                if(type == 2){
                    List<cante> list_can = null;
                    try {
                        list_can = main.D.select_canteen();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                    String[] options_1 = new String[list_can.size()];
                    int i = 0;
                    int canteen_id = 0;
                    for(cante ca:list_can) {
                        options_1[i] = ca.getName();
                        i++;
                    }
                    //String[] options = {};
                    //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                    Object object = JOptionPane.showInputDialog(null, "请选择食堂\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options_1, "中国");
                    //System.out.println(object);
                    for(cante ca:list_can) {
                        if(object == ca.getName()){
                            canteen_id = ca.getId();
                        }
                    }

                    String stall_name = JOptionPane.showInputDialog(null,"请注册商铺名称\n","注册",JOptionPane.PLAIN_MESSAGE);
                    String desp = JOptionPane.showInputDialog(null,"请输入商铺信息\n","注册",JOptionPane.PLAIN_MESSAGE);

                    try {
                        main.D.create_stall(main.person.getid(),canteen_id,stall_name,desp);
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }

                mainPanel.setVisible(false);
                synchronized (main.MAIN_LOCK){

                    main.MAIN_LOCK.notify();
                }
            }
        });
        Button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainPanel.setVisible(false);
                synchronized (main.MAIN_LOCK){

                    main.MAIN_LOCK.notify();
                }
            }
        });
    }
    public  JPanel getMainPanel() {
        return mainPanel;
    }

}
