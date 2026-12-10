variable "atlas_public_key" {
  description = "MongoDB Atlas public API key"
  type        = string
  sensitive   = true
}

variable "atlas_private_key" {
  description = "MongoDB Atlas private API key"
  type        = string
  sensitive   = true
}

variable "atlas_org_id" {
  description = "MongoDB Atlas organization ID"
  type        = string
}

variable "project_name" {
  description = "Atlas project name"
  type        = string
  default     = "administrador-sucursales"
}

variable "db_username" {
  description = "MongoDB database username"
  type        = string
  default     = "appuser"
}

variable "db_password" {
  description = "MongoDB database password"
  type        = string
  sensitive   = true
}

variable "ip_whitelist" {
  description = "IP allowed to connect to Atlas (use 0.0.0.0/0 for any)"
  type        = string
  default     = "0.0.0.0/0"
}

variable "aws_region" {
  description = "AWS region"
  type        = string
  default     = "us-east-1"
}

variable "mongodb_uri" {
  description = "MongoDB Atlas connection string for the app"
  type        = string
  sensitive   = true
}
