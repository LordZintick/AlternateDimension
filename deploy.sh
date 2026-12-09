#!/bin/bash

rm -rf docs
npx docusaurus clear
GIT_USER=LordZintick npm run deploy
