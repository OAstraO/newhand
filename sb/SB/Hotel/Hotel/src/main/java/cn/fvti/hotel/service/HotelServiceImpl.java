package cn.fvti.hotel.service;

import cn.fvti.hotel.dao.HotelDao;
import cn.fvti.hotel.domain.Hotel;
import org.springframework.beans.factory.annotation.Autowired;
import cn.fvti.hotel.exception.DataAccessException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {
    @Autowired
    private HotelDao hotelDao;
    @Override
    public List<Hotel> loadHotels() {
        return hotelDao.loadHotels();
    }
    @Override
    public void createHotel(Hotel hotel) {

        hotelDao.addHotel(hotel);

    }
    @Override
    public byte[] getHotelPicById(int hotelId) {
        return hotelDao.getHotelById(hotelId).getHotelPic();
    }

    @Override
    public Hotel getHotelById(int hotelId) {
        return hotelDao.getHotelById(hotelId);
    }
    @Override
    public void updateHotel(Hotel hotel) {
        hotelDao.updateHotel(hotel);
    }
    @Override
    public void removeHotel(int hotelId) {
        try{
            hotelDao.delHotel(hotelId);
        }catch(Exception e){
//       System.out.println(e.getMessage());
            Hotel hotel = hotelDao.getHotelById(hotelId);
            String promptStr = String.format("%s名下拥有%d间客房，不能删除拥有房间的分店!", hotel.getHotelName(),hotel.getHotelRoomCount());
//       System.out.println(promptStr);
            throw new DataAccessException(promptStr);
        }
    }

}