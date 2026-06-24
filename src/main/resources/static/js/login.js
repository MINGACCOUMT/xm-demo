layui.use(['form', 'layer'], function () {
    var form = layui.form;
    var layer = layui.layer;
    var $ = layui.$;

    // 登录提交
    form.on('submit(loginForm)', function (data) {
        $.post(ctx + 'user/login', data.field, function (res) {
            if (res.success) {
                layer.msg('登录成功', {icon: 1, time: 800}, function () {
                    location.href = ctx + 'index';
                });
            } else {
                layer.msg(res.message || '登录失败', {icon: 2});
            }
        }, 'json');
        return false; // 阻止表单默认跳转
    });
});
