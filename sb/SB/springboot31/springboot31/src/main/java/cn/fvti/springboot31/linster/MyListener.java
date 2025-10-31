package cn.fvti.springboot31.linster;

import ch.qos.logback.core.net.server.ServerListener;
import org.springframework.stereotype.Component;

import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.xml.crypto.Data;
import java.util.Date;

@Component
public class MyListener implements ServletRequestListener {

    @Override
    public void requestDestroyed(ServletRequestEvent sre) {
      System.out.println("服务器销毁了"+new Date());
    }

    @Override
    public void requestInitialized(ServletRequestEvent sre) {
        System.out.println("服务器初始化了"+new Date());
    }
}
