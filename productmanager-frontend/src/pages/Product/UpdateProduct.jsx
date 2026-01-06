import React, {useEffect, useState} from 'react';
import './UpdateProduct.css';
import {useNavigate, useParams} from "react-router-dom";
import axios from "axios";

const UpdateProduct = () => {

    const api = axios.create({baseURL: 'http://localhost:8080'})
    
    const {id} = useParams();
    const navigate = useNavigate();

    const [product, setProduct] = useState({
        name: '',
        type: '',
        description: ''
    });

    const handleChange = (e) => {
        const {name, value} = e.target;
        setProduct({...product, [name]: value});
    }

    useEffect(() => {
        const load = async () => {
            try {
                const {data} = await api.get(`/products/product/${id}`);
                setProduct(data);
            } catch (e) {
                console.error("error fetching product", e.message);
            }
        }
        load();
    }, [id]);

    const handleSubmit = async (e) => {
        e.preventDefault();
        console.log("submiting", product);
        // backend api call
        try {
            await api.post('/products/add', product);
            navigate('/');
        }catch (e) {
            console.error("error posting product", e.message);
        }
    }
    
    return (
        <div className="post-product">
            <div className="post-product-container">
                <h1>Post Product</h1>
                <div className="post-product-form">
                    <form className="form" onSubmit={handleSubmit}>
                        <input type="text" placeholder="Product Name" name="name" value={product.name}  onChange={handleChange}/>
                        <input type="text" placeholder="Product Type" name="type" value={product.type} onChange={handleChange}/>
                        <input type="text-area" placeholder="Product description" name="description" value={product.description} onChange={handleChange}/>
                        <button type="submit">Submit</button>
                    </form>
                </div>
            </div>
        </div>
    );
};

export default UpdateProduct;