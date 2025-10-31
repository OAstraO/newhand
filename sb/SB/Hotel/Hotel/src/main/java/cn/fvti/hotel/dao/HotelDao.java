package cn.fvti.hotel.dao;

import cn.fvti.hotel.domain.Hotel;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelDao {

    List<Hotel> loadHotels();
    void addHotel(Hotel hotel);
    // byte[] getHotelPicById(int hotelId);
    Hotel getHotelById(int hotelId);
    void updateHotel(Hotel hotel);
    void delHotel(int hotelId);
}