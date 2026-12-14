# ⛽ FuelCalculator

An Android app that calculates how many liters of fuel you need and how much your trip will cost.

Built during an Android development course as part of my Software Engineering studies.

> The app interface is in Portuguese.

## 📱 Screenshots

| Home | Fuel price | Consumption | Distance | Result |
|:---:|:---:|:---:|:---:|:---:|
| <img src="screenshots/inicio.png" width="160"> | <img src="screenshots/preco.png" width="160"> | <img src="screenshots/consumo.png" width="160"> | <img src="screenshots/distancia.png" width="160"> | <img src="screenshots/resultado.png" width="160"> |

## ✨ Features

- Currency selection: **Brazilian Real (R$)**, **Euro (€)** or **US Dollar (US$)**
- Distance unit selection: **kilometers** or **miles**
- Step-by-step flow: fuel price → car consumption → trip distance
- Accepts decimal numbers with comma or dot (e.g. `5,50` or `5.50`)
- Shows a warning when a field is empty instead of crashing
- Result screen with total cost, liters needed and a trip summary

## 🧮 How the calculation works

```
liters needed = distance ÷ consumption per liter
trip cost     = liters needed × price per liter
```

**Example:** 120 km ÷ 12 km/L = 10 liters → 10 liters × €1.80 = **€18.00**

## 🛠️ Tech stack

- **Kotlin**
- **Android Studio**
- **XML** layouts with **Material Design 3** components
- Screen navigation with **Intents** and data passing with `putExtra`

## ▶️ How to run

1. Clone the repository: