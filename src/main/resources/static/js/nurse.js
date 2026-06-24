layui.use(['table', 'form', 'layer'], function () {
    var table = layui.table;
    var form = layui.form;
    var layer = layui.layer;
    var $ = layui.$;

    // ===================== 护理项目表 =====================
    var contentTable = $('#contentTable');
    var contentIns;
    if (contentTable.length) {
        contentIns = table.render({
            elem: '#contentTable',
            url: ctx + 'nurse/contentPage',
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
                {field: 'nurseContent', title: '项目名称', width: 200},
                {field: 'nursePrice', title: '价格', width: 120},
                {field: 'nurseRemark', title: '备注', width: 240},
                {field: 'createTime', title: '创建时间', width: 170},
                {title: '操作', width: 150, toolbar: '#contentBar', fixed: 'right'}
            ]],
            request: {pageName: 'page', limitName: 'limit'}
        });

        $('#btnSearch').on('click', function () { contentReload(); });
        $('#btnAdd').on('click', function () { contentForm('新增护理项目'); });

        function contentReload() {
            contentIns.reload({
                where: {keyword: $('#s_keyword').val()},
                page: {curr: 1}
            });
        }

        table.on('tool(contentTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'edit') {
                contentForm('编辑护理项目', data);
            } else if (obj.event === 'del') {
                layer.confirm('确定删除该护理项目？', function (index) {
                    $.post(ctx + 'nurse/removeContent', {id: data.id}, function (res) {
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

        function contentForm(title, data) {
            var d = data || {};
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="contentForm">'
                + '  <input type="hidden" name="id" value="' + (d.id || '') + '"/>'
                + '  <div class="layui-form-item"><label class="layui-form-label">项目名称</label>'
                + '    <div class="layui-input-block"><input type="text" name="nurseContent" required class="layui-input" value="' + (d.nurseContent || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">价格</label>'
                + '    <div class="layui-input-block"><input type="text" name="nursePrice" class="layui-input" value="' + (d.nursePrice || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">备注</label>'
                + '    <div class="layui-input-block"><input type="text" name="nurseRemark" class="layui-input" value="' + (d.nurseRemark || '') + '"/></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: title, area: ['420px', '320px'],
                content: html, success: function () { form.render(); },
                btn: ['保存', '取消'], yes: function (index) {
                    $.post(ctx + 'nurse/saveContent', $('#contentForm').serialize(), function (res) {
                        if (res.success) {
                            layer.msg('保存成功', {icon: 1});
                            layer.close(index);
                            contentReload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
        }
    }

    // ===================== 护理等级表 =====================
    var levelTable = $('#levelTable');
    var levelIns;
    if (levelTable.length) {
        levelIns = table.render({
            elem: '#levelTable',
            url: ctx + 'nurse/levelPage',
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
                {field: 'levelName', title: '等级名称', width: 180},
                {field: 'levelDesc', title: '等级说明', width: 320},
                {field: 'createTime', title: '创建时间', width: 170},
                {title: '操作', width: 220, toolbar: '#levelBar', fixed: 'right'}
            ]],
            request: {pageName: 'page', limitName: 'limit'}
        });

        $('#btnSearch').on('click', function () { levelReload(); });
        $('#btnAdd').on('click', function () { levelForm('新增护理等级'); });

        function levelReload() {
            levelIns.reload({
                where: {keyword: $('#s_keyword').val()},
                page: {curr: 1}
            });
        }

        table.on('tool(levelTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'edit') {
                levelForm('编辑护理等级', data);
            } else if (obj.event === 'config') {
                configItems(data);
            } else if (obj.event === 'del') {
                layer.confirm('确定删除该护理等级？', function (index) {
                    $.post(ctx + 'nurse/removeLevel', {id: data.id}, function (res) {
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

        function levelForm(title, data) {
            var d = data || {};
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="levelForm">'
                + '  <input type="hidden" name="id" value="' + (d.id || '') + '"/>'
                + '  <div class="layui-form-item"><label class="layui-form-label">等级名称</label>'
                + '    <div class="layui-input-block"><input type="text" name="levelName" required class="layui-input" value="' + (d.levelName || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">等级说明</label>'
                + '    <div class="layui-input-block"><input type="text" name="levelDesc" class="layui-input" value="' + (d.levelDesc || '') + '"/></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: title, area: ['420px', '260px'],
                content: html, success: function () { form.render(); },
                btn: ['保存', '取消'], yes: function (index) {
                    $.post(ctx + 'nurse/saveLevel', $('#levelForm').serialize(), function (res) {
                        if (res.success) {
                            layer.msg('保存成功', {icon: 1});
                            layer.close(index);
                            levelReload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
        }

        // 配置项目：多选弹层
        function configItems(data) {
            var html = '<div class="layui-form" style="padding:20px;" id="configForm">'
                + '<div class="layui-form-item"><label class="layui-form-label">护理项目</label>'
                + '<div class="layui-input-block" style="max-height:260px;overflow:auto;">';
            for (var i = 0; i < allContents.length; i++) {
                var c = allContents[i];
                html += '<input type="checkbox" name="contentIds" value="' + c.id + '" title="' + c.nurseContent + '"/>';
            }
            html += '</div></div></div>';

            layer.open({
                type: 1, title: '配置护理项目 - ' + data.levelName, area: ['460px', '420px'],
                content: html, success: function () { form.render(); },
                btn: ['保存', '取消'], yes: function (index) {
                    var ids = [];
                    $('input[name="contentIds"]:checked').each(function () {
                        ids.push($(this).val());
                    });
                    $.post(ctx + 'nurse/configLevelItems', {
                        levelId: data.id,
                        contentIds: ids
                    }, function (res) {
                        if (res.success) {
                            layer.msg('配置成功', {icon: 1});
                            layer.close(index);
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });

            // 回显已配置项目
            $.get(ctx + 'nurse/contentsByLevel', {levelId: data.id}, function (res) {
                if (res.success && res.data) {
                    var map = {};
                    for (var i = 0; i < res.data.length; i++) {
                        map[res.data[i].id] = true;
                    }
                    $('input[name="contentIds"]').each(function () {
                        if (map[$(this).val()]) {
                            $(this).prop('checked', true);
                        }
                    });
                    form.render('checkbox');
                }
            }, 'json');
        }
    }

    // ===================== 护理记录表 =====================
    var recordTable = $('#recordTable');
    var recordIns;
    if (recordTable.length) {
        recordIns = table.render({
            elem: '#recordTable',
            url: ctx + 'nurse/recordPage',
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
                {field: 'customerName', title: '客户', width: 120},
                {field: 'nurseContentName', title: '护理项目', width: 140},
                {field: 'staffName', title: '执行人', width: 120},
                {field: 'nurseTime', title: '护理时间', width: 170},
                {field: 'nurseRemark', title: '备注', width: 240},
                {title: '操作', width: 100, toolbar: '#recordBar', fixed: 'right'}
            ]],
            request: {pageName: 'page', limitName: 'limit'}
        });

        $('#btnSearch').on('click', function () {
            var v = $('#s_customerId').val();
            recordIns.reload({
                where: {customerId: v},
                page: {curr: 1}
            });
        });

        $('#btnAdd').on('click', function () { recordForm('新增护理记录'); });

        table.on('tool(recordTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'del') {
                layer.confirm('确定删除该护理记录？', function (index) {
                    $.post(ctx + 'nurse/removeRecord', {id: data.id}, function (res) {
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

        function recordForm(title, data) {
            var d = data || {};
            var contentOpts = '<option value="">请选择项目</option>';
            for (var i = 0; i < contents.length; i++) {
                contentOpts += '<option value="' + contents[i].id + '">' + contents[i].nurseContent + '</option>';
            }
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="recordForm">'
                + '  <input type="hidden" name="id" value="' + (d.id || '') + '"/>'
                + '  <div class="layui-form-item"><label class="layui-form-label">客户ID</label>'
                + '    <div class="layui-input-block"><input type="text" name="customerId" class="layui-input" value="' + (d.customerId || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">护理项目</label>'
                + '    <div class="layui-input-block"><select name="nurseContentId">' + contentOpts + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">执行人ID</label>'
                + '    <div class="layui-input-block"><input type="text" name="userId" class="layui-input" value="' + (d.userId || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">护理时间</label>'
                + '    <div class="layui-input-block"><input type="text" name="nurseTime" id="nurseTime" class="layui-input" value="' + (d.nurseTime || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">备注</label>'
                + '    <div class="layui-input-block"><input type="text" name="nurseRemark" class="layui-input" value="' + (d.nurseRemark || '') + '"/></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: title, area: ['420px', '420px'],
                content: html, success: function () {
                    form.render();
                    layui.laydate.render({elem: '#nurseTime', type: 'datetime'});
                },
                btn: ['保存', '取消'], yes: function (index) {
                    $.post(ctx + 'nurse/saveRecord', $('#recordForm').serialize(), function (res) {
                        if (res.success) {
                            layer.msg('保存成功', {icon: 1});
                            layer.close(index);
                            recordIns.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
            if (d.nurseContentId !== undefined) { $('select[name="nurseContentId"]').val(d.nurseContentId); }
            form.render();
        }
    }
});
