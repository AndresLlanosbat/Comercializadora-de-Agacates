import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import api from "../services/api";
import "../styles/auth.css";

function Login() {

  const navigate = useNavigate();

  const [correo, setCorreo] = useState("");
  const [password, setPassword] = useState("");

  const login = async () => {

    try {

      const response = await api.post("/auth/login", {
        correo,
        password
      });

      alert(response.data);

      navigate("/dashboard");

    } catch (error) {

      alert("❌ Error al iniciar sesión");
    }
  };

  return (
    <div className="container">

      <div className="card">

        <h1>🥑 Comercializadora</h1>

        <h2>Iniciar Sesión</h2>

        <input
          type="email"
          placeholder="Correo"
          value={correo}
          onChange={(e) => setCorreo(e.target.value)}
        />

        <input
          type="password"
          placeholder="Contraseña"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />

        <button onClick={login}>
          Ingresar
        </button>

        <p>
          ¿No tienes cuenta?
          <Link to="/register"> Registrarse</Link>
        </p>

      </div>

    </div>
  );
}

export default Login;
