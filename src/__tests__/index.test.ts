import type { BottomSheetModule } from '../index';

describe('react-native-bottomsheet', () => {
  beforeEach(() => {
    jest.resetModules();
    delete (globalThis as Record<string, unknown>).__turboModuleProxy;
  });

  it('delegates to ActionSheetIOS on iOS', () => {
    const showActionSheetWithOptions = jest.fn();
    const showShareActionSheetWithOptions = jest.fn();

    jest.doMock('react-native', () => ({
      Platform: { OS: 'ios' },
      NativeModules: {},
      ActionSheetIOS: {
        showActionSheetWithOptions,
        showShareActionSheetWithOptions,
      },
    }));

    const BottomSheet: BottomSheetModule = require('../index').default;
    const cb = jest.fn();
    const options = { options: ['Option 1', 'Cancel'], cancelButtonIndex: 1 };

    BottomSheet.showBottomSheetWithOptions(options, cb);
    expect(showActionSheetWithOptions).toHaveBeenCalledWith(options, cb);

    const onFail = jest.fn();
    const onSuccess = jest.fn();
    const shareOptions = { url: 'https://example.com', message: 'Hello' };
    BottomSheet.showShareBottomSheetWithOptions(
      shareOptions,
      onFail,
      onSuccess
    );
    expect(showShareActionSheetWithOptions).toHaveBeenCalledWith(
      shareOptions,
      onFail,
      onSuccess
    );
  });

  it('uses NativeModules.RNBottomSheet on Android with Old Architecture', () => {
    const showBottomSheetWithOptions = jest.fn();
    const showShareBottomSheetWithOptions = jest.fn();

    jest.doMock('react-native', () => ({
      Platform: { OS: 'android' },
      NativeModules: {
        RNBottomSheet: {
          showBottomSheetWithOptions,
          showShareBottomSheetWithOptions,
        },
      },
      ActionSheetIOS: {},
    }));

    const BottomSheet: BottomSheetModule = require('../index').default;
    const cb = jest.fn();
    const options = { options: ['Option 1'], title: 'Title', dark: true };

    BottomSheet.showBottomSheetWithOptions(options, cb);
    expect(showBottomSheetWithOptions).toHaveBeenCalledWith(options, cb);
  });

  it('uses TurboModuleRegistry on Android with New Architecture', () => {
    const showBottomSheetWithOptions = jest.fn();
    const showShareBottomSheetWithOptions = jest.fn();
    (globalThis as Record<string, unknown>).__turboModuleProxy = {};

    jest.doMock('react-native', () => ({
      Platform: { OS: 'android' },
      NativeModules: {},
      ActionSheetIOS: {},
      TurboModuleRegistry: {
        get: jest.fn(() => ({
          showBottomSheetWithOptions,
          showShareBottomSheetWithOptions,
        })),
      },
    }));

    const BottomSheet: BottomSheetModule = require('../index').default;
    const cb = jest.fn();
    const options = { options: ['Option 1', 'Option 2'], title: 'Sheet' };

    BottomSheet.showBottomSheetWithOptions(options, cb);
    expect(showBottomSheetWithOptions).toHaveBeenCalledWith(options, cb);
  });

  it('throws a helpful linking error when Android native module is missing', () => {
    jest.doMock('react-native', () => ({
      Platform: { OS: 'android' },
      NativeModules: {},
      ActionSheetIOS: {},
    }));

    const BottomSheet: BottomSheetModule = require('../index').default;
    expect(() =>
      BottomSheet.showBottomSheetWithOptions({ options: ['A'] }, jest.fn())
    ).toThrow(
      "The package 'react-native-bottomsheet' doesn't seem to be linked"
    );
  });
});
