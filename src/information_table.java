import information.order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class information_table {
    private JPanel panel1;
    private JButton Button1;
    private JButton Button2;
    private JTable table1;
    private JScrollPane scroll;
    private List<order> orders = new ArrayList<order>();

    public information_table( List<order> table){
        Object[][] tableData = new Object[table.size()][10];
        int i = 0;
        for(order item:table){
            tableData[i][0] = item.getId();
            tableData[i][1] = item.getUser_name();
            tableData[i][2] = item.getDish_name();
            tableData[i][3] =item.getFlavour_name();
            tableData[i][4] =item.getNumber();
            tableData[i][5] =item.getAddress_name();
            tableData[i][6] =item.getStall_name();
            tableData[i][7] =item.getStatus();
            tableData[i][8] =item.getPrice();
            tableData[i][9] =item.getPhone();
            i++;
        }


        String[] columnName = {"订单id","顾客名称","订单菜品","订单要求","菜品数量","送达地址","餐厅","订单状态","价格","顾客电话"};
        DefaultTableModel model = new DefaultTableModel(tableData,columnName){
            @Override
            public boolean isCellEditable(int row, int col){
                return false;
            }
        };

        table1.setModel(model);
        scroll.setViewportView(table1);
        panel1.setVisible(true);

        Button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int row = table1.getSelectedRow();
                System.out.println(row);
                int id = 0;
                int i = JOptionPane.showConfirmDialog(null, "是否完成订单？", "", JOptionPane.YES_NO_OPTION);
                if(i==0) {
                    if (row != -1) {
                        model.setValueAt("已配送",row,7);
                        id = (int) model.getValueAt(row,0);
                        try {
                            main.D.update_order_seller(id);
                            System.out.println("修改成功");
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"未选定目标","Title",JOptionPane.PLAIN_MESSAGE);
                    }
                }

            }
        });
        Button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel1.setVisible(false);
                seller.frame.setVisible(false);
            }
        });
    }

    public JPanel getMainPanel(){
        return panel1;
    }
}
