import {
  ActionSheetIOS,
  type ActionSheetIOSOptions,
  type ShareActionSheetIOSOptions,
} from 'react-native';

export type BottomSheetOptions = ActionSheetIOSOptions & {
  /**
   * Android only: enable dark theme for the bottom sheet.
   */
  dark?: boolean;
};

export type ShareBottomSheetOptions = ShareActionSheetIOSOptions & {
  url?: string;
  message?: string;
  subject?: string;
};

export interface BottomSheetModule {
  showBottomSheetWithOptions: (
    options: BottomSheetOptions,
    callback: (buttonIndex: number) => void
  ) => void;
  showShareBottomSheetWithOptions: (
    options: ShareBottomSheetOptions,
    failureCallback: (error: Error | { message: string }) => void,
    successCallback: (completed: boolean, method?: string) => void
  ) => void;
}

const BottomSheetIOS: BottomSheetModule = {
  showBottomSheetWithOptions: (options, callback) => {
    ActionSheetIOS.showActionSheetWithOptions(options, callback);
  },

  showShareBottomSheetWithOptions: (
    options,
    failureCallback,
    successCallback
  ) => {
    ActionSheetIOS.showShareActionSheetWithOptions(
      options,
      failureCallback as (error: Error) => void,
      successCallback as (success: boolean, method: string) => void
    );
  },
};

export default BottomSheetIOS;
