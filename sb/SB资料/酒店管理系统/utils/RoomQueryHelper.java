/**
 * 
 */
package cn.fvti.hotel.service;

import cn.fvti.hotel.domain.ValueObject;

public class RoomQueryHelper extends ValueObject {

	private Integer qryHotelNo;
	private String qryRoomType;
	private String qryRoomStatus;

	public Integer getQryHotelNo() {
		return qryHotelNo;
	}

	public void setQryHotelNo(Integer qryHotelNo) {
		this.qryHotelNo = qryHotelNo;
	}

	public String getQryRoomType() {
		return qryRoomType;
	}

	public void setQryRoomType(String qryRoomType) {
		this.qryRoomType = qryRoomType;
	}

	public String getQryRoomStatus() {
		return qryRoomStatus;
	}

	public void setQryRoomStatus(String qryRoomStatus) {
		this.qryRoomStatus = qryRoomStatus;
	}

}
