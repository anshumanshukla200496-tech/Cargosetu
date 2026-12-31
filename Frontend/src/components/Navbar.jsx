import { Link } from "react-router-dom";

function Navbar() {
    return (
        <nav className="navbar navbar-expand-lg bg-white shadow-sm">
            <div className="container">

                <Link className="navbar-brand fw-bold fs-3" to="/">
                    🚚 CargoSetu
                </Link>

                <button
                    className="navbar-toggler"
                    type="button"
                    data-bs-toggle="collapse"
                    data-bs-target="#navbarNav"
                >
                    <span className="navbar-toggler-icon"></span>
                </button>

                <div className="collapse navbar-collapse" id="navbarNav">
                    <ul className="navbar-nav ms-auto align-items-lg-center">

                        <li className="nav-item">
                            <Link className="nav-link" to="/">Home</Link>
                        </li>

                        <li className="nav-item">
                            <a className="nav-link" href="#how-it-works">
                                How It Works
                            </a>
                        </li>

                        <li className="nav-item">
                            <a className="nav-link" href="#services">
                                Services
                            </a>
                        </li>

                        <li className="nav-item ms-lg-3">
                            <Link className="btn btn-outline-primary" to="/login">
                                Login
                            </Link>
                        </li>

                        <li className="nav-item ms-lg-2">
                            <Link className="btn btn-primary" to="/register">
                                Get Started
                            </Link>
                        </li>

                    </ul>
                </div>
            </div>
        </nav>
    );
}

export default Navbar;
