FROM node:22-alpine
WORKDIR /app
COPY api/package*.json ./
RUN npm ci
COPY api .
EXPOSE 5000
CMD ["npm", "start"]
