# Creates realistic business events against the running application (http://localhost:8089).
$base = if ($env:BASE) { $env:BASE } else { "http://localhost:8089/api/enrollments" }

function Enrol($courseId, $email, $coupon = $null) {
    $body = @{ courseId = $courseId; studentEmail = $email }
    if ($coupon) { $body.couponCode = $coupon }
    try {
        Invoke-RestMethod -Method Post -Uri $base -ContentType "application/json" -Body ($body | ConvertTo-Json) | Out-Null
        "enrol course $courseId $email -> HTTP 201"
    } catch { "enrol course $courseId $email -> HTTP $($_.Exception.Response.StatusCode.value__)" }
}

"course 1: Spring Boot Essentials"
Enrol 1 "asha@mail.example"
Enrol 1 "ravi@mail.example"
Enrol 1 "meena@mail.example"
"course 2: SQL for Beginners"
Enrol 2 "kiran@mail.example" "STUDENT10"
Enrol 2 "priya@mail.example"
Enrol 2 "dev@mail.example"
"course 3: Docker Basics"
Enrol 3 "neha@mail.example"
Enrol 3 "omar@mail.example" "STUDENT10"
"rejected: the same student twice, a course that does not exist"
Enrol 1 "asha@mail.example"
Enrol 2 "kiran@mail.example"
Enrol 99 "asha@mail.example"
"payments that are declined"
foreach ($n in "x1", "x2", "x3") { Enrol 2 "$n@declined.example" }
