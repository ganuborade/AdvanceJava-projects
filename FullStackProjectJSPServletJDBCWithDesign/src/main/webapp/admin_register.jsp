<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Registration</title>
    <style>
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            background: linear-gradient(135deg, #f5f7fa, #c3cfe2);
            padding: 20px;
        }

        .register-card {
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 500px;
        }

        h2 {
            margin-bottom: 24px;
            color: #333333;
            font-size: 26px;
            font-weight: 600;
            text-align: center;
        }

        .form-row {
            display: flex;
            gap: 16px;
        }

        .input-group {
            margin-bottom: 20px;
            flex: 1;
        }

        .input-group label {
            display: block;
            margin-bottom: 8px;
            color: #495057;
            font-size: 14px;
            font-weight: 500;
        }

        .input-group input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ced4da;
            border-radius: 6px;
            font-size: 15px;
            transition: border-color 0.2s ease, box-shadow 0.2s ease;
        }

        .input-group input:focus {
            outline: none;
            border-color: #007bff;
            box-shadow: 0 0 0 3px rgba(0, 123, 255, 0.25);
        }

        /* Removes spin arrows from number input */
        .input-group input[type="number"]::-webkit-outer-spin-button,
        .input-group input[type="number"]::-webkit-inner-spin-button {
            -webkit-appearance: none;
            margin: 0;
        }

        .btn-submit {
            display: block;
            width: 100%;
            padding: 12px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: background-color 0.2s ease;
            margin-top: 10px;
        }

        .btn-submit:hover {
            background-color: #0056b3;
        }

        .login-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            font-size: 14px;
            color: #6c757d;
            text-decoration: none;
        }

        .login-link:hover {
            color: #007bff;
        }
    </style>
</head>
<body>

    <div class="register-card">
        <h2>Create Admin Account</h2>

        <form action="register" method="post">
            
            <!-- First Name & Last Name side-by-side -->
            <div class="form-row">
                <div class="input-group">
                    <label for="fname">First Name</label>
                    <input type="text" id="fname" name="fname" required placeholder="John">
                </div>
                <div class="input-group">
                    <label for="lname">Last Name</label>
                    <input type="text" id="lname" name="lname" required placeholder="Doe">
                </div>
            </div>

            <div class="input-group">
                <label for="aname">Admin Username</label>
                <input type="text" id="aname" name="aname" required placeholder="Choose a username">
            </div>

            <div class="input-group">
                <label for="pwd">Password</label>
                <input type="password" id="pwd" name="pwd" required placeholder="Create a strong password">
            </div>

            <div class="input-group">
                <label for="mailid">Email Address</label>
                <input type="email" id="mailid" name="mailid" required placeholder="name@example.com">
            </div>

            <div class="input-group">
                <label for="phone">Phone Number</label>
                <input type="number" id="phone" name="phone" required placeholder="Enter mobile number">
            </div>

            <button type="submit" class="btn-submit">Submit Registration</button>
        </form>

        <a href="admin_login.jsp" class="login-link">Already have an account? Login here</a>
    </div>

</body>
</html>
