package cn.fvti.hotel.domain;

public class Hotel extends ValueObject{

    /**分店编号*/
    private Integer hotelId;
    /**分店名称*/
    private String  hotelName;
    /**分店地址*/
    private String  hotelAddr;
    /**分店电话号码*/
    private String  hotelPhone;
    /**分店所属房间的数量*/
    private Integer hotelRoomCount=0;
    /** 分店的照片 */
    private byte[]  hotelPic;

    public Integer getHotelId() {
        return hotelId;
    }
    public void setHotelId(Integer hotelId) {
        this.hotelId = hotelId;
    }
    public String getHotelName() {
        return hotelName;
    }
    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }
    public String getHotelAddr() {
        return hotelAddr;
    }
    public void setHotelAddr(String hotelAddr) {
        this.hotelAddr = hotelAddr;
    }
    public String getHotelPhone() {
        return hotelPhone;
    }
    public void setHotelPhone(String hotelPhone) {
        this.hotelPhone = hotelPhone;
    }
    public Integer getHotelRoomCount() {
        return hotelRoomCount;
    }
    public void setHotelRoomCount(Integer hotelRoomCount) {
        this.hotelRoomCount = hotelRoomCount;
    }
    public byte[] getHotelPic() {
        return hotelPic;
    }
    public void setHotelPic(byte[] hotelPic) {
        this.hotelPic = hotelPic;
    }

}