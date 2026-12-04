import './Login.css';
import { useState } from 'react';
import { setBasicAuth, clearBasicAuth, getCurrentUser, registerUser } from '../Services/EmployeeService';

function Login({ onLogin }) {

    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');
    const [success, setSuccess] = useState('');
    const [isRegister, setIsRegister] = useState(false);
    const [confirmPassword, setConfirmPassword] = useState('');

    // To register new user.
    const handleRegister = async (e) => {
        e.preventDefault();
        setError('')
        setSuccess('')
        const register = {  // register object have user credentials
            username: username,
            password: password
        }

        // password validation
        if (password !== confirmPassword) {
            setError('Passwords do not match!');
            return;
        }
        if (password.length < 8) {
            setError('Password must contain at least 8 characters!');
            return;
        }
        // Registration API
        try {
            const response = await registerUser(register); //API call to backend (Not protected API)
            alert(response.data.message + "!!   " + "Username : " + response.data.username + "   " + "User Role : " + response.data.role);
            setSuccess("Registration successful! Please login.");
            setUsername('');
            setPassword('');
            setIsRegister(false);
        }
        catch (error) {
            console.error("Error Registering user this time, Try Again" + error);
            setError(error.response?.data?.message || "Already Registered : Please Continue to Login !!  ");// Optional chaining helps in safe accessing properties avoiding null or undefined values
        }
    };


    const handleLogin = async (e) => {
        e.preventDefault();
        setError('');
        setSuccess('');
        try {
            setBasicAuth(username, password); // configure username and password for API request.

            // Verify credentials using a protected API
            const response = await getCurrentUser(); // calling API in backend to get current user info ,if success then allow to logIn into application. else error.
            onLogin(response.data);      // change state of IsloggedIn to true and send actual response(user) to App.js.
        } catch (error) {
            clearBasicAuth();
            setError('Invalid username or password!');
        }
    };

    return (
        <>
            <div className="login-container">
                <div className="login-box">

                    <h2>{isRegister ? 'Create Account' : 'EMS Login'}</h2>

                    <div className="auth-toggle">
                        <button
                            type="button"
                            className={isRegister ? 'active' : ''}
                            onClick={() => {
                                setIsRegister(false);
                                setError('');
                                setSuccess('');
                                setConfirmPassword('');
                            }}
                        >
                            Login
                        </button>

                        <button
                            type="button"
                            className={isRegister ? 'active' : ''}
                            onClick={() => {
                                setIsRegister(true);
                                setError('');
                                setSuccess('');
                                setConfirmPassword('');
                            }}
                        >
                            Register
                        </button>
                    </div>

                    <form onSubmit={isRegister ? handleRegister : handleLogin}>

                        <input
                            type="text"
                            placeholder="Username"
                            value={username}
                            onChange={(e) => setUsername(e.target.value)}
                            required
                        />

                        <input
                            type="password"
                            placeholder="Password"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            required
                        />
                        {isRegister && (
                            <input
                                type="password"
                                placeholder="Confirm Password"
                                value={confirmPassword}
                                onChange={(e) => setConfirmPassword(e.target.value)}
                                required
                            />
                        )}

                        <button type="submit">
                            {isRegister ? 'Register' : 'Login'}
                        </button>

                    </form>

                    {error && <p className="error-message">{error}</p>}
                    {success && <p className="success-message">{success}</p>}

                </div>
            </div>
        </>
    );
}

export default Login;
