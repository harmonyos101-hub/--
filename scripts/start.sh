#!/usr/bin/env bash
set -euo pipefail

DB_HOST="${DB_HOST:-localhost}"
DB_PORT="${DB_PORT:-3306}"
DB_NAME="${DB_NAME:-mood_companion}"
DB_USER="${DB_USER:-root}"
DB_PASSWORD="${DB_PASSWORD:-password}"

if ! command -v mysql >/dev/null 2>&1; then
  echo "mysql client not found. Please install MySQL client tools." >&2
  exit 1
fi

export MYSQL_PWD="${DB_PASSWORD}"
mysql -h "${DB_HOST}" -P "${DB_PORT}" -u "${DB_USER}" -e "CREATE DATABASE IF NOT EXISTS ${DB_NAME} DEFAULT CHARSET utf8mb4;"
unset MYSQL_PWD

mvn spring-boot:run
