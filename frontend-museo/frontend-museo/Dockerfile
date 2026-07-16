# Stadio 1: Build di Angular
FROM node:22-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build --prod

# Stadio 2: Distribuzione con Nginx
FROM nginx:alpine
# ATTENZIONE: sostituisci 'NOME_PROGETTO' con il nome della cartella
# che viene creata in 'dist/' dopo il comando 'npm run build'
COPY --from=build /app/dist/frontend-museo/browser /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
