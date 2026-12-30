
function Navbar() {
    return (
        <nav className="navbar navbar-expand-lg bg-white shadow-sm">
            <div className="container">

                <a className="navbar-brand fw-bold fs-3" href="/">
                    🚚 CargoSetu
                </a>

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
                            <a className="nav-link" href="/">Home</a>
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
                            <button className="btn btn-outline-primary">
                                Login
                            </button>
                        </li>

                        <li className="nav-item ms-lg-2">
                            <button className="btn btn-primary">
                                Get Started
                            </button>
                        </li>

                    </ul>
                </div>
            </div>
        </nav>
    );
}

export default Navbar;
