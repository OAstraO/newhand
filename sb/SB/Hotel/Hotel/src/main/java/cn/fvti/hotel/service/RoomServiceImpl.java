
package cn.fvti.hotel.service;

import cn.fvti.hotel.dao.HotelDao;
import cn.fvti.hotel.dao.RoomDao;
import cn.fvti.hotel.domain.Hotel;
import cn.fvti.hotel.domain.Room;
import cn.fvti.hotel.exception.ApplicationException;
import cn.fvti.hotel.utils.Page;
import cn.fvti.hotel.utils.RoomQueryHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class RoomServiceImpl implements RoomService {
    @Autowired
    private RoomDao roomDao;
    @Autowired
    private HotelDao hotelDao;

    public void createRoom(Room room) {

        try{
            roomDao.addRoom(room);
        }catch(DuplicateKeyException e){
            String hotelName = hotelDao.getHotelById(room.getHotel().getHotelId()).getHotelName();
            throw new ApplicationException(String.format("%s已经拥有了房号为%s的房间，不能增加雷同的房间!",hotelName,room.getRoomNo()));
        }

        Hotel hotel = hotelDao.getHotelById(room.getHotel().getHotelId());
        hotel.setHotelRoomCount(hotel.getHotelRoomCount()+1);
        hotelDao.updateHotel(hotel);

    }

//    @Override
//    public Page loadPagedRooms(RoomQueryHelper helper, Page page) {
//        return roomDao.loadRooms(helper);
//    }

    @Override
    public Page loadPagedRooms(RoomQueryHelper helper, Page page) {
        page.setTotalRecNum((long)roomDao.cntRooms(helper));
        page.setPageContent(roomDao.loadScopedRooms(helper, page.getStartIndex(), page.getPageSize()));
        return page;
    }
    @Override
    public Room getRoomById(int roomId) {
        return roomDao.getRoom(roomId);

    }
    @Transactional
    @Override
    public void updateRoom(Room room) {

        int oldHotelId = roomDao.getRoom(room.getRoomId()).getHotel().getHotelId();
        Hotel oldHotel = hotelDao.getHotelById(oldHotelId);
        Hotel newHotel = hotelDao.getHotelById(room.getHotel().getHotelId());

        try{
            roomDao.updateRoom(room);
        }catch(DuplicateKeyException e){
            String hotelName = hotelDao.getHotelById(room.getHotel().getHotelId()).getHotelName();
            throw new ApplicationException(String.format("%s已经拥有了房号为%s的房间，不能增加雷同的房间!",hotelName,room.getRoomNo()));
        }

        if(oldHotel.getHotelId()!=newHotel.getHotelId()){

            System.out.println("发现了分店信息的更换，需要做分店房间数量的维护操作");
            oldHotel.setHotelRoomCount(oldHotel.getHotelRoomCount()-1);
            newHotel.setHotelRoomCount(newHotel.getHotelRoomCount()+1);

            hotelDao.updateHotel(oldHotel);
            hotelDao.updateHotel(newHotel);

        }


    }
    @Transactional
    @Override
    public void removeRoom(int roomId) {

        int hotelId = roomDao.getRoom(roomId).getHotel().getHotelId();

        roomDao.removeRoom(roomId);

        Hotel hotel = hotelDao.getHotelById(hotelId);
        hotel.setHotelRoomCount(hotel.getHotelRoomCount()-1);
        hotelDao.updateHotel(hotel);

    }
}