import { Navigate, Outlet } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import type { Role } from '../types/api';
export function ProtectedRoute({ roles }: { roles?: Role[] }) { const { user, loading } = useAuth(); if (loading) return <div className="screen-loading"><span className="spinner-border text-primary" /></div>; if (!user) return <Navigate to="/login" replace />; if (roles && !roles.includes(user.role)) return <Navigate to="/" replace />; return <Outlet />; }
