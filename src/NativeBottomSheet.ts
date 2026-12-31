import type { TurboModule } from 'react-native';
import { TurboModuleRegistry } from 'react-native';

export interface NativeBottomSheetOptions {
  options: ReadonlyArray<string>;
  title?: string;
  dark?: boolean;
  cancelButtonIndex?: number;
}

export interface NativeShareBottomSheetOptions {
  url?: string;
  message?: string;
  subject?: string;
}

export interface Spec extends TurboModule {
  showBottomSheetWithOptions(
    options: NativeBottomSheetOptions,
    callback: (value: number) => void
  ): void;
  showShareBottomSheetWithOptions(
    options: NativeShareBottomSheetOptions,
    failureCallback: (error: { message: string }) => void,
    successCallback: (completed: boolean, method: string) => void
  ): void;
}

export default TurboModuleRegistry.get<Spec>('RNBottomSheet');
