import React, { useState } from 'react';
import './TicketForm.css';
import { useNavigate } from 'react-router-dom';

function TicketForm({ concert }) {
    const [count, setCount] = useState(1);
    const [payment, setPayment] = useState('Kredi Kartı');
    const [message, setMessage] = useState('');
    const username = localStorage.getItem("username");
    const token = localStorage.getItem("accessToken");
    const navigate = useNavigate();

    const handleBuy = async () => {
        // ✅ Auth kontrolü
        if (!token || !username) {
            alert("Lütfen önce giriş yapın.");
            navigate("/login");
            return;
        }

        // ✅ Stok kontrolü
        if (concert.remaining === 0 || count > concert.remaining) {
            alert("Yeterli bilet kalmadı!");
            return;
        }

        try {
            console.log("🔧 Token being sent:", token);
            console.log("🔧 Concert ID:", concert.id);
            console.log("🔧 Quantity:", count);

            const response = await fetch('http://localhost:8083/tickets/buy', {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json',
                    'Authorization': `Bearer ${token}`
                },
                body: JSON.stringify({
                    tickets: [{
                        concertId: concert.id,
                        quantity: count
                    }],
                    paymentMethod: payment
                })
            });

            if (response.ok) {
                const result = await response.json();

                // ✅ Kullanıcı dostu mesaj
                const concertName = result.concertName || concert.title || "Konser";
                const qty = (typeof result.quantity === "number") ? result.quantity : count;

                setMessage(`🎉 ${concertName} konserine ${qty} bilet alındı!`);
                setCount(1);
            } else {
                const error = await response.text();
                alert(`❌ Hata: ${error}`);
            }
        } catch (error) {
            console.error('Bilet satın alma hatası:', error);
            alert("❌ Bir hata oluştu. Lütfen tekrar deneyin.");
        }
    };

    return (
        <div className="ticket-box">
            <img
                src={`http://localhost:8083${concert.imageUrl || "/images/placeholder-concert.jpg"}`}
                alt={concert.title}
            />

            <h2 style={{
                textAlign: "center",
                color: "white",
                margin: "10px 0 0 0",
                fontSize: "24px"
            }}>
                {concert.title}
            </h2>

            <div className="details">
                📅 {concert.concertDate?.replace("T", " ").slice(0, 16)} <br />
                💵 {concert.price} ₺ <br />
                👥 Kalan: {concert.remaining ?? '—'}
            </div>

            <div className="quantity-selector">
                <button onClick={() => setCount(Math.max(1, count - 1))}>-</button>
                <span>{count}</span>
                <button onClick={() => setCount(count + 1)}>+</button>
            </div>

            <div className="total-price">Sum: {count * concert.price} ₺</div>

            <button
                className="buy-button"
                onClick={handleBuy}
                disabled={concert.remaining === 0 || count > concert.remaining}
            >
                Bileti Satın Al
            </button>

            {message && <div className="success-message">{message}</div>}
        </div>
    );
}

export default TicketForm;
