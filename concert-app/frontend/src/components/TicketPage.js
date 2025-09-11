import React, { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import TicketForm from './TicketForm';

const API_BASE = 'http://localhost:8083';

function TicketPage() {
    const { id } = useParams();
    const [concert, setConcert] = useState(null);

    useEffect(() => {
        fetch(`${API_BASE}/lineup/${id}`)
            .then(res => res.json())
            .then(data => setConcert(data))
            .catch(() => setConcert(null));
    }, [id]);

    if (!concert) return <p>Yükleniyor...</p>;

    return (
        <div style={{ padding: '30px' }}>
            <h2>{concert.title}</h2>
            <TicketForm concert={concert} />
        </div>
    );
}

export default TicketPage;
