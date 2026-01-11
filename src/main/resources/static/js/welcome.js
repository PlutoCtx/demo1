// 显示登录时间
document.getElementById('loginTime').textContent = new Date().toLocaleString();

function logout() {
    // 这里可以添加退出登录的逻辑
    // 比如清除token等
    alert('您已退出登录');
    window.location.href = '../../templates/auth/login.html';
}