package cn.fvti;

public class Account {
//    实体类，准备与库中的表account相映射
//    id名
    private int id;
//    账号名
    private String username;
//    余额，三个属性名与表中的三个列名一样，使得能够自动映射
    private Double balance;
//下面自动生成set和get方法（自动映射的基础）
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", balance=" + balance +
                '}';
    }
}
