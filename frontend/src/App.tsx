import { lazy, Suspense } from 'react';
import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom';
import { AuthProvider } from './contexts/AuthContext';
import { ProtectedRoute } from './components/ProtectedRoute';
import { AppLayout } from './layouts/AppLayout';
import { LoginPage } from './pages/LoginPage';
import { roleAccess } from './routes/access';

const DashboardPage = lazy(() => import('./pages/DashboardPage').then(module => ({ default: module.DashboardPage })));
const ModulePage = lazy(() => import('./pages/ModulePage').then(module => ({ default: module.ModulePage })));
const ReportsPage = lazy(() => import('./pages/ReportsPage').then(module => ({ default: module.ReportsPage })));
const ProfilePage = lazy(() => import('./pages/ProfilePage').then(module => ({ default: module.ProfilePage })));

function LoadingPage() { return <div className="screen-loading"><span className="spinner-border text-primary"/></div>; }
export function App() {
  return <BrowserRouter><AuthProvider><Suspense fallback={<LoadingPage/>}><Routes>
    <Route path="/login" element={<LoginPage/>}/>
    <Route element={<ProtectedRoute/>}><Route element={<AppLayout/>}>
      <Route index element={<DashboardPage/>}/>
      <Route element={<ProtectedRoute roles={roleAccess.companies}/> }><Route path="companies" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.users}/> }><Route path="users" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.vehicles}/> }><Route path="vehicles" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.drivers}/> }><Route path="drivers" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.bookings}/> }><Route path="bookings" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.approvals}/> }><Route path="approvals" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.allocations}/> }><Route path="allocations" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.trips}/> }><Route path="trips" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.notifications}/> }><Route path="notifications" element={<ModulePage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.reports}/> }><Route path="reports" element={<ReportsPage/>}/></Route>
      <Route element={<ProtectedRoute roles={roleAccess.audit}/> }><Route path="audit" element={<ModulePage/>}/></Route>
      <Route path="profile" element={<ProfilePage/>}/><Route path="*" element={<Navigate to="/" replace/>}/>
    </Route></Route>
  </Routes></Suspense></AuthProvider></BrowserRouter>;
}
