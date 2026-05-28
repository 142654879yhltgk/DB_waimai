package information;

public class user {
    private int id;
    private String name;
    private String phone;
    private String pass;
    private int type;
    private int stall_id;


    public user(){

    }
    public void setid(int id){
        this.id = id;
    }
    public int getid(){
        return id;
    }
    public void setname(String name){
        this.name = name;
    }
    public String getname(){
        return name;
    }
    public void setphone(String phone){
        this.phone = phone;
    }
    public String getPhone(){
        return phone;
    }
    public void settype(int type){
        this.type = type;
    }
    public int gettype(){
        return type;
    }
    public void setPass(String pass){
        this.pass = pass;
    }
    public String getPass(){
        return this.pass;
    }
    public boolean check(String pass){
        if(pass.equals(this.pass)){
            return true;
        }
        return false;
    }
    public void setstall(int id){
        this.stall_id = id;
    }
    public int getstall(){
        return this.stall_id;
    }
}
