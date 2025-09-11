import React, { useEffect, useState } from "react";
import "./LineUp.css";
import { useNavigate } from "react-router-dom";

// ✅ Proxy kullanmak için relative URL
// const API_BASE = "http://localhost:8083"; // ❌ Bu CORS sorunu yaratıyor
const API_BASE = ""; // ✅ Proxy sayesinde relative URL kullanabiliriz

function isAuthenticated() {
    const token = localStorage.getItem("accessToken");
    console.log("🔍 Token check:", token);
    console.log("🔍 Is authenticated:", !!token);
    return !!token;
}

function absolutize(url) {
    if (!url) return "/images/placeholder-concert.jpg";
    if (url.startsWith("http")) return url;
    // ✅ Images için backend URL'i kullanıyoruz
    return `http://localhost:8083${url.startsWith("/") ? "" : "/"}${url}`;
}

export default function LineUp() {
    const [page, setPage] = useState(0);
    const size = 8;
    const [data, setData] = useState({ content: [], totalPages: 0 });

    const navigate = useNavigate();

    useEffect(() => {
        console.log("🔍 Fetching data from:", `/lineup?page=${page}&size=${size}&sort=concertDate,desc`);

        // ✅ Relative URL kullanarak proxy üzerinden istek
        fetch(`/lineup?page=${page}&size=${size}&sort=concertDate,desc`)
            .then(res => {
                console.log("🔍 Response status:", res.status);
                return res.json();
            })
            .then(json => {
                console.log("🔍 API Response:", json);
                console.log("🔍 Content array length:", json.content?.length);
                setData(json);
            })
            .catch(error => {
                console.error("🔍 API Error:", error);
                setData({ content: [], totalPages: 0 });
            });
    }, [page]);

    const concerts = data.content || [];
    console.log("🔍 Concerts to render:", concerts.length);

    return (
        <div className="lineup">
            <h2>CONCERTS</h2>
            {concerts.length === 0 ? (
                <p>Henüz konser bulunamadı.</p>
            ) : (
                <div className="concert-list">
                    {concerts.map(c => (
                        <div
                            className="concert-card clickable"
                            key={c.id}
                            onClick={() => {
                                if (!isAuthenticated()) {
                                    navigate("/login");
                                } else {
                                    navigate(`/ticket/${c.id}`);
                                }
                            }}
                        >
                            <img
                                src={absolutize(c.imageUrl)}
                                alt={c.title}
                                onError={(e) => (e.currentTarget.src = "/images/placeholder-concert.jpg")}
                            />
                            <h3>{c.title}</h3>
                            <p><strong>Date & Time:</strong> {String(c.concertDate).replace("T"," ").slice(0,16)}</p>
                            <p><strong>Price:</strong> {c.price} ₺</p>
                        </div>
                    ))}
                </div>
            )}

            {/* 📌 Footer pagination */}
            <footer className="pager-footer">
                <button disabled={page === 0} onClick={() => setPage(p => p - 1)}>Previous</button>
                <span> Page {page + 1} / {Math.max(data.totalPages || 1, 1)} </span>
                <button
                    disabled={page + 1 >= (data.totalPages || 1)}
                    onClick={() => setPage(p => p + 1)}
                >
                    Next
                </button>
            </footer>
        </div>
    );
}