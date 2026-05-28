
import information.*;
import information.user;

import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class dao {
    private Connection conn =null;
    private PreparedStatement pst =null;
    public dao(){



    }
    public int adduser(user user) throws SQLException {
        conn = connect.getConn();
        String sql = "Insert into user (user_id,user_name,type,password,phonenumber,first_time,last_update) values(?,?,?,?,?,?,?)";
        pst = conn.prepareStatement(sql);
        pst.setInt(1,user.getid());
        pst.setString(2,user.getname());
        pst.setInt(3,user.gettype());
        pst.setString(4,user.getPass());
        pst.setString(5,user.getPhone());
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int date = calendar.get(Calendar.DATE);
        Date day=new Date(year,month,date);
        pst.setDate(6,day);
        pst.setDate(7,day);
        pst.executeUpdate();
        connect.close(conn, pst);
        return 0;

    }

    public int get_bigestid() throws SQLException {
        int max = 0;
        conn=connect.getConn();
        List<user> list=new ArrayList<user>();
        String sql="select * from user";
        pst=conn.prepareStatement(sql);
        ResultSet rs= pst.executeQuery();
        if(rs == null){
            return max;
        }
        while(rs.next()){
            if(max < rs.getInt("user_id")){
                max = rs.getInt("user_id");
            }

        }
        connect.close(conn, pst);
        return max;
    }

    public int checkuser(String name,String pass) throws SQLException {
        boolean flag = false;
        int id = -1;
        int type = -1;
        conn=connect.getConn();
        List<user> list=new ArrayList<user>();
        String sql="select * from user";
        pst=conn.prepareStatement(sql);
        ResultSet rs= pst.executeQuery();
        while (rs.next() && flag == false){
            if(rs.getString("user_name").equals(name)){
                if(rs.getString("password").equals(pass)){
                    flag = true;
                    id = rs.getInt("user_id");
                    type = rs.getInt("type");
                    break;
                }

            }
        }
        connect.close(conn, pst);
        if(flag == true){
            main.person.settype(type);
            return id;
        }else {

            return -1;
        }
    }

    public int get_bigest_address() throws SQLException {
        int max = 0;
        conn=connect.getConn();
        List<user> list=new ArrayList<user>();
        String sql="select * from address";
        pst=conn.prepareStatement(sql);
        ResultSet rs= pst.executeQuery();
        if(rs == null){
            return max;
        }
        while(rs.next()){
            if(max < rs.getInt("address_id")){
                max = rs.getInt("address_id");
            }

        }
        connect.close(conn, pst);
        return max;
    }

    public int get_bigest_category() throws SQLException {
        int max = 0;
        conn=connect.getConn();
        List<user> list=new ArrayList<user>();
        String sql="select * from category";
        pst=conn.prepareStatement(sql);
        ResultSet rs= pst.executeQuery();
        if(rs == null){
            return max;
        }
        while(rs.next()){
            if(max < rs.getInt("category_id")){
                max = rs.getInt("category_id");
            }

        }
        connect.close(conn, pst);
        return max;
    }

    public int get_bigest_dish() throws SQLException {
        int max = 0;
        conn=connect.getConn();
        List<user> list=new ArrayList<user>();
        String sql="select * from dish";
        pst=conn.prepareStatement(sql);
        ResultSet rs= pst.executeQuery();
        if(rs == null){
            return max;
        }
        while(rs.next()){
            if(max < rs.getInt("dish_id")){
                max = rs.getInt("dish_id");
            }

        }
        connect.close(conn, pst);
        return max;
    }

    public int get_bigest_flavour() throws SQLException {
        int max = 0;
        conn=connect.getConn();
        List<user> list=new ArrayList<user>();
        String sql="select * from requirement";
        pst=conn.prepareStatement(sql);
        ResultSet rs= pst.executeQuery();
        if(rs == null){
            return max;
        }
        while(rs.next()){
            if(max < rs.getInt("require_id")){
                max = rs.getInt("require_id");
            }

        }
        connect.close(conn, pst);
        return max;
    }


    public int get_bigest_stall() throws SQLException {
        int max = 0;
        conn=connect.getConn();
        List<stall> list=new ArrayList<stall>();
        String sql="select * from stall";
        pst=conn.prepareStatement(sql);
        ResultSet rs= pst.executeQuery();
        if(rs == null){
            return max;
        }
        while(rs.next()){
            if(max < rs.getInt("stall_id")){
                max = rs.getInt("stall_id");
            }

        }
        connect.close(conn, pst);
        return max;
    }

    public int create_stall(int user_id,int canteen_id,String name,String desp) throws SQLException {
        int id = get_bigest_stall()+1;
        conn = connect.getConn();
        String sql1 = "Insert into stall (stall_id,user_id,canteen_id,stall_name,last_update) values(?,?,?,?,?)";
        pst = conn.prepareStatement(sql1);
        pst.setInt(1,id);
        pst.setInt(2,user_id);
        pst.setInt(3,canteen_id);
        pst.setString(4,name);

        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int date = calendar.get(Calendar.DATE);
        Date day=new Date(year,month,date);
        pst.setDate(5,day);
        pst.execute();

        connect.close(conn, pst);
        return id;
    }



    public int get_bigest_order() throws SQLException {
        int max = 0;
        conn=connect.getConn();
        List<user> list=new ArrayList<user>();
        String sql="select * from order_information ";
        pst=conn.prepareStatement(sql);
        ResultSet rs= pst.executeQuery();
        if(rs == null){
            return max;
        }
        while(rs.next()){
            if(max < rs.getInt("order_id")){
                max = rs.getInt("order_id");
            }

        }
        connect.close(conn, pst);
        return max;
    }
    public int insert_address(user person,String add_name) throws SQLException {
        int id = get_bigest_address()+1;
        conn = connect.getConn();
        String sql1 = "Insert into address (address_id,address_name,last_update) values(?,?,?)";
        pst = conn.prepareStatement(sql1);
        pst.setInt(1,id);
        pst.setString(2,add_name);


        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int date = calendar.get(Calendar.DATE);
        Date day=new Date(year,month,date);
        pst.setDate(3,day);
        pst.executeUpdate();

        String sql2 = "Insert into user_address (user_id,address_id) values(?,?)";
        pst = conn.prepareStatement(sql2);
        pst.setInt(1,person.getid());
        pst.setInt(2,id);
        pst.executeUpdate();
        connect.close(conn, pst);
        return get_bigest_address();
    }

    public int creat_flavour(int dish_id,String desp) throws SQLException {
        int id = get_bigest_flavour()+1;
        conn = connect.getConn();
        String sql1 = "Insert into requirement (require_id,require_name,dish_id,last_update) values(?,?,?,?)";
        pst = conn.prepareStatement(sql1);
        pst.setInt(1,id);
        pst.setString(2,desp);
        pst.setInt(3,dish_id);


        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int date = calendar.get(Calendar.DATE);
        Date day=new Date(year,month,date);
        pst.setDate(4,day);
        pst.execute();

        connect.close(conn, pst);
        return get_bigest_flavour();
    }

    public int creat_category(String name,int stall_id) throws SQLException {
        int id = get_bigest_category()+1;
        conn = connect.getConn();
        String sql1 = "Insert into category (category_id,category_name,stall_id,last_update) values(?,?,?,?)";
        pst = conn.prepareStatement(sql1);
        pst.setInt(1,id);
        pst.setString(2,name);
        pst.setInt(3,stall_id);

        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int date = calendar.get(Calendar.DATE);
        Date day=new Date(year,month,date);
        pst.setDate(4,day);
        pst.execute();

        connect.close(conn, pst);
        return id;
    }
    public int creat_dish(int cate_id,String name,float price,int inventory,String desp) throws SQLException {
        int id = get_bigest_dish()+1;
        conn = connect.getConn();
        String sql1 = "Insert into dish (dish_id,category_id,dish_name,dish_price,last_update) values(?,?,?,?,?)";
        pst = conn.prepareStatement(sql1);
        pst.setInt(1,id);
        pst.setInt(2,cate_id);
        pst.setString(3,name);
        pst.setFloat(4,price);

        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int date = calendar.get(Calendar.DATE);
        Date day=new Date(year,month,date);
        pst.setDate(5,day);
        pst.execute();

        connect.close(conn, pst);
        return id;

    }

    public int create_order(int user_id,int dish_id,int stall_id,int address_id,int number,int flavour_id,float price) throws SQLException {
        int id = get_bigest_order()+1;
        conn = connect.getConn();
        String sql1 = "Insert into order_information (order_id,user_id,stall_id,address_id,create_time,order_price,order_status,last_update) values(?,?,?,?,?,?,?,?)";
        pst = conn.prepareStatement(sql1);
        pst.setInt(1,id);
        pst.setInt(2,user_id);
        pst.setInt(3,stall_id);
        pst.setInt(4,address_id);
        pst.setFloat(6,price);
        pst.setShort(7, (short) 0);
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int date = calendar.get(Calendar.DATE);
        Date day=new Date(year,month,date);
        pst.setDate(5,day);

        pst.setDate(8,day);
        pst.executeUpdate();
        connect.close(conn, pst);
        return id;
    }

    public void create_user_order(int order_id,int dish_id,int stall_id,int address_id,int number,int flavour_id,float price) throws SQLException {

        conn = connect.getConn();
        String sql2 = "Insert into order_dish (order_id,dish_id,require_id,dish_number,last_update) values(?,?,?,?,?)";
        pst = conn.prepareStatement(sql2);
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int date = calendar.get(Calendar.DATE);
        Date day=new Date(year,month,date);
        pst.setInt(1,order_id);
        pst.setInt(2,dish_id);
        pst.setInt(3,flavour_id);
        pst.setInt(4,number);
        pst.setDate(5,day);
        pst.executeUpdate();
        connect.close(conn, pst);

    }

    public List<cante> select_canteen() throws SQLException {
        conn = connect.getConn();
        List<cante> list= new ArrayList<cante>();
        String sql = "select * from canteen";
        pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            cante c = new cante();
            c.setId(rs.getInt("canteen_id"));
            c.setAddress(rs.getInt("address_id"));
            c.setName(rs.getString("canteen_name"));
            list.add(c);
        }
        connect.close(conn, pst);
        return list;
    }

    public List<stall> select_stall(int id) throws SQLException {
        conn = connect.getConn();
        List<stall> list= new ArrayList<stall>();
        String sql = "select * from stall where canteen_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1,id);
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            stall c = new stall();
            c.setId(rs.getInt("stall_id"));
            c.setName(rs.getString("stall_name"));

            list.add(c);
        }
        connect.close(conn, pst);
        return list;
    }


    public  List<stall> select_stall_byseller(int sell_id) throws SQLException {
        conn = connect.getConn();
        List<stall> list= new ArrayList<stall>();
        String sql = "select * from stall where user_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1,sell_id);
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            stall c = new stall();
            c.setId(rs.getInt("stall_id"));
            c.setName(rs.getString("stall_name"));

            list.add(c);
        }
        connect.close(conn, pst);
        return list;
    }


    public List<category> select_category(int id) throws SQLException {
        conn = connect.getConn();
        List<category> list= new ArrayList<category>();
        String sql = "select * from category where stall_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1,id);
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            category c = new category();
            c.setId(rs.getInt("category_id"));
            c.setName(rs.getString("category_name"));

            list.add(c);
        }
        connect.close(conn, pst);
        return list;
    }


    public List<dish> select_dish(int id) throws SQLException {
        conn = connect.getConn();
        List<dish> list= new ArrayList<dish>();
        String sql = "select * from dish where category_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1,id);
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            dish c = new dish();
            c.setId(rs.getInt("dish_id"));
            c.setName(rs.getString("dish_name"));

            c.setPrice(rs.getInt("dish_price"));

            list.add(c);
        }
        connect.close(conn, pst);
        return list;
    }




    public List<flavour> select_flavour(int id) throws SQLException {
        conn = connect.getConn();
        List<flavour> list= new ArrayList<flavour>();
        String sql = "select * from requirement where dish_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1,id);
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            flavour c = new flavour();
            c.setId(rs.getInt("require_id"));
            c.setDesp(rs.getString("require_name"));
            list.add(c);
        }
        connect.close(conn, pst);
        return list;
    }

    public List<address> select_address(int id) throws SQLException {
        conn = connect.getConn();
        List<address> list = new ArrayList<address>();
        String sql = "select * from user_address where user_id = ?";
        String sql_2;
        pst = conn.prepareStatement(sql);
        pst.setInt(1, id);
        ResultSet rs = pst.executeQuery();
        int key;

        while (rs.next()) {
            address c = new address();
            c.setid(rs.getInt("address_id"));
            key = c.getid();
            sql_2 = "select * from address where address_id = ?";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_2 = pst.executeQuery();
            while (rs_2.next()) {
                c.setName(rs_2.getString("address_name"));

            }
            list.add(c);
        }


        connect.close(conn, pst);
        return list;
    }

    public List<order> search_order_user(int user_id) throws SQLException {
        conn = connect.getConn();
        List<order> list = new ArrayList<order>();
        String sql = "select * from order_information where user_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1,user_id);
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            order c = new order();
            c.setUser_id(user_id);
            c.setId(rs.getInt("order_id"));

            int key = c.getId();
            String sql_2 = "select * from order_dish where order_id = ?";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_2 = pst.executeQuery();
            while (rs_2.next()) {
                c.setDish_id(rs_2.getInt("dish_id"));
                c.setFlavour_id(rs_2.getInt("require_id"));
                c.setNumber(rs_2.getInt("dish_number"));
            }


            key = c.getDish_id();
            sql_2 = "select * from dish where dish_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_3 = pst.executeQuery();
            while (rs_3.next()) {
                c.setDish_name(rs_3.getString("dish_name"));
            }

            key = c.getFlavour_id();
            sql_2 = "select * from requirement where require_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_4 = pst.executeQuery();
            while (rs_4.next()) {
                c.setFlavour_name(rs_4.getString("require_name"));
            }

            c.setAddress_id(rs.getInt("address_id"));

            key = c.getAddress_id();
            sql_2 = "select * from address where address_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_5 = pst.executeQuery();
            while (rs_5.next()) {
                c.setAddress_name(rs_5.getString("address_name"));
            }



            c.setStall_id(rs.getInt("stall_id"));

            key = c.getStall_id();
            sql_2 = "select * from stall where stall_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_6 = pst.executeQuery();
            while (rs_6.next()) {
                c.setStall_name(rs_6.getString("stall_name"));
            }


            key = c.getUser_id();
            sql_2 = "select * from user where user_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_7 = pst.executeQuery();
            while (rs_7.next()) {
                c.setPhone(rs_7.getString("phonenumber"));
            }

            System.out.println(c.getStall_name());
            System.out.println(c.getStall_id());

            c.setPrice(rs.getInt("order_price"));
            c.setStatus_id(rs.getInt("order_status"));
            c.judgestatus();
            list.add(c);
        }
        connect.close(conn, pst);
        return list;
    }

    public List<order> search_order_stall(int stall_id) throws SQLException {
        conn = connect.getConn();
        List<order> list = new ArrayList<order>();
        String sql = "select * from order_information where stall_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1,stall_id);
        ResultSet rs = pst.executeQuery();
        while (rs.next()){
            order c = new order();
            c.setStall_id(stall_id);
            c.setId(rs.getInt("order_id"));

            int key = c.getId();
            String sql_2 = "select * from order_dish where order_id = ?";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_2 = pst.executeQuery();
            while (rs_2.next()) {
                c.setDish_id(rs_2.getInt("dish_id"));
                c.setFlavour_id(rs_2.getInt("require_id"));
                c.setNumber(rs_2.getInt("dish_number"));
            }


            key = c.getDish_id();
            sql_2 = "select * from dish where dish_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_3 = pst.executeQuery();
            while (rs_3.next()) {
                c.setDish_name(rs_3.getString("dish_name"));
            }

            key = c.getFlavour_id();
            sql_2 = "select * from requirement where require_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_4 = pst.executeQuery();
            while (rs_4.next()) {
                c.setFlavour_name(rs_4.getString("require_name"));
            }

            c.setAddress_id(rs.getInt("address_id"));

            key = c.getAddress_id();
            sql_2 = "select * from address where address_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_5 = pst.executeQuery();
            while (rs_5.next()) {
                c.setAddress_name(rs_5.getString("address_name"));
            }



            c.setUser_id(rs.getInt("user_id"));

            key = c.getUser_id();
            sql_2 = "select * from user where user_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_8 = pst.executeQuery();
            while (rs_8.next()) {
                c.setUser_name(rs_8.getString("user_name"));
            }




            key = c.getStall_id();
            sql_2 = "select * from stall where stall_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_6 = pst.executeQuery();
            while (rs_6.next()) {
                c.setStall_name(rs_6.getString("stall_name"));
            }





            key = c.getUser_id();
            sql_2 = "select * from user where user_id = ? ";
            pst = conn.prepareStatement(sql_2);
            pst.setInt(1, key);
            ResultSet rs_7 = pst.executeQuery();
            while (rs_7.next()) {
                c.setPhone(rs_7.getString("phonenumber"));
            }

            System.out.println(c.getStall_name());
            System.out.println(c.getStall_id());

            c.setPrice(rs.getInt("order_price"));
            c.setStatus_id(rs.getInt("order_status"));
            c.judgestatus();
            list.add(c);
        }
        connect.close(conn, pst);
        return list;
    }

    public void update_order_seller(int id) throws SQLException {
        conn = connect.getConn();
        String sql = "update order_information set order_status = 1 where order_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1, id);
        pst.execute();
        connect.close(conn, pst);
    }

    public void update_order_user(int id) throws SQLException {
        conn = connect.getConn();
        String sql = "update order_information set order_status = 2 where order_id = ?";
        pst = conn.prepareStatement(sql);
        pst.setInt(1, id);
        pst.execute();
        connect.close(conn, pst);
    }
}