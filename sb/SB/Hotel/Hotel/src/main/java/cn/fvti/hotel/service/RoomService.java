package cn.fvti.hotel.service;
import cn.fvti.hotel.domain.Room;
import cn.fvti.hotel.utils.Page;
import cn.fvti.hotel.utils.RoomQueryHelper;

import java.util.List;

public interface RoomService {
    void createRoom(Room room);
    //List<Room> loadRooms(RoomQueryHelper helper);
    Page loadPagedRooms(RoomQueryHelper helper, Page page);

    Room getRoomById(int roomId);

    void updateRoom(Room room);

    void removeRoom(int roomId);
}