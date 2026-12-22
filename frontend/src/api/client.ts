import axios from 'axios';
import type { ApiResponse } from '../types/api';

export const TOKEN_KEY = 'vehiclerent.accessToken';
export const api = axios.create({ baseURL: import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api', headers: { 'Content-Type': 'application/json', Accept: 'application/json' } });
api.interceptors.request.use(config => { const token = localStorage.getItem(TOKEN_KEY); if (token) config.headers.Authorization = `Bearer ${token}`; return config; });
let unauthorizedHandler: (() => void) | undefined;
export function setUnauthorizedHandler(handler: () => void) { unauthorizedHandler = handler; }
api.interceptors.response.use(response => response, error => { if (error.response?.status === 401) unauthorizedHandler?.(); if (error.response?.status === 403 && typeof window !== 'undefined') window.dispatchEvent(new CustomEvent('vehiclerent:forbidden')); return Promise.reject(error); });
export async function unwrap<T>(request: Promise<{ data: ApiResponse<T> }>): Promise<T> { return (await request).data.data; }
export function getErrorMessage(error: unknown): string {
  if (axios.isAxiosError(error)) { const body = error.response?.data as { message?: string; errors?: string[] } | undefined; return [body?.message, ...(body?.errors ?? [])].filter(Boolean).join(' — ') || error.message || 'Request failed'; }
  return error instanceof Error ? error.message : 'Unexpected error';
}
