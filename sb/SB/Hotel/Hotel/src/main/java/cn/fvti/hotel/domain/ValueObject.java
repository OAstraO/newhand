package cn.fvti.hotel.domain;

import org.apache.commons.lang3.builder.ReflectionToStringBuilder;

public class ValueObject {
    @Override
    public String toString(){
        return ReflectionToStringBuilder.toString(this);
    }
}
