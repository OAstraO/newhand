package cn.fvti.convert;

import org.springframework.core.convert.converter.Converter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

//手工分装
//spring框架提供的转换接口
public class DateConverter implements Converter<String, Date> {
    @Override
    public Date convert(String s) {
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
        Date date=null;
        try{
            simpleDateFormat.setLenient(true);
            date=simpleDateFormat.parse(s);
            // 将字符串类型的日期转为java类型
        }catch(ParseException e){
            e.printStackTrace();
        }
        return date;
    }
}
