FROM node:22-alpine
# base image from which newer image to be built

WORKDIR /app
# mkdir /app && cd /app

COPY server.js .
COPY package*.json .
# COPY source to destination

RUN npm install
# run the command while creating new image
# install node modules

EXPOSE 3000
# expose 3000 port from docker container

CMD node server.js

