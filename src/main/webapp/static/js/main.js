function login() {
    // 获取所有输入框
    const inputs = document.querySelectorAll('.ad-auth-form .ad-input');

    // 第一个是邮箱，第二个是密码
    const email = inputs[0].value.trim();
    const password = inputs[1].value.trim();

    // 简单校验
    if (!email || !password) {
        alert("请输入邮箱和密码！");
        return;
    }

    axios.post('/shopping/login', {
        email: email,
        password: password
    }).then(({ data }) => {
        if (data.success) {
            alert('登录成功！');
            // 可选：跳转到主页或用户中心
            //window.location.href = '/shopping/home';
            alert('登录成功')
        } else {
            alert('登录失败：' + (data.message || '请检查邮箱和密码'));
        }
    }).catch(error => {
        console.error('登录请求失败:', error);
        alert('服务器错误，请稍后再试。');
    });
}
