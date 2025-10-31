package cn.fvti.hotel.service;

import cn.fvti.hotel.domain.Hotel;

import java.util.List;

public interface HotelService {

    List<Hotel> loadHotels();
    void createHotel(Hotel hotel);
    byte[] getHotelPicById(int hotelId);
    Hotel getHotelById(int hotelId);
    void updateHotel(Hotel hotel);
    void removeHotel(int hotelId);
}