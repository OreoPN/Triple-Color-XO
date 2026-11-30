# Triple Color XO

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-5382A1)
![Build](https://img.shields.io/badge/Build-Apache%20Ant%20%7C%20NetBeans-1B6AC6?logo=apacheant&logoColor=white)

เกม XO สำหรับ 2 คน บนเดสก์ท็อป เขียนด้วย **Java Swing** เล่นบนกระดาน 3×3 เหมือน XO ปกติ แต่มีหมาก 3 สีที่ "ทับ" หมากของอีกฝ่ายได้ตามความแรงของสี

Triple Color XO is a two-player desktop Tic-Tac-Toe variant built with Java Swing. Each piece has a color, and stronger colors can take over an opponent's weaker pieces.

| เมนูหลัก | ระหว่างเล่น |
| :---: | :---: |
| <img src="docs/menu.png" width="320" alt="Main menu"> | <img src="docs/game.png" width="352" alt="Game board"> |

## ข้อมูลรายวิชา

- **วิชา:** การสร้างซอฟต์แวร์ (Software Construction)
- **ประเภทงาน:** งานกลุ่ม
- พัฒนาร่วมกับ [@Kiyang101](https://github.com/Kiyang101) ([repo ต้นฉบับ](https://github.com/Kiyang101/Triple-Color-XO))

## กติกา

- ผลัดกันลงหมากทีละตา ใครเรียงได้ 3 ช่องติดกัน (แนวนอน แนวตั้ง หรือแนวทแยง) ชนะ
- ก่อนลงหมากต้องเลือกสีก่อน ผู้เล่นแต่ละคนเริ่มต้นด้วยหมาก:

| สี | จำนวน | ลงได้ที่ |
| --- | :---: | --- |
| 🔴 แดง | 2 | ช่องว่าง หรือทับหมากเหลือง/เขียวของอีกฝ่าย |
| 🟡 เหลือง | 3 | ช่องว่าง หรือทับหมากเขียวของอีกฝ่าย |
| 🟢 เขียว | 3 | ช่องว่างเท่านั้น |

- ถ้าผู้เล่นที่ถึงตา**ไม่มีช่องให้ลงได้เลย** จะข้ามตาไปให้อีกฝ่ายเล่นต่อ
- ถ้า**ทั้งสองฝ่ายลงไม่ได้** ถือว่าเสมอ แล้วเริ่มกระดานใหม่
- ชื่อผู้เล่นที่เป็น**สีเขียว**คือคนที่ถึงตาเล่น ส่วนสีที่หมากหมดแล้วจะกดเลือกไม่ได้
- กดปุ่ม **…** ระหว่างเล่นเพื่อดูวิธีเล่น หรือ **Back to Menu** เพื่อกลับเมนูหลัก

## ตั้งค่า

กด **setting** ที่เมนูหลักเพื่อ:

- ตั้งชื่อผู้เล่นทั้งสองคน
- เลือกสัญลักษณ์ (Player 1 เป็น x หรือ o)
- เลือกว่าใครเริ่มก่อน

## วิธีรัน

ต้องมี **JDK 17** ขึ้นไป

**Apache NetBeans (ง่ายที่สุด)**

1. File → Open Project… → เลือกโฟลเดอร์ `Project`
2. กด **Run Project** (F6)

**Apache Ant (Command Line)** รันจากโฟลเดอร์หลักของ repo:

```sh
ant -f Project/build.xml clean jar
java -jar Project/dist/Project.jar
```

## โครงสร้างโปรเจกต์

```text
Project/
├── build.xml                 # สคริปต์ build ของ Ant
├── nbproject/                # ไฟล์ตั้งค่าโปรเจกต์ NetBeans
└── src/
    ├── project/
    │   ├── Project.java      # จุดเริ่มโปรแกรม (main)
    │   └── Player.java       # ข้อมูลผู้เล่น: ชื่อ สัญลักษณ์ จำนวนหมากแต่ละสี
    └── page/
        ├── Menu.java         # หน้าเมนูหลักและหน้าต่างตั้งค่า
        ├── Game.java         # กระดานเกม กติกาการลงหมาก และตรวจผลแพ้ชนะ
        └── Game.form         # ไฟล์ออกแบบหน้าจอของ NetBeans GUI Builder
```

## สิ่งที่ได้ฝึกในวิชา

- เขียนโปรแกรมเชิงวัตถุด้วย Java (class, object, การแยกหน้าที่เป็นแพ็กเกจ)
- สร้าง GUI ด้วย Java Swing และ NetBeans GUI Builder (`JFrame`, `JToggleButton`, `JDialog`, `JOptionPane`)
- จัดการ event จากผู้ใช้ด้วย `ActionListener` และ lambda
- ส่งข้อมูลระหว่างหน้าจอ (ชื่อ สัญลักษณ์ และผู้เริ่มก่อน จากเมนูไปหน้าเกม)
- build และแจกจ่ายโปรแกรมเป็นไฟล์ `.jar` ด้วย Apache Ant
