FROM node:22-alpine
# base image from which newer image to be built

WORKDIR /app
# mkdir /app && cd /app

COPY . .
# COPY source to destination
# source "." -- current directory
# destination "." -- container workdirectory
# everything will be copied except files mentioned in .dockerignore

RUN npm install
# run the command while creating new image
# install node modules

EXPOSE 5173
# expose 5173 port from docker container

CMD ["npm", "run", "dev", "--", "--host"]

