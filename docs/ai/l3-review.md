# Review of AI Draft (13-draft.md)

| บรรทัดในร่าง | ปัญหา | ตัดสิน |
| :--- | :--- | :--- |
| `REQ-10`: "shall reject the call with an error that names the five allowed ratings" | ผู้ปกครองเลือกจากตัวเลือก 5 ค่าที่มีให้ ไม่ได้พิมพ์ข้อความเอง ลูกค้าไม่ได้ขอให้ทำระบบแจ้ง error กรณีพิมพ์ผิด | **ตัด** |
| `REQ-9`: "shall return an empty list and shall not throw an exception" | AI ตอบ Open Question ข้อ 1 แทนลูกค้า (ลูกค้ายังไม่ได้เลือกว่าจะให้แสดงลิสต์ว่างหรือแสดงข้อความแจ้งเตือน) | **แก้**: นำไปถาม customer proxy เพื่อยืนยันก่อน |
| `AC-1.5`: "The selection takes one call and needs no login" | คำว่า "takes one call" เป็นการวัดผลระดับโค้ดภายใน ไม่ใช่สิ่งที่ผู้ใช้มองเห็นหรือวัดผลได้จากหน้าจอ (ไม่ตรงหลัก Measurable) | **ตัด** |
| `Story 3: Clear empty result` | กรณีเลือก rating แล้วไม่พบหนัง เป็นเพียง Sad path ของ Story 1 ไม่ใช่ User Story ใบใหม่ | **แก้**: ยุบรวมเป็นเกณฑ์ Sad path ของบัตร Story ใบที่ 1 |
| `§5 Areas of concern`: "Suitability is not the same as rating." | เป็นข้อกังวลที่ถูกต้องและมีประโยชน์ต่อทีม (หนังเรต G หรือ PG อาจยังมีเนื้อหาบางส่วนที่ผู้ปกครองไม่ต้องการให้ลูกดู) | **เก็บ** |
| `§4 Assumptions`: "2. 'Newest' means the release date, not the date the movie was added..." | เป็นสมมติฐานที่สมเหตุสมผล แต่ควรยืนยันความหมายของคำว่า "หนังใหม่" กับ customer proxy อีกครั้ง | **เก็บ** (และถามยืนยันกับลูกค้า) |