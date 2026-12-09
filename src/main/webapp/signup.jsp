<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Sign Up - IMS</title>

  <style>
    body {
      background: #f5f7fb;
      margin: 0;
      padding: 0;
      font-family: "Segoe UI", sans-serif;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
    }

    section.content {
      background: #fff;
      padding: 36px 42px;
      border-radius: 12px;
      box-shadow: 0 10px 34px rgba(0,0,0,0.08);
      max-width: 420px;
      width: 100%;
      text-align: center;
    }

    h2 {
      color: #0f172a;
      font-size: 24px;
      margin-bottom: 20px;
      font-weight: 700;
    }

    .msg {
      display: none;
      margin-bottom: 12px;
      padding: 10px;
      border-radius: 8px;
      font-size: 14px;
      text-align: center;
    }
    .msg.error {
      display: block;
      background: #ffe5e5;
      color: #b10000;
      border: 1px solid #f5c2c2;
    }

    label {
      font-weight: 600;
      display: block;
      text-align: left;
      margin-top: 12px;
      margin-bottom: 4px;
    }

    input {
      width: 100%;
      padding: 10px 12px;
      border: 1px solid #d1d5db;
      border-radius: 8px;
      font-size: 15px;
    }

    input:focus {
      border-color: #007bff;
      box-shadow: 0 6px 18px rgba(0,123,255,0.18);
      outline: none;
    }

    button {
      width: 100%;
      margin-top: 18px;
      padding: 12px;
      border: none;
      border-radius: 8px;

      /* UPDATED COLORS */
      background: #007bff;
      color: white;

      font-size: 16px;
      cursor: pointer;
      font-weight: 600;
      transition: 0.2s;
    }

    button:hover {
      background: #0069d9;
      box-shadow: 0 8px 22px rgba(0,123,255,0.20);
      transform: translateY(-2px);
    }

    .hint {
      font-size: 13px;
      color: #6b7280;
      margin-top: 8px;
      text-align: left;
    }

    a {
      color: #007bff;
      text-decoration: none;
      font-weight: 600;
    }
    a:hover { text-decoration: underline; }

  </style>

  <script>
    const TRUSTED_DOMAINS = ["gmail.com", "yahoo.com", "outlook.com", "hotmail.com", "icloud.com"];

    function validateSignupForm() {
      let username = document.getElementById("username").value.trim();
      let email = document.getElementById("email").value.trim();
      let password = document.getElementById("password").value;

      if (username.length === 0 || username.length > 12) {
        showError("Username must be 1 to 12 characters.");
        return false;
      }
      if (!/^[A-Za-z0-9_]{1,12}$/.test(username)) {
        showError("Username can contain letters, numbers, underscore only.");
        return false;
      }
      if (!/^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$/.test(email)) {
        showError("Enter a valid email.");
        return false;
      }
      let domain = email.split("@")[1].toLowerCase();
      if (!TRUSTED_DOMAINS.includes(domain)) {
        showError("Use a trusted email like Gmail, Outlook.");
        return false;
      }
      let pwdRegex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!()_+{}\\[\\]:;\"'<>,.?/\\\\|~`]).{8,}$/;
      if (!pwdRegex.test(password)) {
        showError("Password must contain upper, lower, digit, special char (8+ chars).");
        return false;
      }
      return true;
    }

    function showError(msg) {
      const box = document.getElementById("serverMsg");
      box.textContent = msg;
      box.className = "msg error";
      box.style.display = "block";
    }
  </script>

</head>

<body>
<section class="content">
  <h2>Create Account</h2>

  <%
    String error = (String) request.getAttribute("error");
  %>

  <div id="serverMsg"
       class="msg <%= (error != null) ? "error" : "" %>"
       style="<%= (error != null) ? "display:block;" : "" %>">
    <%= (error != null) ? error : "" %>
  </div>

  <form action="SignupServlet" method="post" onsubmit="return validateSignupForm()">
    <label>Username (max 12 chars):</label>
    <input type="text" name="username" id="username" maxlength="12"
           value="<%= request.getParameter("username") == null ? "" : request.getParameter("username") %>" required>

    <label>Email:</label>
    <input type="email" name="email" id="email"
           value="<%= request.getParameter("email") == null ? "" : request.getParameter("email") %>" required>

    <label>Password:</label>
    <input type="password" name="password" id="password" required>

    <button type="submit">Sign Up</button>

    <p class="hint">Use trusted emails: gmail, outlook, yahoo, icloud...</p>
  </form>

  <p style="margin-top: 14px;">Already have an account?
    <a href="login.html">Login here</a>
  </p>
</section>
</body>
</html>
