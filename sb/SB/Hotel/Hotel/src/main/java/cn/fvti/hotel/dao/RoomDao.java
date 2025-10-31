package cn.fvti.hotel.dao;

import cn.fvti.hotel.domain.Room;
import cn.fvti.hotel.utils.RoomQueryHelper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomDao {
    void addRoom(Room room);
    //    List<Room> loadRooms(RoomQueryHelper helper);
    List<Room> loadScopedRooms(@Param("helper") RoomQueryHelper helper,
                               @Param("start")  int startIdx,
                               @Param("size")   int fetchSize);
    int cntRooms(RoomQueryHelper helper);

    Room getRoom(int roomId);

    void updateRoom(Room room);

    void removeRoom(int roomId);
}