package com.clipsub.rnbottomsheet;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.concurrent.atomic.AtomicBoolean;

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
        int themeResId = dark
          ? com.google.android.material.R.style.Theme_Material3_Dark_BottomSheetDialog
          : com.google.android.material.R.style.Theme_Material3_Light_BottomSheetDialog;

        final BottomSheetDialog dialog = new BottomSheetDialog(currentActivity, themeResId);
        Context themedContext = dialog.getContext();
        View contentView = LayoutInflater.from(themedContext).inflate(R.layout.rn_bottom_sheet, null);

        int titleColor = dark ? Color.parseColor("#CAC4D0") : Color.parseColor("#49454F");
        int itemColor = dark ? Color.parseColor("#E6E1E5") : Color.parseColor("#1C1B1F");

        TextView titleView = contentView.findViewById(R.id.rn_bottom_sheet_title);
        if (title != null && !title.isEmpty()) {
          titleView.setText(title);
          titleView.setTextColor(titleColor);
          titleView.setVisibility(View.VISIBLE);
        }

        LinearLayout optionsContainer = contentView.findViewById(R.id.rn_bottom_sheet_options);
        int horizontalPadding = dpToPx(themedContext, 24);
        int verticalPadding = dpToPx(themedContext, 14);
        int minHeight = dpToPx(themedContext, 48);

        TypedValue selectableItemBackground = new TypedValue();
        themedContext.getTheme().resolveAttribute(
          android.R.attr.selectableItemBackground,
          selectableItemBackground,
          true
        );

        final AtomicBoolean callbackInvoked = new AtomicBoolean(false);
        int size = optionArray.size();
        for (int i = 0; i < size; i++) {
          final int index = i;
          String label = optionArray.getString(i);

          TextView itemView = new TextView(themedContext);
          itemView.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
          ));
          itemView.setText(label);
          itemView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
          itemView.setTextColor(itemColor);
          itemView.setGravity(Gravity.CENTER_VERTICAL);
          itemView.setMinHeight(minHeight);
          itemView.setPadding(horizontalPadding, verticalPadding, horizontalPadding, verticalPadding);
          itemView.setClickable(true);
          itemView.setFocusable(true);
          if (selectableItemBackground.resourceId != 0) {
            itemView.setBackgroundResource(selectableItemBackground.resourceId);
          }

          itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              dialog.dismiss();
              if (onSelect != null && callbackInvoked.compareAndSet(false, true)) {
                onSelect.invoke(index);
              }
            }
          });

          optionsContainer.addView(itemView);
        }

        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
          @Override
          public void onDismiss(DialogInterface d) {
            RNBottomSheet.this.isOpened = false;
          }
        });

        dialog.setContentView(contentView);
        dialog.show();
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

    final Intent shareIntent = new Intent(Intent.ACTION_SEND);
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

    try {
      currentActivity.startActivity(Intent.createChooser(shareIntent, title));
    } catch (ActivityNotFoundException e) {
      if (failureCallback != null) {
        WritableMap error = Arguments.createMap();
        error.putString("message", "The app you want to share is not installed.");
        failureCallback.invoke(error);
      }
    }
  }

  private static int dpToPx(Context context, int dp) {
    return Math.round(TypedValue.applyDimension(
      TypedValue.COMPLEX_UNIT_DIP,
      dp,
      context.getResources().getDisplayMetrics()
    ));
  }
}
