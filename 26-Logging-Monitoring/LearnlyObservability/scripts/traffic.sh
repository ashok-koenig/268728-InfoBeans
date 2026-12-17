#!/usr/bin/env bash
# Creates realistic business events against the running application (http://localhost:8089).
BASE=${BASE:-http://localhost:8089/api/enrollments}

enrol() {   # courseId email [coupon]
  local body="{\"courseId\":$1,\"studentEmail\":\"$2\"$( [ -n "$3" ] && echo ",\"couponCode\":\"$3\"" )}"
  curl -s -o /dev/null -w "enrol course $1 $2 -> HTTP %{http_code}\n" -X POST "$BASE" -H 'Content-Type: application/json' -d "$body"
}

echo "course 1: Spring Boot Essentials"
enrol 1 asha@mail.example
enrol 1 ravi@mail.example
enrol 1 meena@mail.example
echo "course 2: SQL for Beginners"
enrol 2 kiran@mail.example STUDENT10
enrol 2 priya@mail.example
enrol 2 dev@mail.example
echo "course 3: Docker Basics"
enrol 3 neha@mail.example
enrol 3 omar@mail.example STUDENT10
echo "rejected: the same student twice, a course that does not exist"
enrol 1 asha@mail.example
enrol 2 kiran@mail.example
enrol 99 asha@mail.example
echo "payments that are declined"
for n in x1 x2 x3; do enrol 2 $n@declined.example; done
