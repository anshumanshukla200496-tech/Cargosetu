
import { useState } from "react";

function Hero() {

    // Store form values
    const [formData, setFormData] = useState({
        pickup: "",
        delivery: "",
        weight: ""
    });

    // Handle input changes
    const handleChange = (event) => {
        const { name, value } = event.target;

        setFormData({
            ...formData,
            [name]: value
        });
    };

    // Handle form submission
    const handleSubmit = (event) => {
        event.preventDefault();

        if (formData.pickup.trim().toLowerCase() ===
            formData.delivery.trim().toLowerCase()) {
            alert("Pickup and delivery locations must be different.");
            return;
        }

        console.log("Truck Search Details:", formData);
        alert("Search details captured successfully!");
    };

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

                            <form onSubmit={handleSubmit}>

                                <div className="mb-3">
                                    <label className="form-label fw-semibold">
                                        Pickup Location
                                    </label>

                                    <input
                                        type="text"
                                        name="pickup"
                                        className="form-control form-control-lg"
                                        placeholder="Enter pickup city"
                                        value={formData.pickup}
                                        onChange={handleChange}
                                        required
                                    />
                                </div>

                                <div className="mb-3">
                                    <label className="form-label fw-semibold">
                                        Delivery Location
                                    </label>

                                    <input
                                        type="text"
                                        name="delivery"
                                        className="form-control form-control-lg"
                                        placeholder="Enter destination city"
                                        value={formData.delivery}
                                        onChange={handleChange}
                                        required
                                    />
                                </div>

                                <div className="mb-4">
                                    <label className="form-label fw-semibold">
                                        Cargo Weight
                                    </label>

                                    <select
                                        name="weight"
                                        className="form-select form-select-lg"
                                        value={formData.weight}
                                        onChange={handleChange}
                                        required
                                    >
                                        <option value="">
                                            Select cargo weight
                                        </option>
                                        <option value="BELOW_1_TON">
                                            Below 1 Ton
                                        </option>
                                        <option value="1_5_TONS">
                                            1–5 Tons
                                        </option>
                                        <option value="5_10_TONS">
                                            5–10 Tons
                                        </option>
                                        <option value="ABOVE_10_TONS">
                                            Above 10 Tons
                                        </option>
                                    </select>
                                </div>

                                <button
                                    type="submit"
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
