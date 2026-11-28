# W2Gather Deployment

## Android APK

### Local debug build

```bash
cd android
./gradlew assembleDebug
# android/app/build/outputs/apk/debug/app-debug.apk
```

### Signed release build

```bash
keytool -genkeypair -v -keystore w2gather-release.jks \
  -alias w2gather -keyalg RSA -keysize 4096 -validity 10000
```

`~/.gradle/gradle.properties` (never committed):

```properties
W2G_RELEASE_STORE_FILE=/absolute/path/w2gather-release.jks
W2G_RELEASE_STORE_PASSWORD=********
W2G_RELEASE_KEY_ALIAS=w2gather
W2G_RELEASE_KEY_PASSWORD=********
```

```bash
cd android && ./gradlew assembleRelease
```

### Publishing a download

The repo ships a prebuilt APK at `dist/W2Gather.apk` and a GitHub Release with the same file.
The stable download URL is:

```
https://github.com/invinsiblesri/W2Gather-Video/releases/latest/download/W2Gather.apk
```

To publish a new build:

```bash
cd android && ./gradlew assembleDebug
cp app/build/outputs/apk/debug/app-debug.apk ../dist/W2Gather.apk
gh release upload v1.0.0 ../dist/W2Gather.apk --clobber
```

## Online backend (planned)

Node.js + TypeScript, Fastify, WebSockets, PostgreSQL.

### Docker

```bash
docker build -t w2gather-backend ./backend
docker run -p 8080:8080 \
  -e DATABASE_URL=postgres://user:pass@host:5432/w2gather \
  -e JWT_SECRET=change-me \
  w2gather-backend
```

### Linux VPS (systemd)

```ini
[Unit]
Description=W2Gather backend
After=network.target

[Service]
WorkingDirectory=/opt/w2gather/backend
ExecStart=/usr/bin/node dist/server.js
Restart=always
Environment=NODE_ENV=production
EnvironmentFile=/opt/w2gather/backend/.env
User=w2gather

[Install]
WantedBy=multi-user.target
```

Reverse proxy (nginx) must terminate TLS and forward `Upgrade`/`Connection` headers for WebSockets:

```nginx
location /ws {
    proxy_pass http://127.0.0.1:8080;
    proxy_http_version 1.1;
    proxy_set_header Upgrade $http_upgrade;
    proxy_set_header Connection "upgrade";
    proxy_read_timeout 3600s;
}
```

### Free-tier reality check

Most free tiers (Render, Railway, Fly, Koyeb) **sleep idle services** or cap WebSocket
duration/connections. A room will drop when the instance sleeps. For reliable online Watch
Together use a small paid VPS, or accept reconnection delays and document them to users.
