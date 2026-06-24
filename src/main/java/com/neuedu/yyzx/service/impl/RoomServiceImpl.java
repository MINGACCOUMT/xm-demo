package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.RoomMapper;
import com.neuedu.yyzx.pojo.Room;
import com.neuedu.yyzx.service.RoomService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 房间服务实现
 *
 * @author neuedu
 */
@Service
public class RoomServiceImpl extends ServiceImpl<RoomMapper, Room> implements RoomService {

    @Override
    public Page<Room> getRoomPage(String roomNo, Integer page, Integer limit) {
        Page<Room> p = new Page<>(page, limit);
        QueryWrapper<Room> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(roomNo)) {
            wrapper.like("room_no", roomNo);
        }
        wrapper.orderByDesc("id");
        return baseMapper.selectPage(p, wrapper);
    }

}
