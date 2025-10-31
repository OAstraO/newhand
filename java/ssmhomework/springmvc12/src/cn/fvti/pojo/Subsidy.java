package cn.fvti.pojo;
//表单数据

public class Subsidy {
    private String number;
    private String reason;
    private String amount;
    private User user;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Subsidy{" +
                "number='" + number + '\'' +
                ", reason='" + reason + '\'' +
                ", amount='" + amount + '\'' +
                ", user=" + user +
                '}';
    }
}
