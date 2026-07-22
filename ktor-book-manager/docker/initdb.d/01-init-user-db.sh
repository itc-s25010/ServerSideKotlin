#!/usr/bin/env bash
set -e

psql -v ON_ERROR_STOP=1 \
  --username "$POSTGRES_USER" \
  --dbname "$POSTGRES_DB" <<-EOSQL
  CREATE USER kotlin ENCRYPTED PASSWORD 'ktor+exposed';
  CREATE DATABASE book_manager OWNER kotlin;
  GRANT ALL PRIVILEGES ON DATABASE book_manager TO kotlin;
EOSQL