import axios from "axios";

const API = axios.create({
  baseURL: "http://127.0.0.1:8080",
  timeout: 5000
});

// Global error handler
API.interceptors.response.use(
  (res) => res,
  (err) => {
    console.error("API ERROR:", err.message);
    alert("Backend not running or blocked!");
    return Promise.reject(err);
  }
);

export const registerUser = (data) => API.post("/auth/register", data);
export const loginUser = (data) => API.post("/auth/login", data);
export const getCases = () => API.get("/cases");
export const addCase = (data) => API.post("/cases", data);
export const deleteCase = (id) => API.delete(`/cases/${id}`);