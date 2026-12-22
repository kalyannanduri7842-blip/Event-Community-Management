import React from 'react';
import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom';
import { Provider, useSelector } from 'react-redux';
import { RootState, store } from './store/authSlice';
import LoginPage from './pages/LoginPage';
import EventSphereWorkspace from './pages/EventSphereWorkspace';

function Protected({ children }: { children: React.ReactElement }) {
  const user = useSelector((s: RootState) => s.auth.user);
  return user ? children : <Navigate to="/login" replace />;
}

export default function App() {
  return (
    <Provider store={store}>
      <BrowserRouter>
        <Routes>
          <Route path="/login" element={<LoginPage />} />
          <Route path="/eventsphere" element={<Protected><EventSphereWorkspace /></Protected>} />
          <Route path="*" element={<Navigate to="/eventsphere" replace />} />
        </Routes>
      </BrowserRouter>
    </Provider>
  );
}
