
import api from "./api";

const registerUser = async (userData) => {
    const response = await api.post(
        "/api/users/register",
        userData
    );

    return response.data;
};

const authService = {
    registerUser
};

export default authService;
