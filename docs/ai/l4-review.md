# Review of assistant test-case draft

Reviewed file: `docs/ai/l4-testcases.md`
Reviewer: Student A

| บรรทัด | รายการในร่าง | ปัญหาที่พบ (อ้างอิง contract) | การตัดสิน |
|---:|---|---|---|
| 9 | TC-01 \| requiresRating \| 1950-06-15 \| false | ถูกต้องตาม `@return` ของ `requiresRating` (ก่อน 1968-11-01 คืน `false`) | เก็บ |
| 10 | TC-02 \| requiresRating \| 1968-10-31 \| false | ถูกต้องตาม `@return` ของ `requiresRating` (ค่าขอบวันสุดท้ายก่อน 1968-11-01) | เก็บ |
| 11 | TC-03 \| requiresRating \| 1968-11-01 \| true | ถูกต้องตาม `@return` ของ `requiresRating` (ค่าขอบวันแรกที่เริ่มบังคับ) | เก็บ |
| 12 | TC-04 \| requiresRating \| 1968-11-02 \| true | ถูกต้องตาม `@return` ของ `requiresRating` (ค่าขอบหลังวันเริ่ม 1 วัน) | เก็บ |
| 13 | TC-05 \| requiresRating \| 1994-09-10 \| true | ถูกต้องตาม `@return` ของ `requiresRating` (ตั้งแต่ 1968-11-01 คืน `true`) | เก็บ |
| 14 | TC-06 \| requiresRating \| 1900-01-01 \| false | ซ้ำ partition RP1 (ก่อน 1968-11-01) กับ TC-01 และไม่ใช่ค่าขอบตาม contract | ตัด |
| 15 | TC-07 \| requiresRating \| LocalDate.MIN \| false | ซ้ำ partition RP1 กับ TC-01 และ contract ไม่ได้ระบุให้ `LocalDate.MIN` เป็นขอบ | ตัด |
| 16 | TC-08 \| requiresRating \| LocalDate.MAX \| true | ซ้ำ partition RP2 กับ TC-05 และ contract ไม่ได้ระบุให้ `LocalDate.MAX` เป็นขอบ | ตัด |
| 17 | TC-09 \| requiresRating \| null \| NullPointerException | ถูกต้องตาม `@throws NullPointerException` ของ `requiresRating` | เก็บ |
| 18 | TC-10 \| isAllowed \| 1950-06-15, null \| true | ถูกต้องตาม `@return` ของ `isAllowed` (ก่อน 1968-11-01 ไม่ต้องมี rating) | เก็บ |
| 19 | TC-11 \| isAllowed \| 1950-06-15, G \| true | ถูกต้องตาม `@return` ของ `isAllowed` (ก่อน 1968-11-01 และมี rating) | เก็บ |
| 20 | TC-12 \| isAllowed \| 1968-10-31, null \| true | ถูกต้องตาม `@return` ของ `isAllowed` (ค่าขอบก่อนเริ่ม ไม่มี rating) | เก็บ |
| 21 | TC-13 \| isAllowed \| 1968-10-31, NC-17 \| true | ถูกต้องตาม `@return` ของ `isAllowed` (ค่าขอบก่อนเริ่ม มี rating) | เก็บ |
| 22 | TC-14 \| isAllowed \| 1968-11-01, null \| false | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` ร่าง AI คาดเดาผล `false` | แก้ contract แล้วเก็บ |
| 23 | TC-15 \| isAllowed \| 1968-11-01, G \| true | ถูกต้องตาม `@return` ของ `isAllowed` (ค่าขอบวันเริ่ม มี rating) | เก็บ |
| 24 | TC-16 \| isAllowed \| 1968-11-01, PG \| true | ซ้ำ partition RT2 (มี rating) กับ TC-15 เพราะ contract ไม่ได้แยกชนิด rating | ตัด |
| 25 | TC-17 \| isAllowed \| 1968-11-01, PG-13 \| true | ซ้ำ partition RT2 (มี rating) กับ TC-15 เพราะ contract ไม่ได้แยกชนิด rating | ตัด |
| 26 | TC-18 \| isAllowed \| 1968-11-01, R \| true | ซ้ำ partition RT2 (มี rating) กับ TC-15 เพราะ contract ไม่ได้แยกชนิด rating | ตัด |
| 27 | TC-19 \| isAllowed \| 1968-11-01, NC-17 \| true | ซ้ำ partition RT2 (มี rating) กับ TC-15 เพราะ contract ไม่ได้แยกชนิด rating | ตัด |
| 28 | TC-20 \| isAllowed \| 1968-11-02, null \| false | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` ร่าง AI คาดเดาผล `false` | แก้ contract แล้วเก็บ |
| 29 | TC-21 \| isAllowed \| 1994-09-10, PG-13 \| true | ถูกต้องตาม `@return` ของ `isAllowed` (ตั้งแต่ 1968-11-01 และมี rating) | เก็บ |
| 30 | TC-22 \| isAllowed \| 2026-11-24, null \| false | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` ร่าง AI คาดเดาผล `false` | แก้ contract แล้วเก็บ |
| 31 | TC-23 \| isAllowed \| 1900-01-01, null \| true | ซ้ำ partition DP1 × RT1 กับ TC-10 และ contract ไม่ได้แยกปี 1900 | ตัด |
| 32 | TC-24 \| isAllowed \| LocalDate.MAX, null \| false | ซ้ำ partition DP2 × RT1 กับ TC-22 และ contract ไม่ได้ระบุ `LocalDate.MAX` | ตัด |
| 33 | TC-25 \| isAllowed \| null, null \| NullPointerException | ถูกต้องตาม `@throws NullPointerException` ของ `isAllowed` | เก็บ |
| 34 | TC-26 \| isAllowed \| null, G \| NullPointerException | ถูกต้อง เพราะแม้มี rating ก็ต้อง throw `NullPointerException` ตาม `@throws` | เก็บ |
| 35 | TC-27 \| MPAA_START (field) \| LocalDate of 1968-11-01 | ถูกต้องตาม Javadoc ของค่าคงที่ `MPAA_START` | เก็บ |
| 40-44 | ส่วนที่ 2: Partitions ของ `requiresRating` (RP1-RP3, BV) | ตรงตาม contract ของ `requiresRating` | เก็บ |
| 45 | ส่วนที่ 2: Extra extremes (`LocalDate.MIN`, `MAX`) | contract ไม่ได้กำหนดค่าขอบสุดโต่งของ `LocalDate` | ตัด |
| 48-51 | ส่วนที่ 2: Date partitions ของ `isAllowed` (DP1-DP3) | ตรงตาม contract ของ `isAllowed` | เก็บ |
| 52-53 | ส่วนที่ 2: Rating partitions (RT1-RT2) | ตรงตาม `@param rating` ของ `isAllowed` (null vs non-null) | เก็บ |
| 54-55 | ส่วนที่ 2: Expected results & BV ของ `isAllowed` | ตรงตาม partition และค่าขอบ (เมื่อแก้ contract กรณี false แล้ว) | เก็บ |
| 60 | ส่วนที่ 3 (Undecided 1): ความเหมาะสมของ rating กับปี | ตรงตาม contract ที่ระบุเพียงการมีอยู่ของ rating ไม่ตรวจความเหมาะสม | เก็บ |
| 61 | ส่วนที่ 3 (Undecided 2): กฎปี 1930 ของหนังปี 1900 | ตรงตาม Javadoc ของคลาสที่ระบุว่ากฎปี 1930 อยู่นอกขอบเขตของคลาสนี้ | เก็บ |
| 62 | ส่วนที่ 3 (Undecided 3): วันที่ฉายในอนาคต | contract ไม่ได้จำกัดวันที่ในอนาคต ถือว่าถูกต้อง | เก็บ |
| 63 | ส่วนที่ 3 (Undecided 4): private constructor | contract ของ utility class ไม่ได้ระบุเรื่อง constructor | ตัด |
| 64 | ส่วนที่ 3 (Undecided 5): exception อื่นนอกจาก NPE | contract ระบุ `@throws NullPointerException` เพียงอย่างเดียว | ตัด |
| 65 | ส่วนที่ 3 (Undecided 6): Concurrency / thread-safety | contract ไม่ได้กล่าวถึง thread-safety | ตัด |
| 66 | ส่วนที่ 3 (Undecided 7): Reflection เปลี่ยนค่าคงที่ | อยู่นอกเหนือ black-box contract testing | ตัด |
| 67 | ส่วนที่ 3 (Undecided 8): ความถูกต้องทางประวัติศาสตร์ | ยึดตามค่าคงที่ `1968-11-01` ใน contract เป็นหลัก | เก็บ |
| 70 | ส่วนที่ 3 (Assumption 1): Javadoc เป็น oracle เดียว | ตรงตามหลักการทดสอบจาก contract | เก็บ |
| 71 | ส่วนที่ 3 (Assumption 2): ค่าคงที่ใน enum `Rating` | contract ระบุเพียง `@param rating` เป็น `Rating` หรือ `null` ไม่จำกัดจำนวนค่าคงที่ | ตัด |
| 72 | ส่วนที่ 3 (Assumption 3): ISO calendar / time zone | `LocalDate` ใน Java ใช้ ISO calendar โดยธรรมชาติ ไม่ต้องระบุใน contract | ตัด |
| 73 | ส่วนที่ 3 (Assumption 4): `null` rating หมายถึงไม่มี rating | ตรงตาม `@param rating` ใน contract | เก็บ |
| 74 | ส่วนที่ 3 (Assumption 5): pure methods ไม่มี side effect | contract ไม่ได้ระบุคำว่า pure method ไว้โดยตรง | ตัด |
| 75 | ส่วนที่ 3 (Assumption 6): ลำดับการรันเทสเป็นอิสระ | เป็นคุณสมบัติของ framework ทดสอบ ไม่เกี่ยวกับ contract | ตัด |
| 76 | ส่วนที่ 3 (Assumption 7): กฎปี 1930 อยู่นอกขอบเขต | ตรงตาม Javadoc ของ `ReleasePolicy` | เก็บ |
| — | ไม่มีในร่าง (เพิ่มในส่วนที่ 3 Undecided cases) | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` กรณี `releaseDate >= 1968-11-01` และ `rating == null` จึงยังไม่ได้ตัดสินใน contract เดิม | เพิ่ม |

Counts: แก้ 3 ตัด 23 เพิ่ม 1 เก็บ 21
Contract changed: ReleasePolicy.isAllowed @return (เปลี่ยนจาก true if เป็น true if and only if ในโจทย์ 2d)