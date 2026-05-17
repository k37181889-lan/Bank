public class User {
    private String name;
    private String password;
     private Account account;
    public User(String name, String password) {
        this.name = name;
        this.password = password;
        account=new Account();
    }

    public String getUsername() {
        return name;
    }

    public Account getAccount() {
        return account;
    }

    public String getPassword() {
        return password;
    }


}
