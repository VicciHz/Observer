Detta är en exempelapplikation för designmönstret **Observer**
---

# Observer (Observatör)

## Introduktion

Observer är ett **beteendemönster** som låter dig definiera en prenumerationsmekanism för att notifiera flera objekt om händelser som inträffar i objektet de observerar.

---

## Problem

Tänk dig att du har en `Butik` och en `Kund`. Kunden är intresserad av en specifik produkt som snart ska komma i lager.

Kunden kan besöka butiken varje dag för att kontrollera lagret — men de flesta besöken är förgäves. Alternativt kan butiken skicka e-post till *alla* kunder varje gång något nytt kommer in — men det irriterar kunder som inte är intresserade.

Observer-mönstret löser detta: prenumerera bara på det du faktiskt bryr dig om.

## Lösning

Observer-mönstret lägger till en **prenumerationsmekanism** i objektet som har ett intressant tillstånd (*Publisher*). Individuella objekt kan prenumerera på eller avsluta prenumerationen när de vill.

## När ska Observer användas?

- När en ändring i ett objekt kräver att andra objekt ändras, och du inte vet i förväg hur många.
- När ett objekt ska kunna notifiera andra utan att göra antaganden om vilka de är.
- För händelsestyrd arkitektur och reaktiva system.

## Struktur

| Roll | Ansvar |
|------|--------|
| **Publisher** | Håller listan av observatörer och tillhandahåller subscribe/unsubscribe. |
| **Subscriber Interface** | Definierar notifieringsgränssnittet. |
| **Concrete Subscriber** | Implementerar reaktionen på notifieringen. |

---

## Exempel — Filhanteringssystem (Java)

Scenariot: En `Editor` publicerar händelser (`open`, `save`) och prenumeranter som `EmailNotificationListener` och `LoggingListener` reagerar automatiskt.
