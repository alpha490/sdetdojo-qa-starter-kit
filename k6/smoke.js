import http from "k6/http";
import { check, sleep } from "k6";

// Run locally: k6 run k6/smoke.js
// Comparison guide: https://sdetdojo.in/k6-vs-jmeter-vs-gatling.html
export const options = {
  vus: 5,
  duration: "20s",
  thresholds: {
    http_req_failed: ["rate<0.01"],
    http_req_duration: ["p(95)<500"],
  },
};

export default function () {
  const res = http.get("https://jsonplaceholder.typicode.com/users/1");
  check(res, {
    "status is 200": (r) => r.status === 200,
    "has user email": (r) => Boolean(r.json("email")),
  });
  sleep(1);
}
