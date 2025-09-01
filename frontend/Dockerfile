FROM node:20-alpine AS build
WORKDIR /app
COPY src ./src
RUN mkdir -p /dist && cp -r src/* /dist/


FROM nginx:alpine
COPY --from=build /dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/nginx.conf
EXPOSE 80
