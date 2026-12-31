# react-native-bottomsheet

A cross-platform ActionSheet library for both iOS and Android. Uses the native `ActionSheetIOS` on iOS and [soarcn BottomSheet](https://github.com/soarcn/BottomSheet) on Android, with support for both Old Architecture and React Native's New Architecture (Turbo Modules).

> Note: On Android, the `message` property is not available. Instead, use the `dark` option to enable Dark Mode.

[![npm version](https://img.shields.io/npm/v/react-native-bottomsheet?style=for-the-badge&color=blue)](https://www.npmjs.com/package/react-native-bottomsheet)
[![Monthly downloads](https://img.shields.io/npm/dm/react-native-bottomsheet?style=for-the-badge)](https://www.npmjs.com/package/react-native-bottomsheet)
[![New Architecture](https://img.shields.io/badge/New%20Architecture-Ready-purple?style=for-the-badge)](https://reactnative.dev/docs/the-new-architecture/landing-page)
[![TypeScript](https://img.shields.io/badge/TypeScript-Supported-blue?style=for-the-badge)](https://www.typescriptlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)

If this project helps you, consider buying me a pizza 🍕

[!["Buy Me A Coffee"](https://www.buymeacoffee.com/assets/img/custom_images/orange_img.png)](https://www.buymeacoffee.com/dokodemodoa)

![bottomsheet-thumb](https://raw.githubusercontent.com/Doko-Demo-Doa/react-native-bottomsheet/master/thumb.jpg)

![bottomsheet](https://raw.githubusercontent.com/Doko-Demo-Doa/react-native-bottomsheet/master/image-demo.png)

---

## Requirements

|              | Minimum               |
| ------------ | --------------------- |
| iOS          | iOS 13.0+             |
| Android      | API 24+ (Android 7.0) |
| React Native | 0.68+                 |

---

## Features

- 📱 **Cross-Platform**: Native `ActionSheetIOS` on iOS and Material BottomSheet on Android
- ⚡ **New Architecture**: Built with Turbo Module support while remaining compatible with the Old Architecture
- 🔷 **TypeScript**: Full TypeScript definitions included
- 🌙 **Dark Mode**: Built-in `dark` theme option on Android
- 🪶 **Zero iOS Native Setup**: Wraps React Native's built-in `ActionSheetIOS` on iOS

---

## Installation

```sh
npm install react-native-bottomsheet
```

or

```sh
pnpm add react-native-bottomsheet
```

### iOS Setup

No native setup or `pod install` required — iOS uses React Native's built-in `ActionSheetIOS`.

### Android Setup

No additional configuration required. The library links automatically via autolinking (React Native 0.60+).

---

## Usage

### Action Sheet

```tsx
import BottomSheet from "react-native-bottomsheet";

BottomSheet.showBottomSheetWithOptions(
  {
    options: ["Option 1", "Option 2", "Option 3"],
    title: "Demo Bottom Sheet",
    dark: true,
    cancelButtonIndex: 3,
  },
  (value) => {
    console.log("Selected index:", value);
  },
);
```

### Share Sheet

```tsx
import BottomSheet from "react-native-bottomsheet";

BottomSheet.showShareBottomSheetWithOptions(
  {
    url: "https://google.com",
    subject: "Share",
    message: "Simple share",
  },
  (error) => {
    console.error("Share failed:", error.message);
  },
  (completed, method) => {
    console.log("Share completed:", completed, method);
  },
);
```

---

## API

### `BottomSheet.showBottomSheetWithOptions(options, callback)`

Displays an action sheet on iOS or a bottom sheet on Android.

| Parameter  | Type                            | Description                                         |
| ---------- | ------------------------------- | --------------------------------------------------- |
| `options`  | `BottomSheetOptions`            | Configuration options for the bottom sheet          |
| `callback` | `(buttonIndex: number) => void` | Function called with the index of the chosen option |

#### `BottomSheetOptions`

Extends React Native's `ActionSheetIOSOptions`:

| Property            | Type       | Platform | Description                                |
| ------------------- | ---------- | -------- | ------------------------------------------ |
| `options`           | `string[]` | All      | List of button titles                      |
| `title`             | `string`   | All      | Optional title displayed above the options |
| `cancelButtonIndex` | `number`   | iOS      | Index of the cancel button in `options`    |
| `dark`              | `boolean`  | Android  | Enable dark theme for the bottom sheet     |

### `BottomSheet.showShareBottomSheetWithOptions(options, failureCallback, successCallback)`

Displays the native share sheet.

| Parameter         | Type                                            | Description                                    |
| ----------------- | ----------------------------------------------- | ---------------------------------------------- |
| `options`         | `ShareBottomSheetOptions`                       | Share payload (`url`, `subject`, `message`)    |
| `failureCallback` | `(error: Error \| { message: string }) => void` | Called if sharing fails or no share app exists |
| `successCallback` | `(completed: boolean, method?: string) => void` | Called when sharing completes (iOS)            |

---

## TypeScript Support

This package includes full TypeScript definitions. Import and use it directly with type safety:

```tsx
import BottomSheet, {
  type BottomSheetOptions,
  type ShareBottomSheetOptions,
} from "react-native-bottomsheet";

const options: BottomSheetOptions = {
  options: ["Option 1", "Option 2", "Cancel"],
  title: "Choose an option",
  dark: true,
  cancelButtonIndex: 2,
};

BottomSheet.showBottomSheetWithOptions(options, (index: number) => {
  console.log("Selected:", index);
});
```

---

## Development

```sh
pnpm install
pnpm lint
pnpm format:check
pnpm typecheck
pnpm test
pnpm build
```

---

## License

MIT
