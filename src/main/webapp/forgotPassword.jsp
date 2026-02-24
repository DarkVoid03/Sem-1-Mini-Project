<!DOCTYPE html>
<html>
<head>
	<title>Forgot Password</title>
	<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>

<h2>Forgot Password</h2>

<form action="ForgotPasswordServlet" method="post">
    Email: <input type="email" name="email" required><br><br>
    <input type="submit" value="Send OTP">
</form>

<a href="login.jsp">Back to Login</a>

</body>
</html>
