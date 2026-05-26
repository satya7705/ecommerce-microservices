terraform {
  required_version = ">= 1.5"
  backend "s3" {
    bucket = "ecommerce-tfstate-prod"
    key    = "prod/terraform.tfstate"
    region = "us-east-1"
  }
  required_providers {
    aws = { source = "hashicorp/aws", version = "~> 5.0" }
  }
}
provider "aws" { region = var.aws_region }

module "vpc" {
  source          = "../../modules/vpc"
  name            = "ecommerce-prod"
  cidr            = "10.0.0.0/16"
  azs             = ["us-east-1a","us-east-1b","us-east-1c"]
  private_subnets = ["10.0.1.0/24","10.0.2.0/24","10.0.3.0/24"]
  public_subnets  = ["10.0.101.0/24","10.0.102.0/24","10.0.103.0/24"]
  tags            = local.tags
}
module "eks" {
  source          = "../../modules/eks"
  cluster_name    = "ecommerce-prod"
  cluster_version = "1.29"
  vpc_id          = module.vpc.vpc_id
  subnet_ids      = module.vpc.private_subnets
  node_groups     = { general = { instance_types=["t3.medium"], min_size=2, max_size=10, desired_size=3 } }
  tags            = local.tags
}
module "ecr" {
  source   = "../../modules/ecr"
  services = ["auth-service","user-service","product-service","cart-service","order-service","payment-service","inventory-service","notification-service","shipping-service","api-gateway","frontend"]
  tags     = local.tags
}
module "s3" {
  source       = "../../modules/s3"
  bucket_names = ["ecommerce-assets-prod","ecommerce-logs-prod","ecommerce-tfstate-prod"]
  tags         = local.tags
}
locals {
  tags = { Project="ecommerce", Environment="prod", ManagedBy="terraform" }
}
