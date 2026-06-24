layui.use(['table', 'form', 'layer'], function () {
    var table = layui.table;
    var form = layui.form;
    var layer = layui.layer;
    var $ = layui.$;

    // 渲染表格
    var tableIns = table.render({
        elem: '#userTable',
        url: ctx + 'user/listPage',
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
            {field: 'nickname', title: '姓名', width: 110},
            {field: 'username', title: '账号', width: 120},
            {field: 'sex', title: '性别', width: 80, templet: '#sexTpl'},
            {field: 'phoneNumber', title: '电话', width: 140},
            {field: 'roleId', title: '角色', width: 110, templet: '#roleTpl'},
            {field: 'createTime', title: '创建时间', width: 170},
            {title: '操作', width: 140, toolbar: '#userBar', fixed: 'right'}
        ]],
        request: {pageName: 'page', limitName: 'limit'}
    });

    // 查询
    $('#btnSearch').on('click', function () {
        reload();
    });

    function reload() {
        tableIns.reload({
            where: {
                nickname: $('#s_nickname').val(),
                username: $('#s_username').val(),
                roleId: $('#s_roleId').val()
            },
            page: {curr: 1}
        });
    }

    // 新增
    $('#btnAdd').on('click', function () {
        openForm('新增用户');
    });

    // 行操作
    table.on('tool(userTable)', function (obj) {
        var data = obj.data;
        if (obj.event === 'edit') {
            openForm('编辑用户', data);
        } else if (obj.event === 'del') {
            layer.confirm('确定删除该用户？', function (index) {
                $.post(ctx + 'user/remove', {id: data.id}, function (res) {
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

    // 新增/编辑弹窗
    function openForm(title, data) {
        var d = data || {};
        var html = ''
            + '<form class="layui-form" style="padding:20px 20px 0;" id="userForm">'
            + '  <input type="hidden" name="id" value="' + (d.id || '') + '"/>'
            + '  <div class="layui-form-item"><label class="layui-form-label">姓名</label>'
            + '    <div class="layui-input-block"><input type="text" name="nickname" required class="layui-input" value="' + (d.nickname || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">账号</label>'
            + '    <div class="layui-input-block"><input type="text" name="username" required class="layui-input" value="' + (d.username || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">密码</label>'
            + '    <div class="layui-input-block"><input type="text" name="password" class="layui-input" placeholder="编辑时留空表示不修改" value=""/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">性别</label>'
            + '    <div class="layui-input-block"><select name="sex"><option value="1">男</option><option value="0">女</option></select></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">电话</label>'
            + '    <div class="layui-input-block"><input type="text" name="phoneNumber" class="layui-input" value="' + (d.phoneNumber || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">角色</label>'
            + '    <div class="layui-input-block"><select name="roleId"><option value="1">管理员</option><option value="2">健康管家</option></select></div></div>'
            + '</form>';
        layer.open({
            type: 1, title: title, area: ['420px', '420px'],
            content: html, success: function () { form.render(); },
            btn: ['保存', '取消'], yes: function (index) {
                $.post(ctx + 'user/save', $('#userForm').serialize(), function (res) {
                    if (res.success) {
                        layer.msg('保存成功', {icon: 1});
                        layer.close(index);
                        reload();
                    } else {
                        layer.msg(res.message, {icon: 2});
                    }
                }, 'json');
            }
        });
        // 回显下拉
        if (d.sex !== undefined) { $('select[name="sex"]').val(d.sex); }
        if (d.roleId !== undefined) { $('select[name="roleId"]').val(d.roleId); }
        form.render();
    }
});
