# Food and Fashion (Android)

This is a new standalone Android app for your college project.
It is separate from your Django web project.

## What is included
- Splash screen
- Login (name + phone/email)
- Home page
- Food category
- Clothing category
- Product details
- Add to cart
- Checkout
- Order confirmation
- My orders
- Admin panel
  - Add product
  - Manage order status (tap order: Pending -> Processing -> Delivered)
- Payment options
  - Cash on Delivery
  - bKash screenshot upload (local picker)

## Project path
`C:\Users\USER\Desktop\ecomarceapp\android_college_app`

## Build APK (fastest)
1. Open Android Studio.
2. Click **Open** and select `android_college_app` folder.
3. Let Gradle sync complete.
4. Go to **Build > Build APK(s)**.
5. APK output:
   - `app\build\outputs\apk\debug\app-debug.apk`

## Install on phone
- Copy `app-debug.apk` to your Android phone.
- Enable Install from Unknown Sources.
- Tap APK and install.

## Notes
- Data is in-memory (simple MVP), so reinstall/reset clears sample runtime data.
- bKash API integration is not added yet (screenshot flow is included for now).

