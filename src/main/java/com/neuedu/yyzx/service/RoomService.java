package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Room;

/**
 * 房间服务
 *
 * @author neuedu
 */
public interface RoomService extends IService<Room> {

    /**
     * 分页查询房间（可按房间号模糊）。
     */
    Page<Room> getRoomPage(String roomNo, Integer page, Integer limit);

}
