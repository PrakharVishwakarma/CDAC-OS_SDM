1. Create an Express backend that exposes a "/health" endpoint. Run this in native machine and in container. Observe the difference.
    ```js
    app.get("/health", (req, res) => {
        res.status(200).json({
            status: 'healthy',
            timestamp: new Date().toISOString(),
            uptime: process.uptime(),
            hostname: os.hostname(),
            platform: os.platform(),
            memoryUsage: process.memoryUsage(),
            nodeVersion: process.version
        });
    })
    ```

2. Serve your static web page `index.html` from nginx webserver. Note that the web page to be served in nginx container folder -- `/usr/share/nginx/html`.
    ```Dockerfile
    # Use the official Nginx image from Docker Hub
    FROM nginx:latest

    # Copy your local index.html to the Nginx default html directory
    COPY index.html /usr/share/nginx/html/index.html

    # Nginx starts automatically by default in the official image, 
    # but you can explicitly define it to run in the foreground
    CMD ["nginx", "-g", "daemon off;"]
    ```

3. Create three html pages i.e. `index.html`, `aboutus.html`, `courses.html`. Serve them from httpd webserver. Note that the web page to be served in httpd container folder -- `/usr/local/apache2/htdocs`.
