package com;

public class sonar {
	

	public class t{
	    public static void main(String[] args) {

	        // SonarCube Installation in Ubuntu:

	        // Step-1:- Install the PostgreSQL if it's not installed on your Ubuntu workstation.
	        // sudo apt install -y postgresql-common postgresql -y

	        // Step-2:- Enable the PostgreSQL database server to automatically start at boot.
	        // sudo systemctl enable postgresql

	        // Step-3:- Start the PostgreSQL database server.
	        // sudo systemctl start postgresql

	        // Step-4:- Log in to the PostgreSQL database server as the postgres user.
	        // sudo -u postgres psql

	        // Step-5:- Create a new sonaruser PostgreSQL role with a strong password.
	        // CREATE ROLE sonaruser with login encrypted password 'your_password';

	        // Step-6:- Create a new sonarqube database.
	        // CREATE DATABASE sonarqube;

	        // Step-7:- Grant the sonaruser role full privileges.
	        // GRANT ALL PRIVILEGES ON DATABASE sonarqube TO sonaruser;

	        // Step-8:- Switch to the sonarqube database.
	        // \c sonarqube
	        // GRANT ALL PRIVILEGES ON SCHEMA public TO sonaruser;

	        // Step-9:- Exit PostgreSQL.
	        // \q

	        // ---------------- Install SonarQube ----------------

	        // Step-1:- sudo apt update
	        // Step-2:- sudo apt install openjdk-17-jdk -y
	        // Step-3:- sudo apt install unzip
	        // Step-4:- java -version

	        // Download SonarQube
	        // sudo wget https://binaries.sonarsource.com/Distribution/sonarqube/sonarqube-25.2.0.102705.zip

	        // Step-5:- unzip sonarqube-25.2.0.102705.zip

	        // Step-6:- sudo mv sonarqube-25.2.0.102705/ /opt/sonarqube

	        // Step-7:- sudo adduser --system --no-create-home --group --disabled-login sonarqube

	        // Step-8:- sudo chown -R sonarqube:sonarqube /opt/sonarqube

	        // ---------------- Install SonarScanner CLI ----------------

	        // Step-1:- wget https://binaries.sonarsource.com/Distribution/sonar-scanner-cli/sonar-scanner-cli-linux-x64.zip

	        // Step-2:- unzip sonar-scanner-cli-linux-x64.zip

	        // Step-3:- sudo mv sonar-scanner-linux-x64/ /opt/sonarscanner

	        // Step-4:- sudo nano /opt/sonarscanner/conf/sonar-scanner.properties

	        // sonar.host.url=127.0.0.1

	        // Step-5:- sudo chmod +x /opt/sonarscanner/bin/sonar-scanner

	        // Step-6:- sudo ln -s/opt/sonarscanner/bin/sonar-scanner /usr/local/bin/sonar-scanner

	        // Step-7:- sonar-scanner -v

	        // ---------------- Configure SonarQube ----------------

	        // Step-1:- sudo nano /opt/sonarqube/conf/sonar.properties

	        // Step-2:- Add:
	        // sonar.jdbc.username=sonaruser
	        // sonar.jdbc.password=your_password
	        // sonar.jdbc.url=jdbc:postgresql://localhost:5432/sonarqube
	        // sonar.web.javaAdditionalOpts=-server
	        // sonar.web.host=0.0.0.0
	        // sonar.web.port=9000

	        // sudo nano /etc/sysctl.conf

	        // Step-3:- Add:
	        // vm.max_map_count=524288
	        // fs.file-max=131072

	        // sudo nano /etc/security/limits.d/99-sonarqube.conf

	        // Step-4:- Add:
	        // sonarqube - nofile 131072
	        // sonarqube - nproc 8192

	        // sudo ufw allow 9000/tcp

	        // sudo apt install ufw -y && sudo ufw allow 22/tcp

	        // Step-5:- sudo ufw reload

	        // Step-6:- sudo ufw status

	        // ---------------- Setup Service ----------------

	        // Step-1:- sudo nano /etc/systemd/system/sonarqube.service

	        /*
	        [Unit]
	        Description=SonarQube service
	        After=syslog.target network.target

	        [Service]
	        Type=forking
	        ExecStart=/opt/sonarqube/bin/linux-x86-64/sonar.sh start
	        ExecStop=/opt/sonarqube/bin/linux-x86-64/sonar.sh stop
	        User=sonarqube
	        Group=sonarqube
	        PermissionsStartOnly=true
	        Restart=always
	        StandardOutput=syslog
	        LimitNOFILE=131072
	        LimitNPROC=8192
	        TimeoutStartSec=5
	        SuccessExitStatus=143

	        [Install]
	        WantedBy=multi-user.target
	        */

	        // sudo systemctl daemon-reload

	        // Step-3:- sudo systemctl enable sonarqube

	        // Step-4:- sudo systemctl start sonarqube

	        // Step-5:- sudo systemctl status sonarqube

	        // sudo reboot now
	    }
	}

}
