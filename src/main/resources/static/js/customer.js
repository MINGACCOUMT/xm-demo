layui.use(['table', 'form', 'layer', 'laydate'], function () {
    var table = layui.table;
    var form = layui.form;
    var layer = layui.layer;
    var laydate = layui.laydate;
    var $ = layui.$;

    // 名称查找：取 map 中 key（id 字符串）对应的名称
    function nameOf(map, id) {
        if (id === null || id === undefined || id === '') { return '-'; }
        return map['' + id] || '-';
    }

    // 选项拼接
    function options(list, valueField, textField, placeholder) {
        var html = '<option value="">' + (placeholder || '请选择') + '</option>';
        for (var i = 0; i < list.length; i++) {
            html += '<option value="' + list[i][valueField] + '">' + list[i][textField] + '</option>';
        }
        return html;
    }

    // 统一 parseData：ResultVo<Page> → layui table
    function parseData(res) {
        var page = res.data || {};
        return {
            "code": res.success ? 0 : 1,
            "msg": res.message,
            "count": page.total,
            "data": page.records
        };
    }

    var requestCfg = {pageName: 'page', limitName: 'limit'};

    // ===================== 入住登记表 =====================
    var customerTable = $('#customerTable');
    if (customerTable.length) {
        var ct = table.render({
            elem: '#customerTable',
            url: ctx + 'customer/customerPage',
            method: 'post',
            page: true,
            limit: 10,
            limits: [10, 20, 50],
            parseData: parseData,
            request: requestCfg,
            cols: [[
                {field: 'id', title: 'ID', width: 70, sort: true},
                {field: 'customerName', title: '姓名', width: 100},
                {field: 'customerSex', title: '性别', width: 70, templet: '#sexTpl'},
                {field: 'customerAge', title: '年龄', width: 70},
                {field: 'bedNo', title: '床位', width: 100},
                {field: 'levelName', title: '护理级别', width: 110},
                {field: 'staffName', title: '管家', width: 110},
                {field: 'manType', title: '类型', width: 90, templet: '#manTypeTpl'},
                {field: 'checkinDate', title: '入住时间', width: 120},
                {field: 'expirationDate', title: '合同到期', width: 120},
                {title: '操作', width: 140, toolbar: '#customerBar', fixed: 'right'}
            ]]
        });

        $('#btnSearch').on('click', function () {
            ct.reload({
                where: {
                    customerName: $('#s_customerName').val(),
                    manType: $('#s_manType').val(),
                    userId: $('#s_userId').val()
                },
                page: {curr: 1}
            });
        });

        $('#btnAdd').on('click', function () {
            openCustomerForm('新增客户');
        });

        table.on('tool(customerTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'edit') {
                openCustomerForm('编辑客户', data);
            } else if (obj.event === 'del') {
                layer.confirm('确定删除该客户？', function (index) {
                    $.post(ctx + 'customer/removeCustomer', {id: data.id}, function (res) {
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

        function openCustomerForm(title, data) {
            var d = data || {};
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="customerForm">'
                + '  <input type="hidden" name="id" value="' + (d.id || '') + '"/>'
                + '  <div class="layui-form-item"><label class="layui-form-label">姓名</label>'
                + '    <div class="layui-input-block"><input type="text" name="customerName" required class="layui-input" value="' + (d.customerName || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">性别</label>'
                + '    <div class="layui-input-block"><select name="customerSex"><option value="0">男</option><option value="1">女</option></select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">年龄</label>'
                + '    <div class="layui-input-block"><input type="text" name="customerAge" class="layui-input" value="' + (d.customerAge || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">床位</label>'
                + '    <div class="layui-input-block"><select name="bedId">' + options(freeBeds, 'id', 'bedNo', '请选择床位') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">护理级别</label>'
                + '    <div class="layui-input-block"><select name="levelId">' + options(levels, 'id', 'levelName', '请选择级别') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">管家</label>'
                + '    <div class="layui-input-block"><select name="userId">' + options(staff, 'id', 'nickname', '请选择管家') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">老人类型</label>'
                + '    <div class="layui-input-block"><select name="manType"><option value="1">自理</option><option value="2">护理</option><option value="3">无管家</option></select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">入住时间</label>'
                + '    <div class="layui-input-block"><input type="text" name="checkinDate" id="checkinDate" class="layui-input" value="' + (d.checkinDate || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">合同到期</label>'
                + '    <div class="layui-input-block"><input type="text" name="expirationDate" id="expirationDate" class="layui-input" value="' + (d.expirationDate || '') + '"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">联系电话</label>'
                + '    <div class="layui-input-block"><input type="text" name="contactTel" class="layui-input" value="' + (d.contactTel || '') + '"/></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: title, area: ['450px', '560px'],
                content: html, success: function () {
                    laydate.render({elem: '#checkinDate', type: 'date'});
                    laydate.render({elem: '#expirationDate', type: 'date'});
                    // 回显下拉
                    if (d.customerSex !== undefined) { $('select[name="customerSex"]').val(d.customerSex); }
                    if (d.bedId !== undefined) { $('select[name="bedId"]').val(d.bedId); }
                    if (d.levelId !== undefined) { $('select[name="levelId"]').val(d.levelId); }
                    if (d.userId !== undefined) { $('select[name="userId"]').val(d.userId); }
                    if (d.manType !== undefined) { $('select[name="manType"]').val(d.manType); }
                    form.render();
                },
                btn: ['保存', '取消'], yes: function (index) {
                    $.post(ctx + 'customer/saveCustomer', $('#customerForm').serialize(), function (res) {
                        if (res.success) {
                            layer.msg('保存成功', {icon: 1});
                            layer.close(index);
                            ct.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
        }
    }

    // ===================== 退住登记表 =====================
    var backdownTableEl = $('#backdownTable');
    if (backdownTableEl.length) {
        var bt = table.render({
            elem: '#backdownTable',
            url: ctx + 'customer/backdownPage',
            method: 'post',
            page: true,
            limit: 10,
            limits: [10, 20, 50],
            parseData: parseData,
            request: requestCfg,
            cols: [[
                {field: 'id', title: 'ID', width: 70, sort: true},
                {field: 'customerName', title: '客户', width: 120},
                {field: 'backdownTime', title: '退住时间', width: 170},
                {field: 'reason', title: '退住原因', minWidth: 180},
                {field: 'auditStatus', title: '状态', width: 90, templet: '#auditStatusTpl'},
                {field: 'auditRemark', title: '审批备注', minWidth: 140},
                {title: '操作', width: 140, toolbar: '#backdownBar', fixed: 'right'}
            ]]
        });

        $('#btnSearch').on('click', function () {
            bt.reload({
                where: {
                    customerId: $('#s_customerId').val(),
                    auditStatus: $('#s_auditStatus').val()
                },
                page: {curr: 1}
            });
        });

        $('#btnAdd').on('click', function () {
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="backdownForm">'
                + '  <div class="layui-form-item"><label class="layui-form-label">客户</label>'
                + '    <div class="layui-input-block"><select name="customerId">' + options(customers, 'id', 'customerName', '请选择客户') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">退住时间</label>'
                + '    <div class="layui-input-block"><input type="text" name="backdownTime" id="backdownTime" class="layui-input"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">退住原因</label>'
                + '    <div class="layui-input-block"><textarea name="reason" class="layui-textarea"></textarea></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: '新增退住登记', area: ['450px', '380px'],
                content: html, success: function () {
                    laydate.render({elem: '#backdownTime', type: 'datetime'});
                    form.render();
                },
                btn: ['保存', '取消'], yes: function (index) {
                    // 默认待审
                    var data = $('#backdownForm').serialize() + '&auditStatus=0';
                    $.post(ctx + 'customer/saveBackdown', data, function (res) {
                        if (res.success) {
                            layer.msg('保存成功', {icon: 1});
                            layer.close(index);
                            bt.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
        });

        table.on('tool(backdownTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'audit') {
                openAudit('退住审批', data, function (status, remark, index) {
                    $.post(ctx + 'customer/auditBackdown', {
                        id: data.id,
                        auditStatus: status,
                        auditRemark: remark
                    }, function (res) {
                        if (res.success) {
                            layer.msg('审批成功', {icon: 1});
                            layer.close(index);
                            bt.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                });
            } else if (obj.event === 'withdraw') {
                layer.confirm('确定撤回该退住申请？', function (index) {
                    $.post(ctx + 'customer/auditBackdown', {
                        id: data.id,
                        auditStatus: 3,
                        auditRemark: ''
                    }, function (res) {
                        if (res.success) {
                            layer.msg('已撤回', {icon: 1});
                            bt.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                    layer.close(index);
                });
            }
        });
    }

    // ===================== 外出登记表 =====================
    var outwardTableEl = $('#outwardTable');
    if (outwardTableEl.length) {
        var ot = table.render({
            elem: '#outwardTable',
            url: ctx + 'customer/outwardPage',
            method: 'post',
            page: true,
            limit: 10,
            limits: [10, 20, 50],
            parseData: parseData,
            request: requestCfg,
            cols: [[
                {field: 'id', title: 'ID', width: 70, sort: true},
                {field: 'customerName', title: '客户', width: 120},
                {field: 'outwardTime', title: '外出时间', width: 170},
                {field: 'expectReturn', title: '预计返回', width: 170},
                {field: 'reason', title: '事由', minWidth: 160},
                {field: 'auditStatus', title: '状态', width: 90, templet: '#auditStatusTpl'},
                {title: '操作', width: 150, toolbar: '#outwardBar', fixed: 'right'}
            ]]
        });

        $('#btnSearch').on('click', function () {
            ot.reload({
                where: {
                    customerId: $('#s_customerId').val(),
                    auditStatus: $('#s_auditStatus').val()
                },
                page: {curr: 1}
            });
        });

        $('#btnAdd').on('click', function () {
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="outwardForm">'
                + '  <div class="layui-form-item"><label class="layui-form-label">客户</label>'
                + '    <div class="layui-input-block"><select name="customerId">' + options(customers, 'id', 'customerName', '请选择客户') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">外出时间</label>'
                + '    <div class="layui-input-block"><input type="text" name="outwardTime" id="outwardTime" class="layui-input"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">预计返回</label>'
                + '    <div class="layui-input-block"><input type="text" name="expectReturn" id="expectReturn" class="layui-input"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">事由</label>'
                + '    <div class="layui-input-block"><textarea name="reason" class="layui-textarea"></textarea></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: '新增外出登记', area: ['450px', '420px'],
                content: html, success: function () {
                    laydate.render({elem: '#outwardTime', type: 'datetime'});
                    laydate.render({elem: '#expectReturn', type: 'datetime'});
                    form.render();
                },
                btn: ['保存', '取消'], yes: function (index) {
                    var data = $('#outwardForm').serialize() + '&auditStatus=0';
                    $.post(ctx + 'customer/saveOutward', data, function (res) {
                        if (res.success) {
                            layer.msg('保存成功', {icon: 1});
                            layer.close(index);
                            ot.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
        });

        table.on('tool(outwardTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'audit') {
                openAudit('外出审批', data, function (status, remark, index) {
                    $.post(ctx + 'customer/auditOutward', {
                        id: data.id,
                        auditStatus: status,
                        auditRemark: remark
                    }, function (res) {
                        if (res.success) {
                            layer.msg('审批成功', {icon: 1});
                            layer.close(index);
                            ot.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                });
            } else if (obj.event === 'withdraw') {
                layer.confirm('确定撤回该申请？', function (index) {
                    $.post(ctx + 'customer/auditOutward', {
                        id: data.id,
                        auditStatus: 3,
                        auditRemark: ''
                    }, function (res) {
                        if (res.success) {
                            layer.msg('已撤回', {icon: 1});
                            layer.close(index);
                            ot.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                });
            }
        });
    }

    // ===================== 膳食日历表 =====================
    var mealTableEl = $('#mealTable');
    if (mealTableEl.length) {
        var mt = table.render({
            elem: '#mealTable',
            url: ctx + 'customer/mealPage',
            method: 'post',
            page: true,
            limit: 10,
            limits: [10, 20, 50],
            parseData: parseData,
            request: requestCfg,
            cols: [[
                {field: 'id', title: 'ID', width: 70, sort: true},
                {
                    field: 'customerId', title: '客户', width: 120, templet: function (d) {
                        return nameOf(customerMap, d.customerId);
                    }
                },
                {
                    field: 'foodId', title: '食品', width: 140, templet: function (d) {
                        return nameOf(foodMap, d.foodId);
                    }
                },
                {field: 'mealDate', title: '用餐日期', width: 130},
                {field: 'mealType', title: '餐次', width: 100},
                {title: '操作', width: 100, toolbar: '#mealBar', fixed: 'right'}
            ]]
        });

        $('#btnSearch').on('click', function () {
            mt.reload({
                where: {customerId: $('#s_customerId').val()},
                page: {curr: 1}
            });
        });

        $('#btnAdd').on('click', function () {
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="mealForm">'
                + '  <div class="layui-form-item"><label class="layui-form-label">客户</label>'
                + '    <div class="layui-input-block"><select name="customerId">' + options(customers, 'id', 'customerName', '请选择客户') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">食品</label>'
                + '    <div class="layui-input-block"><select name="foodId">' + options(foods, 'id', 'foodName', '请选择食品') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">用餐日期</label>'
                + '    <div class="layui-input-block"><input type="text" name="mealDate" id="mealDate" class="layui-input"/></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">餐次</label>'
                + '    <div class="layui-input-block"><select name="mealType"><option value="早餐">早餐</option><option value="午餐">午餐</option><option value="晚餐">晚餐</option></select></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: '新增膳食', area: ['450px', '400px'],
                content: html, success: function () {
                    laydate.render({elem: '#mealDate', type: 'date'});
                    form.render();
                },
                btn: ['保存', '取消'], yes: function (index) {
                    $.post(ctx + 'customer/saveMeal', $('#mealForm').serialize(), function (res) {
                        if (res.success) {
                            layer.msg('保存成功', {icon: 1});
                            layer.close(index);
                            mt.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
        });

        table.on('tool(mealTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'del') {
                layer.confirm('确定删除该记录？', function (index) {
                    $.post(ctx + 'customer/removeMeal', {id: data.id}, function (res) {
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
    }

    // ===================== 饮食喜好表 =====================
    var preferenceTableEl = $('#preferenceTable');
    if (preferenceTableEl.length) {
        var pt = table.render({
            elem: '#preferenceTable',
            url: ctx + 'customer/preferenceList',
            method: 'post',
            page: true,
            limit: 10,
            limits: [10, 20, 50],
            // preference 接口返回 List 而非 Page，单独处理
            parseData: function (res) {
                var list = res.data || [];
                return {
                    "code": res.success ? 0 : 1,
                    "msg": res.message,
                    "count": list.length,
                    "data": list
                };
            },
            request: requestCfg,
            cols: [[
                {field: 'id', title: 'ID', width: 70, sort: true},
                {
                    field: 'customerId', title: '客户', width: 140, templet: function (d) {
                        return nameOf(customerMap, d.customerId);
                    }
                },
                {
                    field: 'foodId', title: '食品', width: 160, templet: function (d) {
                        return nameOf(foodMap, d.foodId);
                    }
                },
                {field: 'preferenceType', title: '喜好类型', width: 120}
            ]].concat([{title: '操作', width: 100, toolbar: '#preferenceBar', fixed: 'right'}])
        });

        $('#btnSearch').on('click', function () {
            pt.reload({
                where: {customerId: $('#s_customerId').val()},
                page: {curr: 1}
            });
        });

        $('#btnAdd').on('click', function () {
            var html = ''
                + '<form class="layui-form" style="padding:20px 20px 0;" id="preferenceForm">'
                + '  <div class="layui-form-item"><label class="layui-form-label">客户</label>'
                + '    <div class="layui-input-block"><select name="customerId">' + options(customers, 'id', 'customerName', '请选择客户') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">食品</label>'
                + '    <div class="layui-input-block"><select name="foodId">' + options(foods, 'id', 'foodName', '请选择食品') + '</select></div></div>'
                + '  <div class="layui-form-item"><label class="layui-form-label">喜好类型</label>'
                + '    <div class="layui-input-block"><select name="preferenceType"><option value="喜欢">喜欢</option><option value="忌口">忌口</option></select></div></div>'
                + '</form>';
            layer.open({
                type: 1, title: '新增喜好', area: ['450px', '340px'],
                content: html, success: function () { form.render(); },
                btn: ['保存', '取消'], yes: function (index) {
                    $.post(ctx + 'customer/savePreference', $('#preferenceForm').serialize(), function (res) {
                        if (res.success) {
                            layer.msg('保存成功', {icon: 1});
                            layer.close(index);
                            pt.reload();
                        } else {
                            layer.msg(res.message, {icon: 2});
                        }
                    }, 'json');
                }
            });
        });

        table.on('tool(preferenceTable)', function (obj) {
            var data = obj.data;
            if (obj.event === 'del') {
                layer.confirm('确定删除该记录？', function (index) {
                    $.post(ctx + 'customer/removePreference', {id: data.id}, function (res) {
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
    }

    // ===================== 审批弹窗（通用） =====================
    function openAudit(title, data, callback) {
        var html = ''
            + '<form class="layui-form" style="padding:20px 20px 0;" id="auditForm">'
            + '  <div class="layui-form-item"><label class="layui-form-label">审批结果</label>'
            + '    <div class="layui-input-block"><select name="auditStatus"><option value="1">通过</option><option value="2">驳回</option></select></div></div>'
            + '  <div class="layui-form-item"><label class="layui-form-label">备注</label>'
            + '    <div class="layui-input-block"><textarea name="auditRemark" class="layui-textarea"></textarea></div></div>'
            + '</form>';
        layer.open({
            type: 1, title: title, area: ['420px', '300px'],
            content: html, success: function () { form.render(); },
            btn: ['提交', '取消'], yes: function (index) {
                var status = $('#auditForm select[name="auditStatus"]').val();
                var remark = $('#auditForm textarea[name="auditRemark"]').val();
                callback(status, remark, index);
            }
        });
    }
});
