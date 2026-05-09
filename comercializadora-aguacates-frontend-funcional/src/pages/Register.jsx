import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import api from "../services/api";
import "../styles/auth.css";

function Register() {

  const navigate = useNavigate();

  const [nombre, setNombre] = useState("");
  const [correo, setCorreo] = useState("");
  const [password, setPassword] = useState("");

  const register = async () => {

    try {

      const response = await api.post("/auth/register", {
        nombre,
        correo,
        password
      });

      alert(response.data);

      navigate("/");

    } catch (error) {

      alert("❌ Error al registrar");
    }
  };

  return (
    <div className="container">

      <div className="card">

        <h1>🌱 Crear Cuenta</h1>

        <input
          type="text"
          placeholder="Nombre"
          value={nombre}
          onChange={(e) => setNombre(e.target.value)}
        />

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

        <button onClick={register}>
          Registrarse
        </button>

        <p>
          ¿Ya tienes cuenta?
          <Link to="/"> Login</Link>
        </p>

      </div>

    </div>
  );
}

export default Register;
