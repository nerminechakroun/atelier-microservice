"""Notification microservice - entry point.

Run:
    uvicorn app.main:app --reload --port 8084
or:
    python -m app.main
"""

import os
from contextlib import asynccontextmanager

from fastapi import FastAPI
import py_eureka_client.eureka_client as eureka_client

from app.routers import notification


# ==============================
# Port
# ==============================
PORT = int(os.getenv("PORT", "8084"))


# ==============================
# Eureka lifecycle
# ==============================
@asynccontextmanager
async def lifespan(app: FastAPI):

    # ==============================
    # STARTUP : Register in Eureka
    # ==============================
    await eureka_client.init_async(
        eureka_server="http://localhost:8761/eureka",
        app_name="NOTIFICATION",

        instance_ip="127.0.0.1",
        instance_host="localhost",
        instance_port=PORT,

        # Authentication Eureka
        eureka_basic_auth_user="admin",
        eureka_basic_auth_password="1234",

        # Health / Info URLs
        health_check_url=f"http://localhost:{PORT}/health",
        status_page_url=f"http://localhost:{PORT}/info",
        home_page_url=f"http://localhost:{PORT}/"
    )

    print(
        f"NOTIFICATION enregistré dans Eureka sur le port {PORT}"
    )

    yield

    # ==============================
    # SHUTDOWN : Stop Eureka client
    # ==============================
    await eureka_client.stop_async()

    print("NOTIFICATION arrêté et désenregistré de Eureka")


# ==============================
# FastAPI application
# ==============================
app = FastAPI(
    title="Notification Microservice API",
    version="1.0.0",
    description=(
        "Notification microservice (Python / FastAPI, no database). "
        "Only the hello endpoint is implemented; "
        "the notification logic is to be developed by students."
    ),
    contact={
        "name": "Badia Abouhdid"
    },
    servers=[
        {
            "url": f"http://localhost:{PORT}",
            "description": "Local"
        }
    ],
    docs_url="/swagger-ui",
    openapi_url="/v3/api-docs",
    redoc_url="/redoc",
    lifespan=lifespan,
)


# ==============================
# Notification API routes
# ==============================
app.include_router(notification.router)


# ==============================
# Health endpoint for Eureka
# ==============================
@app.get("/health")
async def health():
    return {
        "status": "UP"
    }


# ==============================
# Info endpoint for Eureka
# ==============================
@app.get("/info")
async def info():
    return {
        "app": {
            "name": "Notification",
            "version": "1.0.0",
            "description": "Microservice de gestion des notifications",
            "team": "Nermine Chakroun"
        }
    }


# ==============================
# Run application
# ==============================
if __name__ == "__main__":
    import uvicorn

    uvicorn.run(
        "app.main:app",
        host="0.0.0.0",
        port=PORT,
        reload=True
    )