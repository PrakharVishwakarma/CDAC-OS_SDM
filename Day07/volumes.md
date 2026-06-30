
> docker volume create products-db-vol

# init.sql is already present in /home/nilesh/os-sdm/Day07/mernapp2/db

> docker run --name my-sql -d -e MYSQL_ROOT_PASSWORD=manager -v products-db-vol:/var/lib/mysql -v /home/nilesh/os-sdm/Day07/mernapp2/db/init.sql:/docker-entrypoint-initdb.d/init.sql mysql:8

# two volumes used here
# vol1 --> -v products-db-vol:/var/lib/mysql (mysql data dir)
# vol2 --> -v /home/nilesh/os-sdm/Day07/mernapp2/db/init.sql:/docker-entrypoint-initdb.d/init.sql

> for next run of my-sql container

> docker run --name my-sql -d -e MYSQL_ROOT_PASSWORD=manager -v products-db-vol:/var/lib/mysql mysql:8

# note: mysql db initialization is done only on first run of the container.

