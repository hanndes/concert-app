import React from 'react';
import { useFormik } from 'formik';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';
import * as Yup from 'yup';
import './SignUpForm.css';

const validationSchema = Yup.object({
    username: Yup.string().min(3, 'En az 3 karakter olmalı').required('Zorunlu'),
    email: Yup.string().email('Geçersiz email').required('Zorunlu'),
    password: Yup.string().min(6, 'En az 6 karakter olmalı').required('Zorunlu'),
    confirmPassword: Yup.string()
        .oneOf([Yup.ref('password')], 'Şifreler eşleşmiyor')
        .required('Şifre tekrar zorunlu'),
    budget: Yup.number().min(0, 'Negatif olamaz').required('Zorunlu'),
    term: Yup.boolean().oneOf([true], 'Şartları kabul etmelisiniz')
});

function SignUpForm() {
    const navigate = useNavigate();

    const formik = useFormik({
        initialValues: {
            username: '',
            email: '',
            password: '',
            confirmPassword: '',
            budget: '',
            term: false
        },
        validationSchema,
        onSubmit: async (values, { setSubmitting, setStatus }) => {
            try {
                await axios.post('http://localhost:8083/auth/signup', {
                    username: values.username,
                    email: values.email,
                    password: values.password,
                    budget: values.budget
                });
                setStatus({ success: 'Kayıt başarılı! Yönlendiriliyorsunuz...' });
                setTimeout(() => navigate('/login'), 1500);
            } catch (err) {
                setStatus({ error: 'Kayıt başarısız: ' + (err.response?.data?.message || 'Lütfen bilgileri kontrol edin.') });
            } finally {
                setSubmitting(false);
            }
        }
    });

    return (
        <div className="page-container">
            <main className="main-content">
                <form onSubmit={formik.handleSubmit}>
                    <h2>Kayıt Ol</h2>

                    <input
                        type="text"
                        name="username"
                        placeholder="Kullanıcı Adı"
                        value={formik.values.username}
                        onChange={formik.handleChange}
                        onBlur={formik.handleBlur}
                        style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)' }}
                    />
                    {formik.touched.username && formik.errors.username && <p className="input-error">{formik.errors.username}</p>}

                    <input
                        type="email"
                        name="email"
                        placeholder="Email"
                        value={formik.values.email}
                        onChange={formik.handleChange}
                        onBlur={formik.handleBlur}
                        style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)' }}
                    />
                    {formik.touched.email && formik.errors.email && <p className="input-error">{formik.errors.email}</p>}

                    <input
                        type="password"
                        name="password"
                        placeholder="Şifre"
                        value={formik.values.password}
                        onChange={formik.handleChange}
                        onBlur={formik.handleBlur}
                        style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)' }}
                    />
                    {formik.touched.password && formik.errors.password && <p className="input-error">{formik.errors.password}</p>}

                    <input
                        type="password"
                        name="confirmPassword"
                        placeholder="Şifre Tekrarı"
                        value={formik.values.confirmPassword}
                        onChange={formik.handleChange}
                        onBlur={formik.handleBlur}
                        style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)' }}
                    />
                    {formik.touched.confirmPassword && formik.errors.confirmPassword && (
                        <p className="input-error">{formik.errors.confirmPassword}</p>
                    )}

                    <input
                        type="number"
                        name="budget"
                        placeholder="Bütçe (₺)"
                        value={formik.values.budget}
                        onChange={formik.handleChange}
                        onBlur={formik.handleBlur}
                        style={{ backgroundColor: 'rgba(255, 255, 255, 0.5)' }}
                    />
                    {formik.touched.budget && formik.errors.budget && <p className="input-error">{formik.errors.budget}</p>}

                    <div className="inputDiv" style={{ display: 'flex', alignItems: 'center' }}>
                        <input
                            type="checkbox"
                            name="term"
                            checked={formik.values.term}
                            onChange={formik.handleChange}
                            style={{ width: '20px', height: '12px' }}
                        />
                        <label style={{ marginLeft: '8px' }}>Kullanıcı sözleşmesini kabul ediyorum</label>
                    </div>
                    {formik.touched.term && formik.errors.term && <p className="input-error">{formik.errors.term}</p>}

                    <button type="submit" disabled={formik.isSubmitting}>Kayıt Ol</button>

                    {formik.status?.error && <p style={{ color: 'red' }}>{formik.status.error}</p>}
                    {formik.status?.success && <p style={{ color: 'green' }}>{formik.status.success}</p>}
                </form>
            </main>
        </div>
    );
}

export default SignUpForm;