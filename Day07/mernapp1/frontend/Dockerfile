# Stage 1 -- Docker Build
FROM node:22-alpine AS builder
WORKDIR /app
COPY . .
RUN npm install
RUN npm run build

# Stage 2 -- Docker Build
FROM httpd
COPY --from=builder /app/dist /usr/local/apache2/htdocs

