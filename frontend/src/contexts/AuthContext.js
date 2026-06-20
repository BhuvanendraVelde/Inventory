import React, { createContext, useContext, useEffect, useState } from 'react';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [token, setToken] = useState(() => localStorage.getItem('inventoryToken'));
  const [user, setUser] = useState(() => {
    const stored = localStorage.getItem('inventoryUser');
    return stored ? JSON.parse(stored) : null;
  });

  useEffect(() => {
    if (token) {
      localStorage.setItem('inventoryToken', token);
    } else {
      localStorage.removeItem('inventoryToken');
    }
  }, [token]);

  useEffect(() => {
    if (user) {
      localStorage.setItem('inventoryUser', JSON.stringify(user));
    } else {
      localStorage.removeItem('inventoryUser');
    }
  }, [user]);

  const login = (token, user) => {
    setToken(token);
    setUser(user);
  };

  const logout = () => {
    setToken(null);
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ token, user, login, logout, isAuthenticated: !!token }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  return useContext(AuthContext);
}
