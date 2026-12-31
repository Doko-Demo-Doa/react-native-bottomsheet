package com.clipsub.rnbottomsheet;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;

import androidx.annotation.NonNull;

import com.cocosw.bottomsheet.BottomSheet;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;

public class RNBottomSheet extends RNBottomSheetSpec {
  public static final String NAME = "RNBottomSheet";
  private boolean isOpened;

  public RNBottomSheet(ReactApplicationContext reactContext) {
    super(reactContext);
  }

  @NonNull
  @Override
  public String getName() {
    return NAME;
  }

  @ReactMethod
  @Override
  public void showBottomSheetWithOptions(ReadableMap options, final Callback onSelect) {
    final Activity currentActivity = getCurrentActivity();
    if (this.isOpened || currentActivity == null) {
      return;
    }

    final ReadableArray optionArray =
      options.hasKey("options") && !options.isNull("options")
        ? options.getArray("options")
        : null;
    if (optionArray == null) {
      return;
    }

    final String title =
      options.hasKey("title") && !options.isNull("title")
        ? options.getString("title")
        : null;
    final boolean dark =
      options.hasKey("dark") && !options.isNull("dark") && options.getBoolean("dark");

    this.isOpened = true;

    currentActivity.runOnUiThread(new Runnable() {
      @Override
      public void run() {
        BottomSheet.Builder builder = new BottomSheet.Builder(currentActivity);
        if (title != null) {
          builder.title(title);
        }
        if (dark) {
          builder.darkTheme();
        }

        int size = optionArray.size();
        for (int i = 0; i < size; i++) {
          builder.sheet(i, optionArray.getString(i));
        }

        builder.listener(new DialogInterface.OnClickListener() {
          @Override
          public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            if (onSelect != null) {
              onSelect.invoke(which);
            }
          }
        });

        builder.setOnDismissListener(new DialogInterface.OnDismissListener() {
          @Override
          public void onDismiss(DialogInterface dialog) {
            RNBottomSheet.this.isOpened = false;
          }
        });

        builder.build().show();
      }
    });
  }

  @ReactMethod
  @Override
  public void showShareBottomSheetWithOptions(
    ReadableMap options,
    Callback failureCallback,
    Callback successCallback
  ) {
    Activity currentActivity = getCurrentActivity();
    if (currentActivity == null) {
      if (failureCallback != null) {
        WritableMap error = Arguments.createMap();
        error.putString("message", "No active activity found.");
        failureCallback.invoke(error);
      }
      return;
    }

    String url =
      options.hasKey("url") && !options.isNull("url") ? options.getString("url") : null;
    String message =
      options.hasKey("message") && !options.isNull("message") ? options.getString("message") : null;
    String subject =
      options.hasKey("subject") && !options.isNull("subject") ? options.getString("subject") : null;
    String title = subject != null ? subject : "";

    final Intent shareIntent = new Intent();
    shareIntent.setAction(Intent.ACTION_SEND);
    if (url != null) {
      Uri uri = Uri.parse(url);
      if (uri != null && uri.getScheme() != null && "data".equalsIgnoreCase(uri.getScheme())) {
        shareIntent.setType("*/*");
        shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
      } else {
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_EMAIL, url);
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        shareIntent.putExtra(Intent.EXTRA_TEXT, message);
      }
    } else {
      shareIntent.setType("text/plain");
      shareIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
      shareIntent.putExtra(Intent.EXTRA_TEXT, message);
    }

    if (shareIntent.resolveActivity(currentActivity.getPackageManager()) != null) {
      currentActivity.startActivity(Intent.createChooser(shareIntent, title));
    } else if (failureCallback != null) {
      WritableMap error = Arguments.createMap();
      error.putString("message", "The app you want to share is not installed.");
      failureCallback.invoke(error);
    }
  }
}
