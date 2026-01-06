import React, {useEffect, useState} from 'react';
import './Dashboard.css';
import axios from 'axios';
import {useNavigate} from "react-router-dom";

const Dashboard = () => {

    const api = axios.create({baseURL: 'http://localhost:8080'});

    const [products, setProducts] = useState([]);

    const navigate = useNavigate();

    useEffect(() => {
        const load = async () => {
            try {
                const response = await api.get('/products/all');
                const data = response.data;
                setProducts(Array.isArray(data) ? data : data?.content ?? []);
            } catch (e) {
                console.error("error fetching products", e.message);
                setProducts([]);
            }
        };
        load();
    }, []);

    const handleDelete = async (id) => {
        try {
            await api.delete(`/products/product/${id}`);
        } catch (e) {
            console.error("error deleting product", e.message);
        }
    };

    const handleUpdate = async (id) => {
        navigate(`/updateProduct/${id}`);
    };

    return (
        <div>
            <h1>Dashboard</h1>
            <table>
                <thead>
                    <tr>
                        <th>Product Name</th>
                        <th>Product Type</th>
                        <th>Product Description</th>
                        <th>Delete</th>
                        <th>Update</th>
                    </tr>
                </thead>
                <tbody>
                    {Array.isArray(products) && products.length > 0 ? (
                        products.map((product) => (
                            <tr key={product.id}>
                                <td>{product.name}</td>
                                <td>{product.type}</td>
                                <td>{product.description}</td>
                                <td><button onClick={() => handleDelete(product.id)}>Delete</button></td>
                                <td><button onClick={() => handleUpdate(product.id)}>Update</button></td>
                            </tr>
                        ))
                    ) : (
                        <tr>
                            <td colSpan="5">No products found.</td>
                        </tr>
                    )}
                </tbody>
            </table>
        </div>
    );
};

export default Dashboard;