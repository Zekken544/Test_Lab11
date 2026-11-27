# Лаборатори 11 — PIT мутацийн тест

**Оюутан:** М. Билгүүн-Эрдэнэ  
**Оюутны код:** B222270046

## Хэрэгслийн хувилбар

```text
> java -version
openjdk version "17.0.21.0.2" 2026-10-22 LTS
OpenJDK Runtime Environment Microsoft-15779939 (build 17.0.21.0.2+1-LTS)
OpenJDK 64-Bit Server VM Microsoft-15779939 (build 17.0.21.0.2+1-LTS, mixed mode, sharing)

> mvn -version
Apache Maven 3.10.1 (3afd8084b5629f80b97750906a719879ed4cd283)
Maven home: C:\Users\satan\Downloads\apache-maven-3.10.1-bin\apache-maven-3.10.1
Java version: 17.0.21.0.2, vendor: Microsoft, runtime: C:\Program Files\Microsoft\jdk-17.0.21.21-hotspot
Default locale: en_US, platform encoding: Cp1252, time zone: Asia/Ulaanbaatar
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## Эхний хэмжилт

[JaCoCo CSV](results/jacoco-start.csv)-д мөрийн хамралт **25/25 (100%)**, салааны хамралт **38/41 (92.68%)** байв. Бүх мөр ажилласан ч PIT-ийн 63 мутантаас зөвхөн 17-г илрүүлсэн нь тестийн шалгалтууд сул байсныг харуулсан.

![JaCoCo-ийн эхний тайлан](docs/screenshots/jacoco-start.png)

## A — Амьд үлдсэн мутантууд

Бүх **46** мутантыг **тест дутуу** гэж ангилав. `true/false` нь нөхцөлийг тухайн утгаар сольсон хоёр мутацийг заана.

| Мөр | PIT-ийн өөрчлөлт | Тоо | Үндэслэл ба шалгалт |
|---|---|---:|---|
| 20 | `changed conditional boundary` ×2 | 2 | 0 эсвэл 100 оноог буруу хориглож болно. Хоёр заагийг шалгана. |
| 23–26 | Мөр бүрд `changed conditional boundary`, `removed conditional` (true/false), `replaced return value with ""` | 16 | Үсгэн дүн солигдох эсвэл хоосон болж болно. Зааг дээр яг дүнг шалгана. |
| 27 | `replaced return value with ""` | 1 | Хоосон мөр `assertNotNull` шалгалтаар тэнцэнэ. Яг `F` шаардана. |
| 36 | `Changed switch default to be first case` | 1 | F дүнгийн голч өөрчлөгдөнө. Яг `0.0` шаардана. |
| 38, 40 | `Replaced double addition with subtraction` ×2 | 2 | B, D дүнгийн оноог хасахад голч өөрчлөгдөнө. Яг голчийг шалгана. |
| 44 | `replaced double return with 0.0d` | 1 | Эерэг голчийг 0 болгоход мужийн шалгалт тэнцэнэ. Яг голчийг шалгана. |
| 48 | `changed conditional boundary` ×2, `removed conditional` (true) | 3 | Оролтын шалгалт өөрчлөгдөнө. GPA 0, 4, кредит 0 болон сөрөг GPA-г шалгана. |
| 51 | `removed conditional` (equality check → true/false) | 2 | Зөрчлийн дүрэм буруу үйлчилнэ. Зөрчилтэй ба зөрчилгүй үр дүнг шалгана. |
| 52, 53 | Мөр бүрд `changed conditional boundary` ×2, `removed conditional` (true ×2, false ×2), `replaced int return with 0` | 14 | 100 эсвэл 70 хувийн шат буруу сонгогдоно. GPA, кредитийн босго бүрд яг хувийг шалгана. |
| 54 | `changed conditional boundary`, `removed conditional` (true/false), `replaced int return with 0` | 4 | 50 хувь буруу олгогдох эсвэл алга болно. GPA 3.0 ба түүнээс бага утгыг шалгана. |

## B — PIT хэмжилт

| Үе | Илрүүлсэн мутант | Mutation coverage |
|---|---:|---:|
| [Эхлэл](results/pit-start.txt) | 17/63 | 27% |
| [B1 — Яг утгын шалгалт](results/pit-B1.txt) | 45/63 | 71% |
| [B2 — Зааг утгын тест](results/pit-B2.txt) | 63/63 | 100% |

B1-д ижил оролтод `assertEquals` хэрэглэсэн. B2-т дүн, GPA, кредитийн зааг болон үсгэн дүн бүрийн голчийг шалгасан.

![Эцсийн PIT тайлан](docs/screenshots/pit-B2.png)

Дахин ажиллуулах команд: `mvn test-compile org.pitest:pitest-maven:mutationCoverage`.

## C — Гар мутаци

`gpa >= 3.8`-ийг түр `gpa > 3.8` болгоход `scholarship_checksGpaAndCreditBoundaries` тестийн `3.8, 15` тохиолдол `expected: <100> but was: <70>` гэж унав. Нийт 32 тестээс 1 унаж, Maven exit code `1` гарсан. Эх кодыг сэргээсний дараа 32 тест бүгд тэнцсэн. [Гар мутацийн лог](results/mvn-test-manual-mutant.txt)

**Equivalent мутант.** `gpa < 0`-ийг `0 > gpa` гэж бичихэд нөхцөлийн утга ижил байна. Иймээс ямар ч оролтод ажиглагдах үр дүн өөрчлөгдөхгүй бөгөөд тестээр ялгах боломжгүй.

## Дүгнэлт

JaCoCo кодын ямар хэсгийг тест ажиллуулсныг харуулдаг. PIT тест тухайн кодын өөрчлөлтийг илрүүлж байгаа эсэхийг хэмждэг. Мөрийн хамралт 100% байсан ч эхний тестүүд 17 мутант л илрүүлсэн. Яг утгын шалгалт болон заагийн тестүүдийг нэмснээр бүх 63 мутант илэрсэн. Гар мутаци яг 3.8 GPA-г шалгахын ач холбогдлыг харуулсан. AI-аар гаргуулсан тестийн шалгалт сул байж болох тул mutation score-оор давхар шалгах хэрэгтэй. Тестийн жишээ, тайлангийн найруулгад AI ашиглаж, үр дүнг өөрийн орчинд ажиллуулж баталгаажуулсан.