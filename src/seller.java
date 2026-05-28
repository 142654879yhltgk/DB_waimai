import information.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class seller {
    private JButton Button1;
    private JButton Button2;
    private JButton Button3;
    private JButton Button4;
    private JPanel panel;
    private JButton Button5;

    private List<stall> my_stall = null;
    public static JFrame frame = new JFrame("订单查看");
    public seller() throws SQLException {
        my_stall = main.D.select_stall_byseller(main.person.getid());


        Button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<order> list = new ArrayList<>();
                for(stall mystall:my_stall){
                    try {
                        list.addAll(main.D.search_order_stall(mystall.getId()));
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }

                information_table ta = new information_table(list);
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
                List<category> list_category = new ArrayList<>();
                try {
                    for(stall st: my_stall) {
                        list_category.addAll(main.D.select_category(st.getId()));
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options = new String[list_category.size()];
                int i = 0;
                int category_id = 0;
                for(category name:list_category) {
                    options[i] = name.getName();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                Object object = JOptionPane.showInputDialog(null, "请选择种类\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options, "中国");
                //System.out.println(object);
                for(category name:list_category) {
                    if(object == name.getName()){
                        category_id = name.getId();
                    }
                }

                String dish_name = JOptionPane.showInputDialog(null,"请输入菜品名称\n","Title",JOptionPane.PLAIN_MESSAGE);
                //System.out.println(name);

                float price = Float.parseFloat(JOptionPane.showInputDialog(null,"请输入菜品价格\n","Title",JOptionPane.PLAIN_MESSAGE));
                String desp = JOptionPane.showInputDialog(null,"请输入菜品简介\n","Title",JOptionPane.PLAIN_MESSAGE);

                try {
                    main.D.creat_dish(category_id,dish_name,price,100,desp);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
        Button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                List<category> list_category = new ArrayList<>();
                try {
                    for(stall st: my_stall) {
                        list_category.addAll(main.D.select_category(st.getId()));
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options = new String[list_category.size()];
                int i = 0;
                int category_id = 0;
                for(category name:list_category) {
                    options[i] = name.getName();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                Object object = JOptionPane.showInputDialog(null, "请选择种类\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options, "中国");
                //System.out.println(object);
                for(category name:list_category) {
                    if(object == name.getName()){
                        category_id = name.getId();
                    }
                }


                List<dish> list_dish = new ArrayList<>();
                try {
                        list_dish.addAll(main.D.select_dish(category_id));

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                String[] options_1 = new String[list_dish.size()];
                i = 0;
                int dish_id = 0;
                for(dish name:list_dish) {
                    options_1[i] = name.getName();
                    i++;
                }
                //String[] options = {};
                //定义下拉框选项    当数组长度大于等于20时，会变成列表框
                 object = JOptionPane.showInputDialog(null, "请选择菜品\n", "Title", JOptionPane.QUESTION_MESSAGE, new ImageIcon("D://地球.png"), options_1, "中国");
                //System.out.println(object);
                for(dish name:list_dish) {
                    if(object == name.getName()){
                        dish_id = name.getId();
                    }
                }


               String desp = JOptionPane.showInputDialog(null,"请输入口味简介\n","Title",JOptionPane.PLAIN_MESSAGE);

                try {
                    main.D.creat_flavour(dish_id,desp);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
        Button5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cate = JOptionPane.showInputDialog(null, "请输入分类名称\n", "Title", JOptionPane.PLAIN_MESSAGE);
                int stall_id = 0;
                for (stall id : my_stall) {
                    stall_id = id.getId();
                }
                if (stall_id <= 0) {
                    JOptionPane.showMessageDialog(null,"暂未管理商铺","Title",JOptionPane.PLAIN_MESSAGE);
                } else {


                    try {
                        main.D.creat_category(cate,stall_id);
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });
                Button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.setVisible(false);
                synchronized (main.MAIN_LOCK){

                    main.MAIN_LOCK.notify();
                }
            }
        });

    }


    public  JPanel getMainPanel() {
        return panel;
    }
}
