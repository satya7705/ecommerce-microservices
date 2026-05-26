resource "aws_vpc" "main" {
  cidr_block           = var.cidr
  enable_dns_hostnames = true
  enable_dns_support   = true
  tags = merge(var.tags, { Name=var.name })
}
resource "aws_subnet" "public" {
  count                   = length(var.public_subnets)
  vpc_id                  = aws_vpc.main.id
  cidr_block              = var.public_subnets[count.index]
  availability_zone       = var.azs[count.index]
  map_public_ip_on_launch = true
  tags = merge(var.tags, { Name="${var.name}-public-${count.index+1}", "kubernetes.io/role/elb"="1" })
}
resource "aws_subnet" "private" {
  count             = length(var.private_subnets)
  vpc_id            = aws_vpc.main.id
  cidr_block        = var.private_subnets[count.index]
  availability_zone = var.azs[count.index]
  tags = merge(var.tags, { Name="${var.name}-private-${count.index+1}", "kubernetes.io/role/internal-elb"="1" })
}
resource "aws_internet_gateway" "main" {
  vpc_id = aws_vpc.main.id
  tags   = merge(var.tags, { Name=var.name })
}
resource "aws_eip" "nat" { domain="vpc"; tags=merge(var.tags, { Name="${var.name}-nat" }) }
resource "aws_nat_gateway" "main" {
  allocation_id = aws_eip.nat.id
  subnet_id     = aws_subnet.public[0].id
  tags          = merge(var.tags, { Name=var.name })
}
output "vpc_id" { value=aws_vpc.main.id }
output "private_subnets" { value=aws_subnet.private[*].id }
output "public_subnets" { value=aws_subnet.public[*].id }
