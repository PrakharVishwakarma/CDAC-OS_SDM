
## Q & A
1. Difference between vercel/leafify and dockerized build?
    - vercel/leafify provides managed service for Node/React applications. They fetch the code from the GIT, build it and execute in container/virtual machine. So the build and deploy process is automated. Paid service (Free trial).
    - We learned the manual process where we get the code, build it and deploy it in container. These containers can run in local machine or your own cloud VMs.

2. Docker image built on Apple M1/M2 doesn't work on PC.
    - Apple Mx series is ARM architecture. PC is x86 architecture. 
    - By default docker image built on Apple M1/M2 is for ARM64 arch. Similarly image built on PC is for x86_64 arch.
    - While building the image, we can specify the target arch/platform.
        > docker buildx build --platform linux/amd64,linux/arm64 -t yourname/app:latest --push .
    - While making Dockerfile, we can make it architecture aware.
        > FROM --platform=$TARGETPLATFORM node:22-alpine

