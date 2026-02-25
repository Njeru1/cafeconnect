# CaféConnect – Android Food Ordering App

## Project Structure
```
CafeConnect/
├── app/
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   ├── java/com/cafeconnect/
│   │   │   ├── activities/
│   │   │   │   ├── SplashActivity.java       ← Task 5: Splash screen
│   │   │   │   ├── LoginActivity.java        ← Task 3a: User login + validation
│   │   │   │   ├── RegisterActivity.java     ← Task 3a: User registration
│   │   │   │   ├── HomeActivity.java         ← Task 3b: Menu browsing
│   │   │   │   ├── CartActivity.java         ← Task 3c: Cart management
│   │   │   │   ├── CheckoutActivity.java     ← Task 3d: Checkout + payment
│   │   │   │   ├── OrderSuccessActivity.java ← Task 3d: Order confirmation
│   │   │   │   └── AdminActivity.java        ← Task 3e: Admin panel
│   │   │   ├── adapters/
│   │   │   │   ├── MenuAdapter.java          ← RecyclerView for menu grid
│   │   │   │   ├── CartAdapter.java          ← RecyclerView for cart items
│   │   │   │   └── AdminMenuAdapter.java     ← RecyclerView for admin management
│   │   │   └── models/
│   │   │       ├── MenuItem.java             ← Data model
│   │   │       ├── Cafe.java                 ← Data model
│   │   │       ├── CartItem.java             ← Data model
│   │   │       ├── CartManager.java          ← Singleton cart state
│   │   │       └── MenuDataSource.java       ← Mock data (12 items, 4 cafes)
│   │   └── res/
│   │       ├── layout/       ← All XML screen layouts
│   │       ├── drawable/     ← Shapes, gradients, selectors
│   │       └── values/       ← colors, strings, themes, dimens
│   └── build.gradle
└── settings.gradle
```

## How to Open in Android Studio
1. Extract this ZIP
2. Open Android Studio → **File → Open** → select the `CafeConnect` folder
3. Wait for Gradle sync to complete
4. Connect an Android device (API 24+) or start an emulator
5. Click **Run ▶**

## Features Implemented
- ✅ Splash screen with app branding
- ✅ Login screen with email/password validation
- ✅ Register screen with all field validation  
- ✅ Customer / Admin role selection
- ✅ Home screen with 4 nearby cafés, 4 category filters
- ✅ Menu grid (12 items across 4 categories)
- ✅ Cart management (add, remove, quantity control)
- ✅ Order summary with subtotal, delivery fee, total
- ✅ Checkout with delivery/pickup toggle, address, card form
- ✅ Mock payment validation
- ✅ Order success screen with generated order number
- ✅ Admin dashboard with stats
- ✅ Admin menu management (add, edit, delete items via dialogs)
- ✅ Bottom navigation bar
