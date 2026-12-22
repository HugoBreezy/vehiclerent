import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

// The existing Spring CORS allowlist is localhost:3000. Keep Vite on that origin
// until the backend's configured CORS origin is deliberately changed.
export default defineConfig({ plugins: [react()], server: { host: 'localhost', port: 3000, strictPort: true } });
