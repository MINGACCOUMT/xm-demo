layui.use(['table', 'form', 'layer'], function () {
    var table = layui.table;
    var form = layui.form;
    var layer = layui.layer;
    var $ = layui.$;

    // ===================== 房间表格 =====================
    var roomTable = table.render({
        elem: '#roomTable',
        url: ctx + 'bed/roomPage',
        method: 'post',
        page: true,
        limit: 10,
        limits: [10, 20, 50],
        parseData: function (res) {
            // 后端 ResultVo<Page> → layui table 期望结构
            var page = res.data || {};
            return {
                "code": res.success ? 0 : 1,
                "msg": res.message,
                "count": page.total,
                "data": page.records
            };
        },
        cols: [[
            {field: 'id', title: 'ID', width: 70, sort: true},
            {field: 'roomNo', title: '房间号', width: 120},
            {field: 'buildingNo', title: '所属楼房', width: 120},
            {field: 'floorNo', title: '楼层', width: 100},
            {field: 'roomType', title: '房间类型', width: 130},
            {field: 'createTime', title: '创建时间', width: 170},
            {title: '操作', width: 140, toolbar: '#roomBar', fixed: 'right'}
        ]],
        request: {pageName: 'page', limitName: 'limit'}
    });

    // 房间查询
    $('#btnSearchRoom').on('click', function () {
        roomTable.reload({
            where: {roomNo: $('#s_roomNo').val()},
            page: {curr: 1}
        });
    });

    // 新增房间
    $('#btnAddRoom').on('click', function () {
        openRoomForm('新增房间');
    });

    // 房间行操作
    table.on('tool(roomTable)', function (obj) {
        var data = obj.data;
        if (obj.event === 'edit') {
            openRoomForm('编辑房间', data);
        } else if (obj.event === 'del') {
            layer.confirm('确定删除该房间？', function (index) {
                $.post(ctx + 'bed/removeRoom', {id: data.id}, function (res) {
                    if (res.success) {
                        layer.msg('删除成功', {icon: 1});
                        obj.del();
                    } else {
                        layer.msg(res.message, {icon: 2});
                    }
                }, 'json');
                layer.close(index);
            });
        }
    });

    // 房间新增/编辑弹窗
    function openRoomForm(title, data) {
        var d = data || {};
        var html = ''
            + '<form class="layui-form" style="padding:20px 20px 0;" id="roomForm">'
            + '  <input type="hidden" name="id" value="' + (d.id || '') + '"/>'
            + '  <div class="layui-form-item"><label class="layui-form-label">房间号</label>'
            + '    <div class="layui-input-block"><input type="text" name="roomNo" required class="layui-input" value="' + (d.roomNo || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">所属楼房</label>'
            + '    <div class="layui-input-block"><input type="text" name="buildingNo" class="layui-input" value="' + (d.buildingNo || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">楼层</label>'
            + '    <div class="layui-input-block"><input type="text" name="floorNo" class="layui-input" value="' + (d.floorNo || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">房间类型</label>'
            + '    <div class="layui-input-block"><input type="text" name="roomType" class="layui-input" value="' + (d.roomType || '') + '"/></div></div>'
            + '</form>';
        layer.open({
            type: 1, title: title, area: ['420px', '340px'],
            content: html, success: function () { form.render(); },
            btn: ['保存', '取消'], yes: function (index) {
                $.post(ctx + 'bed/saveRoom', $('#roomForm').serialize(), function (res) {
                    if (res.success) {
                        layer.msg('保存成功', {icon: 1});
                        layer.close(index);
                        roomTable.reload();
                    } else {
                        layer.msg(res.message, {icon: 2});
                    }
                }, 'json');
            }
        });
        form.render();
    }

    // ===================== 床位使用详情表格 =====================
    var beddetailsTable = table.render({
        elem: '#beddetailsTable',
        url: ctx + 'bed/beddetailsPage',
        method: 'post',
        page: true,
        limit: 10,
        limits: [10, 20, 50],
        parseData: function (res) {
            var page = res.data || {};
            return {
                "code": res.success ? 0 : 1,
                "msg": res.message,
                "count": page.total,
                "data": page.records
            };
        },
        cols: [[
            {field: 'id', title: 'ID', width: 70, sort: true},
            {field: 'bedId', title: '床位ID', width: 120},
            {field: 'customerId', title: '客户ID', width: 120},
            {field: 'startTime', title: '开始时间', width: 180},
            {field: 'endTime', title: '结束时间', width: 180},
            {field: 'createTime', title: '创建时间', width: 170}
        ]],
        request: {pageName: 'page', limitName: 'limit'}
    });
});
