#!/bin/sh


USER_IMAGE="user-service:v0"
WALLET_IMAGE="wallet-service:v0"
BOOKING_IMAGE="booking-service:v0"
DATABASE_IMAGE="h2db-service:latest"
DOCKER_ENV="$(minikube docker-env)"
#minikube start
eval $DOCKER_ENV
# cd ../H2DB
# docker build -t $DATABASE_IMAGE .
# kubectl apply -f h2db-deployment.yaml
# kubectl apply -f service.yaml



cd User
#docker build -t $USER_IMAGE .
kubectl apply -f user-deployment.yaml
kubectl apply -f user-service.yaml


cd ../wallet
#docker build  -t $WALLET_IMAGE .
kubectl apply -f wallet-service-deployment.yaml
kubectl apply -f wallet-service.yaml

cd ../Booking
#docker build -t $BOOKING_IMAGE .
kubectl apply -f booking-deployment.yaml
kubectl apply -f booking-service.yaml

sleep 30

echo "USER SERVICE DEPLOYED ON LOCALHOST:8080"
echo "BOOKING SERVICE DEPLOYED ON LOCALHOST:8081"   
echo "WALLET SERVICE DEPLOYED ON LOCAHOST:8082"

echo "-------------------------------------------"
echo "DEPLOYMENT SUCCESS"
echo "-------------------------------------------" & 


gnome-terminal --tab -e "bash -c `
kubectl port-forward svc/user-service 8080:8080`" & 
gnome-terminal --tab -e "bash -c `
kubectl port-forward svc/wallet-service 8082:8080`" &
gnome-terminal --tab -e "bash -c `kubectl port-forward svc/booking-service 8081:8080`"












