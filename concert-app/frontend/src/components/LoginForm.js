import React, { useState } from "react";
import axios from "axios";
import { Link, useNavigate } from "react-router-dom";
import './LoginForm.css';

function LoginForm() {
    const navigate = useNavigate();
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");

    const handleLogin = async (e) => {
        e.preventDefault();
        try {
            const res = await axios.post("http://localhost:8083/auth/login", {
                username,
                password,
            });
            console.log("Login response:", res.data);
            // ✅ Token'ı "token" adıyla kaydet ki LineUp'da isAuthenticated() çalışsın
            localStorage.setItem("accessToken", res.data.accessToken);
            localStorage.setItem("username", res.data.username);

            // 👈 burası eklendi
            navigate("/lineup"); // veya "/ticket" gibi hedef sayfa
        } catch (err) {
            setError("Giriş başarısız. Lütfen bilgileri kontrol edin.");
        }
    };


    return (
        <div className="hero">
            <div className="login-box">
                <h2>Giriş Yap</h2>
                <form onSubmit={handleLogin}>
                    <input
                        type="text"
                        placeholder="Kullanıcı Adı"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                        required
                    />
                    <input
                        type="password"
                        placeholder="Şifre"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        required
                    />
                    <button type="submit">Login</button>
                    {error && <p className="error">{error}</p>}
                </form>

                {/* 👇 Kayıt Ol Linki */}
                <p className="signup-link">
                    Henüz kayıt olmadın mı? <Link to="/signup">Sign Up</Link>
                </p>
            </div>
        </div>
    );
}

export default LoginForm;
