<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html><head><title>Login</title></head><body>
<h1>Employee Portal</h1><h2>Login</h2>
<form action="portal" method="get">
<input type="hidden" name="page" value="home">
<p>Username: <input type="text" name="username"></p>
<p>Password: <input type="password" name="password"></p>
<button type="submit">Login</button>
</form>
<p><a href="portal?page=home">Open demo without login</a></p>
</body></html>
