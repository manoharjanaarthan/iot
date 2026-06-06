const int LED_PIN = 8;

void setup() {

  pinMode(LED_PIN, OUTPUT);
  digitalWrite(LED_PIN, LOW);

  Serial.begin(9600);
}

void loop() {

  if (Serial.available()) {

    String command = Serial.readStringUntil('\n');

    command.trim();

    if(command.equals("ALERT")) {

      digitalWrite(LED_PIN, HIGH);

      delay(5000);

      digitalWrite(LED_PIN, LOW);
    }
  }
}