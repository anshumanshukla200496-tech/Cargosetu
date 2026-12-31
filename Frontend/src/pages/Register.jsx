
import { useState } from "react";
import { Link } from "react-router-dom";
import authService from "../services/authService";

function Register() {

    // Form data
    const [formData, setFormData] = useState({
        fullName: "",
        email: "",
        phoneNumber: "",
        password: "",
        confirmPassword: ""
    });

    // UI states
    const [showPassword, setShowPassword] = useState(false);
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    // Handle input changes
    const handleChange = (event) => {
        const { name, value } = event.target;

        setFormData({
            ...formData,
            [name]: value
        });
    };

    // Handle registration
    const handleSubmit = async (event) => {

        event.preventDefault();

        setMessage("");
        setError("");

        if (
            formData.fullName.trim().length < 3 ||
            formData.fullName.trim().length > 100
        ) {
            setError("Name must contain 3–100 characters.");
            return;
        }

        const phoneRegex = /^[6-9][0-9]{9}$/;

        if (!phoneRegex.test(formData.phoneNumber)) {
            setError("Enter a valid 10-digit mobile number.");
            return;
        }

        if (
            formData.password.length < 8 ||
            formData.password.length > 72
        ) {
            setError("Password must contain 8–72 characters.");
            return;
        }

        if (formData.password !== formData.confirmPassword) {
            setError("Passwords do not match.");
            return;
        }

        // Match Spring Boot RegisterRequest DTO
        const userData = {
            fullName: formData.fullName.trim(),
            email: formData.email.trim(),
            phoneNumber: formData.phoneNumber,
            password: formData.password
        };

        try {

            setLoading(true);

            const response = await authService.registerUser(userData);

            console.log("Registered User:", response);

            setMessage("Account created successfully!");

            setFormData({
                fullName: "",
                email: "",
                phoneNumber: "",
                password: "",
                confirmPassword: ""
            });

        } catch (err) {

            console.error("Registration error:", err);

            setError(
                err.response?.data?.message ||
                "Registration failed. Please try again."
            );

        } finally {

            setLoading(false);

        }
    };

    return (

        <div className="container py-5">

            <div className="row justify-content-center">

                <div className="col-md-7 col-lg-6">

                    <div className="card border-0 shadow-lg p-4 p-md-5">

                        <div className="text-center mb-4">

                            <h2 className="fw-bold text-primary">
                                🚚 CargoSetu
                            </h2>

                            <h3 className="fw-bold mt-3">
                                Create Your Account
                            </h3>

                            <p className="text-secondary">
                                Join CargoSetu and simplify transportation.
                            </p>

                        </div>

                        {message && (
                            <div className="alert alert-success">
                                {message}
                            </div>
                        )}

                        {error && (
                            <div className="alert alert-danger">
                                {error}
                            </div>
                        )}

                        <form onSubmit={handleSubmit}>

                            <div className="mb-3">

                                <label className="form-label fw-semibold">
                                    Full Name
                                </label>

                                <input
                                    type="text"
                                    name="fullName"
                                    className="form-control form-control-lg"
                                    placeholder="Enter your full name"
                                    value={formData.fullName}
                                    onChange={handleChange}
                                    maxLength={100}
                                    required
                                />

                            </div>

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
                                    maxLength={254}
                                    required
                                />

                            </div>

                            <div className="mb-3">

                                <label className="form-label fw-semibold">
                                    Mobile Number
                                </label>

                                <input
                                    type="tel"
                                    name="phoneNumber"
                                    className="form-control form-control-lg"
                                    placeholder="Enter 10-digit mobile number"
                                    pattern="[6-9][0-9]{9}"
                                    maxLength={10}
                                    value={formData.phoneNumber}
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
                                        placeholder="Create password"
                                        minLength={8}
                                        maxLength={72}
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

                            <div className="mb-4">

                                <label className="form-label fw-semibold">
                                    Confirm Password
                                </label>

                                <input
                                    type="password"
                                    name="confirmPassword"
                                    className="form-control form-control-lg"
                                    placeholder="Confirm your password"
                                    value={formData.confirmPassword}
                                    onChange={handleChange}
                                    required
                                />

                            </div>

                            <button
                                type="submit"
                                className="btn btn-primary btn-lg w-100"
                                disabled={loading}
                            >
                                {loading
                                    ? "Creating Account..."
                                    : "Create Account"}
                            </button>

                        </form>

                        <div className="text-center mt-4">

                            <span className="text-secondary">
                                Already have an account?
                            </span>

                            <Link
                                to="/login"
                                className="text-primary fw-semibold text-decoration-none ms-1"
                            >
                                Login
                            </Link>

                        </div>

                    </div>

                </div>

            </div>

        </div>

    );
}

export default Register;
