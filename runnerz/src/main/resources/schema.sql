CREATE TABLE IF NOT EXISTS Run (
                                   id INT NOT NULL,
                                   title varchar(250) NOT NULL,
                                   start_time timestamptz NOT NULL,
                                   end_time timestamptz NOT NULL,
                                   kilo_meters INT NOT NULL,
                                   location varchar(10) NOT NULL,
    version INT,
                                   PRIMARY KEY (id)
);

ALTER DATABASE runnerz SET timezone TO 'Asia/Kolkata';