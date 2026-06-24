layui.use(['table', 'form', 'layer'], function () {
    var table = layui.table;
    var form = layui.form;
    var layer = layui.layer;
    var $ = layui.$;

    // 构建 id→title 映射（用于显示父菜单名）
    var nameMap = {};
    nameMap[0] = '顶级菜单';
    if (allMenus) {
        for (var i = 0; i < allMenus.length; i++) {
            nameMap[allMenus[i].id] = allMenus[i].title;
        }
    }

    var tableIns = table.render({
        elem: '#menuTable',
        url: ctx + 'menu/listPage',
        method: 'post',
        page: true,
        limit: 100,
        limits: [50, 100, 200],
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
            {field: 'title', title: '菜单名称', width: 150},
            {field: 'parentId', title: '父菜单', width: 130, templet: function (d) { return nameMap[d.parentId] || d.parentId; }},
            {field: 'path', title: '访问路径', width: 180},
            {field: 'icon', title: '图标', width: 140},
            {field: 'sortOrder', title: '排序', width: 80},
            {title: '操作', width: 140, toolbar: '#menuBar', fixed: 'right'}
        ]],
        request: {pageName: 'page', limitName: 'limit'}
    });

    $('#btnSearch').on('click', function () {
        tableIns.reload({where: {title: $('#s_title').val()}, page: {curr: 1}});
    });

    $('#btnAdd').on('click', function () {
        openForm('新增菜单');
    });

    table.on('tool(menuTable)', function (obj) {
        var data = obj.data;
        if (obj.event === 'edit') {
            openForm('编辑菜单', data);
        } else if (obj.event === 'del') {
            layer.confirm('确定删除该菜单？（子菜单需自行处理）', function (index) {
                $.post(ctx + 'menu/remove', {id: data.id}, function (res) {
                    if (res.success) {
                        layer.msg('删除成功', {icon: 1});
                        tableIns.reload();
                    } else {
                        layer.msg(res.message, {icon: 2});
                    }
                }, 'json');
                layer.close(index);
            });
        }
    });

    function buildParentOptions(selected) {
        var html = '<option value="0">顶级菜单</option>';
        if (allMenus) {
            for (var i = 0; i < allMenus.length; i++) {
                var m = allMenus[i];
                html += '<option value="' + m.id + '">' + m.title + '</option>';
            }
        }
        return html;
    }

    function openForm(title, data) {
        var d = data || {};
        var html = ''
            + '<form class="layui-form" style="padding:20px 20px 0;" id="menuForm">'
            + '  <input type="hidden" name="id" value="' + (d.id || '') + '"/>'
            + '  <div class="layui-form-item"><label class="layui-form-label">名称</label>'
            + '    <div class="layui-input-block"><input type="text" name="title" required class="layui-input" value="' + (d.title || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">父菜单</label>'
            + '    <div class="layui-input-block"><select name="parentId">' + buildParentOptions() + '</select></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">访问路径</label>'
            + '    <div class="layui-input-block"><input type="text" name="path" class="layui-input" placeholder="顶级菜单可留空" value="' + (d.path || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">图标class</label>'
            + '    <div class="layui-input-block"><input type="text" name="icon" class="layui-input" placeholder="如 fa fa-sitemap" value="' + (d.icon || '') + '"/></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">排序</label>'
            + '    <div class="layui-input-block"><input type="number" name="sortOrder" class="layui-input" value="' + (d.sortOrder != null ? d.sortOrder : 0) + '"/></div></div>'
            + '</form>';
        layer.open({
            type: 1, title: title, area: ['440px', '420px'],
            content: html,
            btn: ['保存', '取消'],
            success: function () {
                $('select[name="parentId"]').val(d.parentId != null ? d.parentId : 0);
                form.render();
            },
            yes: function (index) {
                $.post(ctx + 'menu/save', $('#menuForm').serialize(), function (res) {
                    if (res.success) {
                        layer.msg('保存成功', {icon: 1});
                        layer.close(index);
                        tableIns.reload();
                    } else {
                        layer.msg(res.message, {icon: 2});
                    }
                }, 'json');
            }
        });
    }
});
