layui.use(['table', 'form', 'layer', 'laydate'], function () {
    var table = layui.table;
    var form = layui.form;
    var layer = layui.layer;
    var laydate = layui.laydate;
    var $ = layui.$;

    // ============ 客户/项目/管家 id→名称 映射 ============
    function buildMap(list, idKey, nameKey) {
        var m = {};
        if (list) {
            for (var i = 0; i < list.length; i++) {
                m[list[i][idKey]] = list[i][nameKey];
            }
        }
        return m;
    }
    var customerMap = buildMap(customers, 'id', 'customerName');
    var contentMap = buildMap(contents, 'id', 'nurseContent');
    var staffMap = buildMap(staff, 'id', 'nickname');

    // ============ 1. 日常护理录入表 ============
    var dailyNurseTable = $('#dailyNurseTable');
    if (dailyNurseTable.length) {
        var tableIns = table.render({
            elem: '#dailyNurseTable',
            url: ctx + 'health/dailyNursePage',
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
                {field: 'nurseRemark', title: '备注', minWidth: 160},
                {title: '操作', width: 100, toolbar: '#nurseBar', fixed: 'right'}
            ]],
            request: {pageName: 'page', limitName: 'limit'}
        });

        $('#btnSearch').on('click', function () {
            tableIns.reload({
                where: {customerId: $('#s_customerId').val()},
                page: {curr: 1}
            });
        });

        $('#btnAdd').on('click', function () {
            openNurseForm('新增护理记录');
        });

        table.on('tool(dailyNurseTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'del') {
                layer.confirm('确定删除该护理记录？', function (index) {
                    $.post(ctx + 'health/removeNurseRecord', {id: data.id}, function (res) {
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

        function openNurseForm(title, data) {
            var d = data || {};
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="nurseForm">'
                + '  <div class="layui-form-item"><label class="layui-form-label">客户</label>'
                + '    <div class="layui-input-block"><select name="customerId"><option value="">请选择客户</option>'
                + buildOptions(customers, 'id', 'customerName')
                + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">护理项目</label>'
                + '    <div class="layui-input-block"><select name="nurseContentId"><option value="">请选择项目</option>'
                + buildOptions(contents, 'id', 'nurseContent')
                + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">执行人</label>'
                + '    <div class="layui-input-block"><select name="userId"><option value="">请选择执行人</option>'
                + buildOptions(staff, 'id', 'nickname')
                + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">护理时间</label>'
                + '    <div class="layui-input-block"><input type="text" name="nurseTime" id="nurseTime" class="layui-input" placeholder="留空为当前时间"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">备注</label>'
                + '    <div class="layui-input-block"><input type="text" name="nurseRemark" class="layui-input"/></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: title, area: ['420px', '400px'],
                content: html, success: function () {
                    form.render();
                    laydate.render({elem: '#nurseTime', type: 'datetime'});
                },
                btn: ['保存', '取消'], yes: function (index) {
                    $.post(ctx + 'health/saveNurseRecord', $('#nurseForm').serialize(), function (res) {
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
    }

    // ============ 2. 服务关注表 ============
    var serviceCareTable = $('#serviceCareTable');
    if (serviceCareTable.length) {
        var careIns = table.render({
            elem: '#serviceCareTable',
            url: ctx + 'health/serviceCarePage',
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
                {field: 'buyTime', title: '购买时间', width: 170},
                {field: 'expireTime', title: '到期时间', width: 170},
                {field: 'price', title: '价格', width: 110},
                {title: '操作', width: 150, toolbar: '#careBar', fixed: 'right'}
            ]],
            request: {pageName: 'page', limitName: 'limit'}
        });

        $('#btnSearch').on('click', function () {
            careIns.reload({
                where: {customerId: $('#s_customerId').val()},
                page: {curr: 1}
            });
        });

        // 购买服务（多选项目批量添加）
        $('#btnBuy').on('click', function () {
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="buyForm">'
                + '  <div class="layui-form-item"><label class="layui-form-label">客户</label>'
                + '    <div class="layui-input-block"><select name="customerId"><option value="">请选择客户</option>'
                + buildOptions(customers, 'id', 'customerName')
                + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">护理项目</label>'
                + '    <div class="layui-input-block" id="contentCheckbox">'
                + buildContentCheckbox()
                + '    </div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">到期时间</label>'
                + '    <div class="layui-input-block"><input type="text" name="expireTime" id="expireTime" class="layui-input"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">价格</label>'
                + '    <div class="layui-input-block"><input type="text" name="price" class="layui-input" placeholder="可选"/></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: '购买服务', area: ['460px', '460px'],
                content: html, success: function () {
                    form.render();
                    laydate.render({elem: '#expireTime', type: 'datetime'});
                },
                btn: ['保存', '取消'], yes: function (index) {
                    var contentIds = [];
                    $('#contentCheckbox input[name="contentIds"]:checked').each(function () {
                        contentIds.push($(this).val());
                    });
                    if (contentIds.length === 0) {
                        layer.msg('请选择至少一个护理项目', {icon: 2});
                        return;
                    }
                    $.post(ctx + 'health/buyService', {
                        customerId: $('#buyForm [name="customerId"]').val(),
                        'contentIds': contentIds,
                        expireTime: $('#expireTime').val(),
                        price: $('#buyForm [name="price"]').val()
                    }, function (res) {
                        if (res.success) {
                            layer.msg('购买成功', {icon: 1});
                            layer.close(index);
                            careIns.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
        });

        table.on('tool(serviceCareTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'del') {
                layer.confirm('确定删除该服务条目？', function (index) {
                    $.post(ctx + 'health/removeCustItem', {id: data.id}, function (res) {
                        if (res.success) {
                            layer.msg('删除成功', {icon: 1});
                            obj.del();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                    layer.close(index);
                });
            } else if (obj.event === 'renew') {
                var html = ''
                    + '<form class="layui-form" style="padding:20px 20px 0;" id="renewForm">'
                    + '  <input type="hidden" name="id" value="' + data.id + '"/>'
                    + '  <div class="layui-form-item"><label class="layui-form-label">到期时间</label>'
                    + '    <div class="layui-input-block"><input type="text" name="expireTime" id="renewExpireTime" class="layui-input"/></div></div>'
                    + '</form>';
                layer.open({
                    type: 1, title: '续费', area: ['380px', '200px'],
                    content: html, success: function () {
                        laydate.render({elem: '#renewExpireTime', type: 'datetime'});
                    },
                    btn: ['保存', '取消'], yes: function (index) {
                        $.post(ctx + 'health/renew', {
                            id: data.id,
                            expireTime: $('#renewExpireTime').val()
                        }, function (res) {
                            if (res.success) {
                                layer.msg('续费成功', {icon: 1});
                                layer.close(index);
                                careIns.reload();
                            } else {
                                layer.msg(res.message, {icon: 2});
                            }
                        }, 'json');
                    }
                });
            }
        });
    }

    // ============ 3. 服务对象设置表 ============
    var settingTable = $('#serviceCustomerSettingTable');
    if (settingTable.length) {
        // 该表用客户 list 数据本地渲染（客户量不大）
        var settingIns = table.render({
            elem: '#serviceCustomerSettingTable',
            data: customers || [],
            page: false,
            cols: [[
                {field: 'id', title: 'ID', width: 70},
                {field: 'customerName', title: '客户姓名', width: 140},
                {
                    title: '当前管家', width: 160, templet: function (d) {
                        return staffMap[d.userId] || (d.userId ? d.userId : '未设置');
                    }
                },
                {field: 'contactTel', title: '联系电话', width: 150},
                {title: '操作', width: 130, toolbar: '#settingBar', fixed: 'right'}
            ]]
        });

        $('#btnSearch').on('click', function () {
            var kw = ($('#s_customerName').val() || '').trim();
            var filtered = (customers || []).filter(function (c) {
                return !kw || (c.customerName || '').indexOf(kw) >= 0;
            });
            settingIns.reload({data: filtered});
        });

        table.on('tool(serviceCustomerSettingTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'set') {
                var html = ''
                    + '<form class="layui-form" style="padding:20px 20px 0;" id="setForm">'
                    + '  <input type="hidden" name="customerId" value="' + data.id + '"/>'
                    + '  <div class="layui-form-item"><label class="layui-form-label">客户</label>'
                    + '    <div class="layui-input-block"><input type="text" class="layui-input" disabled value="' + (data.customerName || '') + '"/></div></div>'
                    + '  <div class="layui-form-item"><label class="layui-form-label">健康管家</label>'
                    + '    <div class="layui-input-block"><select name="userId"><option value="">请选择管家</option>'
                    + buildOptions(staff, 'id', 'nickname')
                    + '</select></div></div>'
                    + '</form>';
                layer.open({
                    type: 1, title: '设置管家', area: ['380px', '240px'],
                    content: html, success: function () { form.render(); },
                    btn: ['保存', '取消'], yes: function (index) {
                        $.post(ctx + 'health/saveServiceObject', {
                            customerId: data.id,
                            userId: $('#setForm [name="userId"]').val()
                        }, function (res) {
                            if (res.success) {
                                layer.msg('设置成功', {icon: 1});
                                layer.close(index);
                                // 更新本地数据
                                data.userId = parseInt($('#setForm [name="userId"]').val(), 10) || null;
                                obj.update(data);
                            } else {
                                layer.msg(res.message, {icon: 2});
                            }
                        }, 'json');
                    }
                });
                // 回显当前管家
                if (data.userId !== undefined && data.userId !== null) {
                    $('#setForm [name="userId"]').val(data.userId);
                    form.render();
                }
            }
        });
    }

    // ============ 工具函数 ============
    function buildOptions(list, idKey, nameKey) {
        var s = '';
        if (list) {
            for (var i = 0; i < list.length; i++) {
                s += '<option value="' + list[i][idKey] + '">' + list[i][nameKey] + '</option>';
            }
        }
        return s;
    }

    function buildContentCheckbox() {
        var s = '';
        if (contents) {
            for (var i = 0; i < contents.length; i++) {
                s += '<input type="checkbox" name="contentIds" value="' + contents[i].id + '" title="' + contents[i].nurseContent + '" lay-skin="primary"/>';
            }
        }
        return s || '<span style="color:#999;">暂无护理项目</span>';
    }
});
