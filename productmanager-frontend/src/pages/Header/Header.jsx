import React from 'react';
import './Header.css';
import {Link} from "react-router-dom";

const Header = () => {
    return (
        <div className="header">
            <h1>Product Management System</h1>
            <div className="header-links">
                <Link to={'/'}><a>Dashboard</a></Link>
                <Link to={'/addProduct'}><a>Add Product</a></Link>
            </div>
        </div>
    );
};

export default Header;