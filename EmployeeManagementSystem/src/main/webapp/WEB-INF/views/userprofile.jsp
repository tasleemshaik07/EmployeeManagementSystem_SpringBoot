<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Employee Management System</title>

<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: Arial, sans-serif;
}

body {
    background-size: 100% 100%;
    background-position: center;
    background-repeat: no-repeat;
    min-height: 100vh;
    padding-top: 150px;
    transition: background-image 0.5s ease;
}

.welcome-bar {
    position: fixed;
    top: 0;
    width: 100%;
    text-align: center;
    padding: 15px 0;
    font-size: 24px;
    font-weight: bold;
    color: whitesmoke;
    z-index: 1000;
}

nav {
    position: fixed;
    top: 55px;
    width: 100%;
    display: flex;
    justify-content: center;
    gap: 30px;
    padding: 15px 0;
    z-index: 999;
}

nav a {
    color: white;
    text-decoration: none;
    font-weight: bold;
    font-size: 18px;
}

nav a:hover {
   color:#D81B60;
    text-decoration: underline;
}

.container {
    max-width: 1200px;
    margin: 30px auto;
    background: rgba(255,255,255,0.6);
    padding: 30px;
    border-radius: 25px;
    border: 2px solid #444;
    display: none;
}

/* PROFILE CARD */
.profile-card {
    max-width: 500px;
    margin: auto;
    background: white;
    padding: 25px;
    border-radius: 20px;
    box-shadow: 0 6px 20px rgba(0,0,0,0.2);
}

.profile-card h2 {
    text-align: center;
    margin-bottom: 20px;
    color: #D81B60;
}

.profile-row {
    display: flex;
    justify-content: space-between;
    margin-bottom: 12px;
    padding-bottom: 8px;
    border-bottom: 1px solid #ddd;
}

.profile-row span {
    font-weight: bold;
    color: #444;
}

.profile-row p {
    margin: 0;
    color: #222;
}
</style>
</head>

<body>

<div class="welcome-bar">
    <h3>WELCOME TO EMPLOYEE MANAGEMENT SYSTEM</h3>
</div>

<nav>
    <a href="#" onclick="showSection('home')">Home</a>
    <a href="register">Registration</a>
    <a href="loginpage">Login</a>
    <a href="aboutuspage">About Us</a>
    <a href="contactuspage">Contact Us</a>
    <a href="emplogout">Logout</a>
</nav>

<!-- HOME SECTION -->
<div id="home" class="container">

    <h2 style="text-align:center; margin-bottom:20px;">
        Welcome, <%= session.getAttribute("email") %>
    </h2>

    <div class="profile-card">
        <h2>Employee Profile</h2>

        <div class="profile-row">
            <span>ID</span>
            <p>${employee.id}</p>
        </div>

        <div class="profile-row">
            <span>Name</span>
            <p>${employee.name}</p>
        </div>

        <div class="profile-row">
            <span>Email</span>
            <p>${employee.email}</p>
        </div>

        <div class="profile-row">
            <span>Age</span>
            <p>${employee.age}</p>
        </div>

        <div class="profile-row">
            <span>Department</span>
            <p>${employee.department}</p>
        </div>

        <div class="profile-row">
            <span>Mobile</span>
            <p>${employee.mobile}</p>
        </div>

        <div class="profile-row">
            <span>Gender</span>
            <p>${employee.gender}</p>
        </div>

        <div class="profile-row">
            <span>Address</span>
            <p>${employee.address}</p>
        </div>
    </div>

</div>

<script>
function showSection(sectionId) {

    const sections = ['home'];
    const backgrounds = {
        home: 'url("https://i.pinimg.com/1200x/d3/82/40/d38240d535629c210f9a152c22eb8edc.jpg")'
    };

    sections.forEach(id => {
        document.getElementById(id).style.display =
            (id === sectionId) ? 'block' : 'none';
    });

    document.body.style.backgroundImage = backgrounds[sectionId];
}

showSection('home');
</script>

</body>
</html>
