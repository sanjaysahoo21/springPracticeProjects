import './App.css'
import {BrowserRouter, Route, Routes} from "react-router-dom";
import Header from "./pages/Header/Header.jsx";
import PostProduct from "./pages/Product/PostProduct.jsx";
import UpdateProduct from "./pages/Product/UpdateProduct.jsx";
import Dashboard from "./pages/Dashboard/Dashboard.jsx";

function App() {

  return (
    <>
        <BrowserRouter>
            <Header/>
            <Routes>
                <Route path="/" element={<Dashboard/>} />
                <Route path="/addProduct" element={<PostProduct/>} />
                <Route path="/updateProduct/:id" element={<UpdateProduct/>} />
            </Routes>
        </BrowserRouter>
    </>
  )
}

export default App
