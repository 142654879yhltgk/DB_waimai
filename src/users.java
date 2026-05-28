import information.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class users {
    private JButton Button1;
    private JPanel panel1;
    private JButton Button2;
    private JButton Button4;
    private JButton Button3;
    public static JFrame frame = new JFrame("订单查看");
    //public static Object LOCK = new Object();

    public users(){
        Button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<cante> list_can = null;
                try {
                    list_can = main.D.select_canteen();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options_1 = new String[list_can.size()];
                int i = 0;
                int canteen_id = 0;
                for(cante name:list_can) {
                    options_1[i] = name.getName();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                Object object = JOptionPane.showInputDialog(null, "请选择食堂\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options_1, "中国");
                //System.out.println(object);
                for(cante name:list_can) {
                    if(object == name.getName()){
                        canteen_id = name.getId();
                    }
                }
                //System.out.println(id);
                List<stall> list_stall = null;
                try {
                    list_stall = main.D.select_stall(canteen_id);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options_2 = new String[list_stall.size()];
                i = 0;
                int stall_id = 0;
                for(stall name:list_stall) {
                    options_2[i] = name.getName();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                object = JOptionPane.showInputDialog(null, "请选择店铺\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options_2, "中国");
                //System.out.println(object);
                for(stall name:list_stall) {
                    if(object == name.getName()){
                        stall_id = name.getId();
                    }
                }



                List<category> list_category = null;
                try {
                    list_category = main.D.select_category(stall_id);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options_3 = new String[list_category.size()];
                i = 0;
                int category_id = 0;
                for(category name:list_category) {
                    options_3[i] = name.getName();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                object = JOptionPane.showInputDialog(null, "请选择种类\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options_3, "中国");
                //System.out.println(object);
                for(category name:list_category) {
                    if(object == name.getName()){
                        category_id = name.getId();
                    }
                }


                List<dish> list_dish = null;
                try {
                    list_dish = main.D.select_dish(category_id);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options_4 = new String[list_dish.size()];
                i = 0;
                int dish_id = 0;
                float price = 0;
                for(dish name:list_dish) {
                    options_4[i] = name.getName();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                object = JOptionPane.showInputDialog(null, "请选择菜品\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options_4, "中国");
                //System.out.println(object);
                for(dish name:list_dish) {
                    if(object == name.getName()){
                        dish_id = name.getId();
                        price = name.getPrice();
                    }
                }




                List<flavour> list_flavour = null;
                try {
                    list_flavour = main.D.select_flavour(dish_id);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options_5 = new String[list_flavour.size()];
                i = 0;
                int flavour_id = 0;
                for(flavour name:list_flavour) {
                    options_5[i] = name.getDesp();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                object = JOptionPane.showInputDialog(null, "请选择口味\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options_5, "中国");
                //System.out.println(object);
                for(flavour name:list_flavour) {
                    if(object == name.getDesp()){
                        flavour_id = name.getId();
                    }
                }

                int number = 0;
                String in = JOptionPane.showInputDialog(null,"外卖数量\n","Title",JOptionPane.PLAIN_MESSAGE);
                number = Integer.valueOf(in).intValue();
                //System.out.println(number);




                List<address> list_address = null;
                try {
                    list_address = main.D.select_address(main.person.getid());
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options_6 = new String[list_address.size()];
                i = 0;
                int address_id = 0;
                for(address name:list_address) {
                    options_6[i] = name.getName();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                object = JOptionPane.showInputDialog(null, "请选择地址\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options_6, "中国");
                //System.out.println(object);
                for(address name:list_address) {
                    if(object == name.getName()){
                        address_id = name.getid();
                    }
                }

                //String status = "unfinished";
                price = price * number;
                int id = main.person.getid();
                System.out.println(id);
                int order_id = 0;
                try {
                    //main.D.create_user_order(id,dish_id,stall_id,address_id,number,flavour_id,price);
                    order_id = main.D.create_order(id,dish_id,stall_id,address_id,number,flavour_id,price);
                    main.D.create_user_order(order_id,dish_id,stall_id,address_id,number,flavour_id,price);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                JOptionPane.showMessageDialog(null,"订单创建成功","Title",JOptionPane.PLAIN_MESSAGE);
                //System.out.println("订单创建成功");
            }
        });
        Button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<order> list = null;
                try {
                    list = main.D.search_order_user(main.person.getid());
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                order_table ta = new order_table(list);
                Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

                frame.setSize(700, 700);
                frame.setResizable(false);
                //设置窗口的大小和位置,居中放置
                frame.setBounds(((int) screenSize.getWidth() - 700) / 2, 0,
                        700, 700);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                frame.setContentPane(ta.getMainPanel());
                frame.setVisible(true);


            }
        });
        Button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = JOptionPane.showInputDialog(null,"输入地址\n","Title",JOptionPane.PLAIN_MESSAGE);
                //System.out.println(name);
                try {
                    main.D.insert_address(main.person,name);
                    System.out.println("新增地址成功");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
        Button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel1.setVisible(false);
                synchronized (main.MAIN_LOCK){

                    main.MAIN_LOCK.notify();
                }
            }
        });
    }
    public  JPanel getMainPanel() {
        return panel1;
    }
}
