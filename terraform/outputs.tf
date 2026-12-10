output "connection_string" {
  description = "MongoDB Atlas connection string for MONGODB_URI"
  value       = "mongodb+srv://${var.db_username}:${var.db_password}@${trimprefix(mongodbatlas_cluster.cluster.connection_strings[0].standard_srv, "mongodb+srv://")}/franquicias_db?retryWrites=true&w=majority"
  sensitive   = true
}

output "cluster_state" {
  description = "Current state of the Atlas cluster"
  value       = mongodbatlas_cluster.cluster.state_name
}

output "apprunner_url" {
  description = "Public URL of the App Runner service"
  value       = "https://${aws_apprunner_service.app.service_url}"
}
