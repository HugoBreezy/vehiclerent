import { createContext, useCallback, useContext, useEffect, useMemo, useState } from 'react';
import type { ReactNode } from 'react';
import { authApi } from '../api/services';
import { getErrorMessage, setUnauthorizedHandler, TOKEN_KEY } from '../api/client';
import type { User } from '../types/api';
interface AuthContextValue { user: User | null; loading: boolean; login: (email: string, password: string) => Promise<void>; logout: () => Promise<void> }
const AuthContext = createContext<AuthContextValue | null>(null);
export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<User | null>(null); const [loading, setLoading] = useState(true);
  const clear = useCallback(() => { localStorage.removeItem(TOKEN_KEY); setUser(null); }, []);
  useEffect(() => { setUnauthorizedHandler(clear); const token = localStorage.getItem(TOKEN_KEY); if (!token) { setLoading(false); return; } authApi.me().then(setUser).catch(clear).finally(() => setLoading(false)); return () => setUnauthorizedHandler(() => {}); }, [clear]);
  const login = useCallback(async (email: string, password: string) => { const result = await authApi.login(email, password); localStorage.setItem(TOKEN_KEY, result.accessToken); setUser(result.user); }, []);
  const logout = useCallback(async () => { try { if (localStorage.getItem(TOKEN_KEY)) await authApi.logout(); } catch { /* The local session must still end if revocation cannot be reached. */ } finally { clear(); } }, [clear]);
  const value = useMemo(() => ({ user, loading, login, logout }), [user, loading, login, logout]);
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}
export function useAuth() { const ctx = useContext(AuthContext); if (!ctx) throw new Error('useAuth must be within AuthProvider'); return ctx; }
export { getErrorMessage };
