package com.clipsub.rnbottomsheet;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReadableMap;

public abstract class RNBottomSheetSpec extends ReactContextBaseJavaModule {
  RNBottomSheetSpec(ReactApplicationContext context) {
    super(context);
  }

  public abstract void showBottomSheetWithOptions(ReadableMap options, Callback callback);

  public abstract void showShareBottomSheetWithOptions(
    ReadableMap options,
    Callback failureCallback,
    Callback successCallback
  );
}
