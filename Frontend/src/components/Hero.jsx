
function Hero() {
    return (
        <section className="hero-section py-5">
            <div className="container py-5">

                <div className="row align-items-center">

                    {/* Left Content */}
                    <div className="col-lg-6 mb-5 mb-lg-0">

                        <span className="badge bg-primary-subtle text-primary mb-3 p-2">
                            India's Smart Cargo Booking Platform
                        </span>

                        <h1 className="display-4 fw-bold mb-3">
                            Move Your Cargo.
                            <span className="text-primary"> Anywhere.</span>
                        </h1>

                        <p className="lead text-secondary mb-4">
                            Book reliable trucks, connect with verified drivers
                            and transport your goods without hassle.
                        </p>

                        <div className="d-flex gap-3 flex-wrap">
                            <span>✓ Easy Booking</span>
                            <span>✓ Reliable Drivers</span>
                            <span>✓ Transparent Pricing</span>
                        </div>

                    </div>

                    {/* Right Search Form */}
                    <div className="col-lg-6">

                        <div className="card border-0 shadow-lg p-4">

                            <h3 className="fw-bold mb-1">
                                Find Your Truck
                            </h3>

                            <p className="text-muted mb-4">
                                Enter your transport details
                            </p>

                            <form>

                                <div className="mb-3">
                                    <label className="form-label fw-semibold">
                                        Pickup Location
                                    </label>

                                    <input
                                        type="text"
                                        className="form-control form-control-lg"
                                        placeholder="Enter pickup city"
                                    />
                                </div>

                                <div className="mb-3">
                                    <label className="form-label fw-semibold">
                                        Delivery Location
                                    </label>

                                    <input
                                        type="text"
                                        className="form-control form-control-lg"
                                        placeholder="Enter destination city"
                                    />
                                </div>

                                <div className="mb-4">
                                    <label className="form-label fw-semibold">
                                        Cargo Weight
                                    </label>

                                    <select className="form-select form-select-lg">
                                        <option value="">Select cargo weight</option>
                                        <option>Below 1 Ton</option>
                                        <option>1–5 Tons</option>
                                        <option>5–10 Tons</option>
                                        <option>Above 10 Tons</option>
                                    </select>
                                </div>

                                <button
                                    type="button"
                                    className="btn btn-primary btn-lg w-100"
                                >
                                    Search Available Trucks →
                                </button>

                            </form>

                        </div>

                    </div>

                </div>
            </div>
        </section>
    );
}

export default Hero;
