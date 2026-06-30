FROM node:22-alpine

WORKDIR /app

COPY . .

RUN npm install

ENV DB_HOST=my-sql
ENV DB_NAME=store
ENV DB_USER=root
ENV DB_PASSWORD=@912580Pkvms75

CMD ["node", "server.js"]