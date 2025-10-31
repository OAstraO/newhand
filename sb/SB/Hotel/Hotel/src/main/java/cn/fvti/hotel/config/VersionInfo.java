package cn.fvti.hotel.config;

public class VersionInfo {
    //application info
    public final static String APP_NAME="酒店房间管理";
    public final static String APP_VERSION="1.0";
    public final static String APP_STATUS="Beta";
    public final static String APP_BUILDATE="2025-5-28";
    public final static String APP_BUILDVER="#1";

    //application author
    public final static String APP_AUTHOR="SpringBoot框架应用开发组";
    public final static String APP_WORKSTUDIO="SpringBoot框架应用开发组";

    public final static String buildFooterStr()
    {
        StringBuffer sb=new StringBuffer();

        sb.append(APP_NAME);
        sb.append(" "+"(版本:"+APP_STATUS+APP_VERSION);
        sb.append("&nbsp;&nbsp;Build:"+APP_BUILDVER);
        sb.append(" "+APP_BUILDATE+")");
        sb.append("&nbsp;&nbsp;&nbsp;&nbsp;开发团队:&nbsp;<a href=\"mailto:zhengruoyi@qq.cn\">"+APP_AUTHOR+"</a><br/>");
        sb.append("&copy;&nbsp;"+APP_WORKSTUDIO+"&nbsp;&nbsp;");

        return sb.toString();
    }
}
