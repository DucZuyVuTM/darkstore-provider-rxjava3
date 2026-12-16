FROM krakend:2.10

COPY krakend/config.json /etc/krakend/krakend.json

RUN krakend check -t --lint-no-network -c /etc/krakend/krakend.json

EXPOSE 80

CMD ["krakend", "run", "-d", "-c", "/etc/krakend/krakend.json"]
