package cn.fvti.poji;

public class Header {
//与数据库表中的一样就自动映射
    private Integer hid;
    private String hname;
//与数据库表中的不一样就强行映射
    private School school;

    public Integer getHid() {
        return hid;
    }

    public void setHid(Integer hid) {
        this.hid = hid;
    }

    public String getHname() {
        return hname;
    }

    public void setHname(String hname) {
        this.hname = hname;
    }


    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }

    @Override
    public String toString() {
        return "Header{" +
                "hid=" + hid +
                ", hname='" + hname + '\'' +
                ", school=" + school+
                '}';
    }
}
