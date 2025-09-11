import React, { useState, useEffect } from "react";
import "./FestivalSlider.css";
import { Link } from "react-router-dom";
import konserImage from "./konser.webp";
import festImage from "./istfest.jpg";
import shakiraImg from "./shakira.webp";

const festivalData = [
    { title: "Summer Beats Festival", year: "2025" },
    { title: "SHAKIRA", date: "17.12.2025", image: shakiraImg },
    { title: "Live Concert Experience", year: "2025", image: konserImage, isSpecial: true },
    { title: "ISTFEST", image: festImage },
    { promo: true },
];

export default function FestivalSlider() {
    const [index, setIndex] = useState(0);

    useEffect(() => {
        const t = setInterval(() => {
            setIndex((prev) => (prev + 1) % festivalData.length);
        }, 5000);
        return () => clearInterval(t);
    }, []);

    const next = () => setIndex((i) => (i + 1) % festivalData.length);
    const prev = () => setIndex((i) => (i - 1 + festivalData.length) % festivalData.length);

    // 🔒 Güvenli indeks ve slide
    const safeIndex = ((index % festivalData.length) + festivalData.length) % festivalData.length;
    const currentSlide = festivalData[safeIndex];

    return (
        <div className="slider-wrapper">
            {/* Arka plan foto + overlay (opsiyonel zincirleme) */}
            {currentSlide?.image && (
                <div className="concert-wrapper">
                    <img src={currentSlide.image} alt={currentSlide.title || "slide"} className="concert-photo" />
                    <div className="concert-overlay" />
                </div>
            )}

            <button className="arrow-left" onClick={prev}><span>{"<"}</span></button>
            <button className="arrow-right" onClick={next}><span>{">"}</span></button>

            <div className="slider-content">
                {currentSlide?.promo ? (
                    <div className="promo-card">
                        <img src="./discount.png" alt="%10 indirim" className="promo-card__icon" />
                        <div className="promo-card__text">
                            <p><strong>Exclusive 10% Discount</strong> for New Members</p>
                            <Link to="/signup" className="promo-card__link">Sign Up Now</Link>
                        </div>
                    </div>
                ) : (
                    <>
                        <h1 className={currentSlide?.isSpecial ? "special-title" : ""}>
                            {currentSlide?.title}
                        </h1>

                        {(currentSlide?.date || currentSlide?.year) && (
                            <p className="subtitle">{currentSlide?.date ?? currentSlide?.year}</p>
                        )}

                        <Link
                            to="/login"
                            className={`join-button ${currentSlide?.isSpecial ? "special-button" : ""}`}
                        >
                            {currentSlide?.isSpecial ? "Feel the Energy" : "Join the Party"}
                        </Link>
                    </>
                )}
            </div>

            <div className="slider-dots">
                {festivalData.map((_, i) => (
                    <span
                        key={i}
                        className={`dot ${i === safeIndex ? "active" : ""}`}
                        onClick={() => setIndex(i)}
                    />
                ))}
            </div>
        </div>
    );
}
