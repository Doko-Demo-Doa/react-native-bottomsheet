import { NativeModules, Platform } from 'react-native';
import BottomSheetIOS from './module.ios';
import type {
  BottomSheetModule,
  BottomSheetOptions,
  ShareBottomSheetOptions,
} from './module.ios';

export type { BottomSheetModule, BottomSheetOptions, ShareBottomSheetOptions };

/**
 * @deprecated Use `BottomSheetOptions` instead.
 */
export type OptionsType = BottomSheetOptions;

/**
 * @deprecated Use `ShareBottomSheetOptions` instead.
 */
export type ShareWithOptionsType = ShareBottomSheetOptions;

const LINKING_ERROR =
  "The package 'react-native-bottomsheet' doesn't seem to be linked. Make sure: \n\n" +
  '- You rebuilt the app after installing the package\n' +
  '- You are not using Expo Go\n';

// @ts-expect-error __turboModuleProxy is injected by React Native when New Architecture is enabled
const isTurboModuleEnabled = globalThis.__turboModuleProxy != null;

const AndroidBottomSheetModule =
  Platform.OS === 'android'
    ? isTurboModuleEnabled
      ? require('./NativeBottomSheet').default
      : NativeModules.RNBottomSheet
    : null;

const BottomSheetAndroid: BottomSheetModule = AndroidBottomSheetModule
  ? AndroidBottomSheetModule
  : (new Proxy(
      {},
      {
        get() {
          throw new Error(LINKING_ERROR);
        },
      }
    ) as BottomSheetModule);

const BottomSheet: BottomSheetModule =
  Platform.OS === 'ios' ? BottomSheetIOS : BottomSheetAndroid;

export default BottomSheet;
