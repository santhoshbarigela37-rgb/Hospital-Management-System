# Test cases
| Input/action | Expected result |
|---|---|
| Register patient 101, Alex, 25, Fever | Success |
| Register ID 101 again | Duplicate ID error |
| Search 101 | Patient details |
| Search 999 | Not found |
| Add doctor 201, Sam, General | Success |
| Book patient 101 with doctor 201 at a future time | Appointment created |
| Book same slot again | Conflict error |
| Queue patient 101 | Added |
| Consult next | Patient 101 removed from queue |
| Consult empty queue | Error |
| Bill 101 with 500, 200, 300 | Total INR 1000.00 |
| Negative fee | Error |
