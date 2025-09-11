import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import "./SignUpForm.css";


function SignUpForm() {
    console.log("SignUpForm render"); // Konsolda görmelisin
    const navigate = useNavigate();
    const [username, setUsername] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [budget, setBudget] = useState("");
    const [error, setError] = useState("");
    const [success, setSuccess] = useState("");

    const handleSignup = async (e) => {
        e.preventDefault();
        try {
            await axios.post("http://localhost:8083/auth/signup", {
                username,
                password,
                email,
                budget,
            });
            setSuccess("Kayıt başarılı! Artık giriş yapabilirsiniz.");
            setError("");
            setTimeout(() => {
                navigate("/login");
            }, 1500); // 1.5 saniye sonra yönlendir

        } catch (err) {
            console.log(err.response?.data); // detaylı hata mesajı
            setError("Kayıt başarısız: " + (err.response?.data?.message || "Lütfen bilgileri kontrol edin."));
            setSuccess("");
        }
    };

    return (
        <div className="page-container">
            <main className="main-content">
                <form onSubmit={handleSignup}>
                    <h2>Kayıt Ol</h2>
                    <input style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)'}}
                        type="text"
                        placeholder="Kullanıcı Adı"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                        required
                    />
                    <input style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)'}}
                        type="email"
                        placeholder="Email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        required
                    />
                    <input style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)'}}
                        type="password"
                        placeholder="Şifre"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        required
                    />
                    <input style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)'}}
                        type="number"
                        placeholder="Bütçe (₺)"
                        value={budget}
                        onChange={(e) => setBudget(e.target.value)}
                        required
                    />
                    <button type="submit">Kayıt Ol</button>
                    {error && <p style={{ color: "red" }}>{error}</p>}
                    {success && <p style={{ color: "green" }}>{success}</p>}
                </form>
            </main>

        </div>
    );

}

export default SignUpForm;
