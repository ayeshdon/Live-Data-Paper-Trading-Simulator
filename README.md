# Live Data Paper Trading Simulator

An Android paper-trading app for the BTC/USD spot market. It displays Binance BTCUSDT market data as USD, while all buy and sell orders are simulated locally and persisted on-device. No real orders are sent to Binance.

## Features

- Loads the latest 24 hourly BTCUSDT candlesticks from Binance REST and displays a K-line chart.
- Streams the BTCUSDT trade price over Binance WebSocket and uses the latest live price for market orders.
- Starts with a mock wallet of **$10,000 USD and 0 BTC**.
- Supports offline paper buys and sells with USD/BTC precision checks and insufficient-balance protection.
- Persists wallet balances and chronological trade history in a local Room database.
- Calculates portfolio value from the local wallet balances and the current market price.

Binance quotes BTCUSDT in USDT. The app labels and formats the quote currency as USD for this simulator, as requested by the assignment.

## Requirements

- Android Studio with Android SDK 37 installed.
- JDK 17 or newer.
- Internet access for the initial market data and live price stream. Paper trades themselves do not require a trading API or network request.

## Build and run

Clone the repository and open it in Android Studio, or build from the repository root with the Gradle wrapper:

```bash
git clone https://github.com/ayeshdon/Live-Data-Paper-Trading-Simulator.git
cd Live-Data-Paper-Trading-Simulator
./gradlew :app:assembleDebug
```

Install the debug build on a connected device or emulator:

```bash
./gradlew :app:installDebug
```

The app requires internet access to retrieve candles and connect to Binance’s public WebSocket stream. Market orders are processed locally using the latest received WebSocket price and saved to the device database.

## Tests

Run JVM unit tests:

```bash
./gradlew :app:testDebugUnitTest
```

Compile Android instrumentation tests:

```bash
./gradlew :app:compileDebugAndroidTestKotlin
```

## Architecture

The app follows a layered structure with dependencies directed inward:

- **Presentation** — Jetpack Compose dashboard, UI state, and `DashboardViewModel`.
- **Domain** — market/trading models, repository contracts, and use cases.
- **Data** — Binance REST/WebSocket data sources, repository implementations, Room database/DAO/entities, and persistence mappers.
- **DI** — Hilt modules provide networking, database, and repository dependencies.

Trade calculations use `BigDecimal`. Room transactions apply the wallet update and add the trade record atomically, preventing a partially applied order.

## Market data endpoints

- REST candles: `https://api.binance.com/api/v3/klines?symbol=BTCUSDT&interval=1h&limit=24`
- WebSocket trades: `wss://stream.binance.com:9443/ws/btcusdt@trade`

These are public market-data endpoints and do not require an API key. The app does not call Binance order endpoints.
