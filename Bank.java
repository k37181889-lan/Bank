import java.util.HashMap;
public class Bank {
    private HashMap<String,User> users=new HashMap<>();
    public boolean register(String userName,String password){
        if(users.containsKey(userName)) return false;
        users.put(userName,new User(userName,password));
        return true;
    }
    public User login(String userName,String password){
          User user=users.get(userName);
           if(user!=null&& user.getPassword().equals(password)){
               return user;

           }
        return null;
    }
}
