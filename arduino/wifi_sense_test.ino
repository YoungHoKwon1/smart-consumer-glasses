/*
    This sketch establishes a TCP d to a "quote of the day" service.
    It sends a "hello" message, and then prints received data.
*/
#include <ESP8266WiFi.h>
#include <DHT.h>

#ifndef STASSID
#define STASSID "KT_WiFi_2G_54CA" 
#define STAPSK  "bjd64cb275" 
#endif

#define DATAPIN 2 //DHT11 Datapin Number
DHT myDHT11(DATAPIN, DHT11);

//와이파이 정보
const char* ssid     = STASSID;
const char* password = STAPSK;
//url 정보
const char* host = "ci2021sushuglass.dongyangmirae.kr";
const uint16_t port = 80;

//클라이언트
unsigned long previousClientMillis;
int clientInterval = 2000;

//온습도 센서
float fTempC;
float fHumid;

int i = 1;

void setup() {
  Serial.begin(115200);
  Serial.println();
  Serial.println();
  Serial.print("Connecting to ");
  Serial.println(ssid);


  WiFi.mode(WIFI_STA);
  WiFi.begin(ssid, password);

  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print("Wifi failed");
    Serial.print(".");
  }

  Serial.println("");
  Serial.println("WiFi connected");
  Serial.println("IP address: ");
  Serial.println(WiFi.localIP());

  myDHT11.begin();
}

void loop() {
  dhtSensor();
  wifiClient();

  //여기에 딜레이 주셔야해요! 안그러면 계속 저장돼요!
  delay(1000);
}

void dhtSensor() {
  fTempC = myDHT11.readTemperature(false);
  fHumid = myDHT11.readHumidity(false);
  Serial.println(String(i) + "번째 센서 정보 값입니다.");
  Serial.print("온도 : ");
  Serial.println(fTempC);
  Serial.print("습도 : ");
  Serial.println(fHumid);
}

void wifiClient() {
  unsigned long currentClientMillis = millis();

  if (currentClientMillis - previousClientMillis >= clientInterval) { //2초마다
    previousClientMillis = currentClientMillis;

    WiFiClient client; //클라이언트 변수 선
    const int httpPort = 80;

    String path = "/";
    int timeout = millis() + 5000;

    if (!client.connect(host , httpPort)) {
      Serial.println("커넥션 실패!");
      return;
    }

    /*
      client.print(String("GET ") + "/kimjunseo/testsql.jsp?cds=70" + "HTTP/1.1\r\n" +
                 "Host : " + host + "\r\n" +
                 "Connection : close\r\n\r\n");
    */
    String httpTemp = String(fTempC);
    String httpHumid = String(fHumid);
    Serial.println(httpTemp);
    String http_message = "GET /mini/bn2.php?temperature=" + httpTemp + "&humidity=" + httpHumid + " HTTP/1.1";
    client.println(http_message);
    client.println("Host: ci2021sushuglass.dongyangmirae.kr");
    client.println("Connection: close");
    Serial.println(httpTemp);
    client.println();

    while (client.available() == 0) {
      if (timeout - millis() < 0) {
        Serial.println(">>> Client Timeout!!");
        client.stop();
        return;
      }
    }

    while (client.available()) {
      String line = client.readStringUntil('\r');
      Serial.print(line);
    }


  }
}