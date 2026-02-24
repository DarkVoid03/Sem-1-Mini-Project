<!DOCTYPE html>
<html>
<head>
	<title>Reset Password</title>
	<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>

<h2>Reset Password</h2>

<form action="ResetPasswordServlet" method="post">
    <input type="hidden" name="email" value="<%= request.getParameter("email") %>">

    OTP: <input type="text" name="otp" required><br><br>
    New Password: <input type="password" name="password" required><br><br>

    <input type="submit" value="Reset Password">
</form>

</body>
</html>
