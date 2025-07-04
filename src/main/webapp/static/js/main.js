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
    }).then(({data}) => {
        if (data.success) {
            // 跳转到主页或用户中心
            window.location.href = '/shopping/product';
        } else {
            alert('登录失败：' + (data.message || '请检查邮箱和密码'));
        }
    }).catch(error => {
        console.error('登录请求失败:', error);
        alert('服务器错误，请稍后再试。');
    });
}

function register() {
    // 获取所有输入框
    const inputs = document.querySelectorAll('.ad-auth-form .ad-input');

    // 第一个是姓名，第二个是邮箱，第三个是密码
    const name = inputs[0].value.trim();
    const email = inputs[1].value.trim();
    const password = inputs[2].value.trim();

    // 简单校验
    if (!name || !email || !password) {
        alert("请填写姓名、邮箱和密码！");
        return;
    }

    axios.post('/shopping/register', {
        name: name,
        email: email,
        password: password
    }).then(({data}) => {
        if (data.success) {
            alert('注册成功！');
            // 注册成功后跳转到登录页
            window.location.href = '/shopping/login';
        } else {
            alert('注册失败：' + (data.message || '请检查输入'));
        }
    }).catch(error => {
        console.error('注册请求失败:', error);
        alert('服务器错误，请稍后再试。');
    });
}

function find(str) {
    if (str == null || str == '') {
        alert("查找错误")
    }
    alert("你好找到了" + str)
    // 这里可以添加查找逻辑，比如跳转到搜索结果页面

}

function addToCart(aid, id) {
    // 获取商品数量
    const quantity = document.getElementById('quantityInput').value;
    axios.post('/shopping/cart/add', {aid: aid, id: id, quantity: quantity})
        .then(({data}) => {
            if (data.success) {
                alert('已经成功添加' + data.quantity + '件商品到购物车！');
            } else {
                alert('添加失败：' + (data.message || '请稍后再试'));
            }
        })
        .catch(error => {
            console.error('添加到购物车失败:', error);
            alert('服务器错误，请稍后再试。');
        });
}

function addOneToCart(aid, id) {
    // 获取商品数量
    const quantity = 1; // 每次添加一件商品
    axios.post('/shopping/cart/add', {aid: aid, id: id, quantity: quantity})
        .then(({data}) => {
            if (data.success) {
                alert('已经成功添加' + data.quantity + '件商品到购物车！');
            } else {
                alert('添加失败：' + (data.message || '请稍后再试'));
            }
        })
        .catch(error => {
            console.error('添加到购物车失败:', error);
            alert('服务器错误，请稍后再试。');
        });
}

function addToWishlist(id) {
    axios.post('/shopping/wanted/add', {id: id})
        .then(({data}) => {
            if (data.success) {
                alert('商品已添加到心愿单！');
            } else {
                alert('添加失败：' + (data.message || '请稍后再试'));
            }
        })
        .catch(error => {
            console.error('添加到心愿单失败:', error);
            alert('服务器错误，请稍后再试。');
        });
}

function updateQuantity(productId, delta, aid) {
    if (!aid) {
        alert("请先登录！");
        return;
    }
    // 根据上面 input 的 id 拼接
    const quantityInput = document.getElementById('quantityInput' + productId);
    if (!quantityInput) {
        console.warn("找不到输入框：quantityInput" + productId);
        return;
    }
    // 读取并计算新数量
    let current = parseInt(quantityInput.value) || 0;
    let newQuantity = current + delta;
    if (newQuantity < 1) {
        alert("数量不能小于 1");
        newQuantity = 1; // 保持最小为 1
    }
    // 发送更新请求
    axios.post('/shopping/cart/update', {
        aid: aid,
        id: productId,
        quantity: newQuantity
    })
        .then(({data}) => {
            if (data.success) {
                // 可选择直接更新 input 和小计，而不全页刷新：
                //quantityInput.value = newQuantity;
                location.reload(); // 如果你希望整页刷新
            } else {
                alert("更新失败：" + (data.message || "请稍后再试"));
            }
        })
        .catch(error => {
            console.error("更新购物车失败:", error);
            alert("服务器错误，请稍后再试。");
        });
}

function removeFromCart(productId, aid) {
    if (!aid) {
        alert("请先登录！");
        return;
    }
    axios.post('/shopping/cart/remove', {aid: aid, id: productId})
        .then(({data}) => {
            if (data.success) {
                alert('商品已从购物车中移除！');
                location.reload(); // 刷新页面以更新购物车
            } else {
                alert('移除失败：' + (data.message || '请稍后再试'));
            }
        })
        .catch(error => {
            console.error('移除商品失败:', error);
            alert('服务器错误，请稍后再试。');
        });
}

function moveToCart(productId) {
    axios.post('/shopping/wanted/move-to-cart', {productId: productId})
        .then(({data}) => {
            if (data.success) {
                alert('商品已移至购物车！');
                location.reload(); // 刷新页面以更新购物车
            } else {
                alert('移动失败：' + (data.message || '请稍后再试'));
            }
        })
        .catch(error => {
            console.error('移动商品失败:', error);
            alert('服务器错误，请稍后再试。');
        });
}
