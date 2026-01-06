import React from 'react';
import './PostEmployee.css';
import axios from "axios";

const PostEmployee = () => {

    const baseUrl = 'http://localhost:8080';

    const [formData, setFormData] = React.useState({
        name: '',
        email: '',
        phone: '',
        department: ''
    });

    // new state to track submission and messages
    const [submitting, setSubmitting] = React.useState(false);
    const [message, setMessage] = React.useState('');

    const handleInputChange = (event) => {
        const { name, value } = event.target;
        setFormData(prevState => ({ ...prevState, [name]: value }));
    }

    const handleSubmit = async (event) => {
        event.preventDefault();

        // Basic client-side validation
        if (!formData.name.trim()) {
            alert('Please provide a name');
            return;
        }
        setSubmitting(true);
        setMessage('');
        try {
            const response = await axios.post(`${baseUrl}/employee`, formData);
            // you can inspect response.data for server-returned payload
            console.log('Saved', response.data);
            setMessage('Employee created successfully.');
            // reset form
            setFormData({ name: '', email: '', phone: '', department: '' });
        } catch (err) {
            console.error(err);
            const serverMessage = err?.response?.data?.message || err.message || 'Failed to save employee';
            setMessage(serverMessage);
        } finally {
            setSubmitting(false);
        }
    }

    return (
        <div className="post-employee">
            <h1>Post Employee</h1>
            <form className="post-employee-field" onSubmit={handleSubmit}>
                <input
                    type="text"
                    name="name"
                    placeholder="Name"
                    onChange={handleInputChange}
                    value={formData.name}
                    required
                />
                <input
                    type="email"
                    name="email"
                    placeholder="Email"
                    onChange={handleInputChange}
                    value={formData.email}
                />
                <input
                    type="tel"
                    name="phone"
                    placeholder="Phone"
                    onChange={handleInputChange}
                    value={formData.phone}
                />
                <input
                    type="text"
                    name="department"
                    placeholder="Department"
                    onChange={handleInputChange}
                    value={formData.department}
                />
                <button type="submit" disabled={submitting}>{submitting ? 'Submitting...' : 'Submit'}</button>
            </form>

            {message && <p className="form-message">{message}</p>}
        </div>
    );
};

export default PostEmployee;