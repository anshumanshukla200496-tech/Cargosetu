
import { useState } from "react";

function Login() {

    const [showPassword, setShowPassword] = useState(false);

    const [formData, setFormData] = useState({
        email: "",
        password: ""
    });

    const handleChange = (event) => {
        const { name, value } = event.target;

        setFormData({
            ...formData,
            [name]: value
        });
    };


    const handleSubmit = (event) => {
        event.preventDefault();

        if (formData.password.length < 8) {
            alert("Password must contain at least 8 characters.");
            return;
        }

        console.log("Login Details:", formData);
        alert("Login form validation successful!");
    };


    return (
        <div className="container py-5">
            <div className="row justify-content-center align-items-center">

                <div className="col-md-6 col-lg-5">

                    <div className="card border-0 shadow-lg p-4 p-md-5">

                        <div className="text-center mb-4">

                            <h2 className="fw-bold text-primary">
                                🚚 CargoSetu
                            </h2>

                            <h3 className="fw-bold mt-4">
                                Welcome Back!
                            </h3>

                            <p className="text-secondary">
                                Login to manage your cargo bookings.
                            </p>

                        </div>

                        <form onSubmit={handleSubmit}>

                            <div className="mb-3">

                                <label className="form-label fw-semibold">
                                    Email Address
                                </label>

                                <input
                                    type="email"
                                    name="email"
                                    className="form-control form-control-lg"
                                    placeholder="Enter your email"
                                    value={formData.email}
                                    onChange={handleChange}
                                    required
                                />

                            </div>

                            <div className="mb-3">

                                <label className="form-label fw-semibold">
                                    Password
                                </label>

                                <div className="input-group">

                                    <input
                                        type={showPassword ? "text" : "password"}
                                        name="password"
                                        className="form-control form-control-lg"
                                        placeholder="Enter your password"
                                        value={formData.password}
                                        onChange={handleChange}
                                        required
                                    />

                                    <button
                                        type="button"
                                        className="btn btn-outline-secondary"
                                        onClick={() =>
                                            setShowPassword(!showPassword)
                                        }
                                    >
                                        {showPassword ? "Hide" : "Show"}
                                    </button>

                                </div>

                            </div>

                            <div className="d-flex justify-content-between align-items-center mb-4">

                                <div className="form-check">
                                    <input
                                        className="form-check-input"
                                        type="checkbox"
                                        id="rememberMe"
                                    />

                                    <label
                                        className="form-check-label"
                                        htmlFor="rememberMe"
                                    >
                                        Remember me
                                    </label>
                                </div>

                                <a href="/forgot-password"
                                    className="text-decoration-none">
                                    Forgot Password?
                                </a>

                            </div>

                            <button
                                type="submit"
                                className="btn btn-primary btn-lg w-100"
                            >
                                Login
                            </button>

                        </form>

                        <div className="text-center mt-4">

                            <span className="text-secondary">
                                Don't have an account?
                            </span>

                            <a
                                href="/register"
                                className="text-primary fw-semibold text-decoration-none ms-1"
                            >
                                Register Now
                            </a>

                        </div>

                    </div>

                </div>

            </div>
        </div>
    );
}

export default Login;
