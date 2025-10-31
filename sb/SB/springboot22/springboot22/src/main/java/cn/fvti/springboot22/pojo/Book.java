package cn.fvti.springboot22.pojo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import javax.validation.constraints.Email;
import javax.validation.constraints.Past;
import java.util.Date;
import java.util.List;
@Validated
@Component
@ConfigurationProperties(prefix = "book")
public class Book {
    private String name;
    private List<String>author;
    @Value("#{36.2*2}")
    private Float price;
    @Email
    private String linkEmail;
    @Past
    private Date date;
    @Value("${book,isbn}")
    public String getLinkEmail() {
        return linkEmail;
    }
    public void setLinkEmail(String linkEmail) {
        this.linkEmail = linkEmail;
    }
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getAuthor() {
        return author;
    }

    public void setAuthor(List<String> author) {
        this.author = author;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }


    @Override
    public String toString() {
        return "Book{" +
                "name='" + name + '\'' +
                ", author=" + author +
                ", price=" + price +
                ", linkEmail='" + linkEmail + '\'' +
                ", date=" + date +
                '}';
    }
}
