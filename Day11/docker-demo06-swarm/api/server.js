const express = require("express");
const mysql = require("mysql2/promise");
const cors = require("cors");
const os = require('os');

const app = express();

app.use(cors());

const PORT = process.env.PORT || 5000;

async function connectDB() {
	return mysql.createConnection({
		host: process.env.DB_HOST,
		user: process.env.DB_USER,
		password: process.env.DB_PASSWORD,
		database: process.env.DB_NAME,
	});
}

app.get("/health", (req, res) => {
    res.status(200).json({
    status: 'OKAY',				// code changed ...
    timestamp: new Date().toISOString(),
    uptime: process.uptime(),
    hostname: os.hostname(),
    platform: os.platform(),
    memoryUsage: process.memoryUsage(),
    nodeVersion: process.version
  });
})

app.get("/products", async (req, res) => {
	try {
		const connection = await connectDB();

		const [rows] = await connection.execute("SELECT * FROM products");

		await connection.end();

		res.json(rows);
	} catch (error) {
		console.error(error);

		res.status(500).json({
			error: "Database connection failed",
		});
	}
});

app.listen(PORT, () => {
	console.log(`API running on port ${PORT}`);
});
