
import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
import tailwindcss from '@tailwindcss/vite'

export default defineConfig({
  base: '/Neurofleetx_Infosys_springboard/',
  plugins: [react(), tailwindcss()],
})
