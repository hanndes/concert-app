import React from "react";
import "./Footer.css";

export default function Footer() {
    return (
        <footer className="footer">
            <p>© {new Date().getFullYear()} Viva Fiesta. All rights reserved.</p>
            <p>
                <a href="/contact">Contact</a> |
                <a href="https://instagram.com" target="_blank" rel="noreferrer"> Instagram</a> |
                <a href="https://twitter.com" target="_blank" rel="noreferrer"> Twitter</a>
            </p>
        </footer>
    );
}
