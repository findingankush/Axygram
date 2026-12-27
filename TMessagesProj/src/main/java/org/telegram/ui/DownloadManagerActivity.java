package org.telegram.ui;

import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.SearchDownloadsContainer;

import java.util.Locale;

public class DownloadManagerActivity extends BaseFragment {

    private SearchDownloadsContainer downloadsContainer;
    private TextView nativeDownloadsText;
    private Context activityContext;

    @Override
    public View createView(Context context) {
        activityContext = context;

        actionBar.setBackButtonImage(org.telegram.messenger.R.drawable.ic_ab_back);
        actionBar.setTitle("Download Manager");
        actionBar.setAllowOverlayTitle(true);

        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        fragmentView = root;

        TextView heading = new TextView(context);
        heading.setText("Direct Link Downloads");
        heading.setTextSize(16);
        heading.setTextColor(0xff00c8ff);
        heading.setPadding(
                AndroidUtilities.dp(16), AndroidUtilities.dp(12),
                AndroidUtilities.dp(16), AndroidUtilities.dp(8)
        );
        root.addView(heading);

        Button refreshButton = new Button(context);
        refreshButton.setText("Refresh Downloads");
        root.addView(refreshButton, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                AndroidUtilities.dp(44)
        ));

        ScrollView scrollView = new ScrollView(context);
        nativeDownloadsText = new TextView(context);
        nativeDownloadsText.setTextSize(13);
        nativeDownloadsText.setTextColor(0xffdddddd);
        nativeDownloadsText.setPadding(
                AndroidUtilities.dp(16), AndroidUtilities.dp(8),
                AndroidUtilities.dp(16), AndroidUtilities.dp(8)
        );
        scrollView.addView(nativeDownloadsText);
        root.addView(scrollView, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                AndroidUtilities.dp(150)
        ));

        refreshButton.setOnClickListener(v -> refreshNativeDownloads());

        downloadsContainer = new SearchDownloadsContainer(
                this, UserConfig.selectedAccount
        );

        downloadsContainer.setUiCallback(new FilteredSearchView.UiCallback() {
            @Override
            public void goToMessage(MessageObject messageObject) {}

            @Override
            public boolean actionModeShowing() {
                return false;
            }

            @Override
            public void toggleItemSelection(MessageObject item, View view, int a) {}

            @Override
            public boolean isSelected(FilteredSearchView.MessageHashId messageHashId) {
                return false;
            }

            @Override
            public void showActionMode() {}

            @Override
            public int getFolderId() {
                return 0;
            }
        });

        root.addView(downloadsContainer, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1
        ));

        refreshNativeDownloads();
        return fragmentView;
    }

    private void refreshNativeDownloads() {
        if (activityContext == null || nativeDownloadsText == null) {
            return;
        }

        DownloadManager manager = (DownloadManager)
                activityContext.getSystemService(Context.DOWNLOAD_SERVICE);

        if (manager == null) {
            nativeDownloadsText.setText("Download service unavailable.");
            return;
        }

        StringBuilder result = new StringBuilder();
        Cursor cursor = null;

        try {
            cursor = manager.query(new DownloadManager.Query());

            if (cursor == null || !cursor.moveToFirst()) {
                nativeDownloadsText.setText("No direct-link downloads yet.");
                return;
            }

            do {
                String title = cursor.getString(
                        cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_TITLE)
                );

                int status = cursor.getInt(
                        cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_STATUS)
                );

                long downloaded = cursor.getLong(
                        cursor.getColumnIndexOrThrow(
                                DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR
                        )
                );

                long total = cursor.getLong(
                        cursor.getColumnIndexOrThrow(
                                DownloadManager.COLUMN_TOTAL_SIZE_BYTES
                        )
                );

                String state;
                if (status == DownloadManager.STATUS_SUCCESSFUL) {
                    state = "Completed";
                } else if (status == DownloadManager.STATUS_FAILED) {
                    state = "Failed";
                } else if (status == DownloadManager.STATUS_PAUSED) {
                    state = "Paused";
                } else if (status == DownloadManager.STATUS_PENDING) {
                    state = "Pending";
                } else {
                    state = "Downloading";
                }

                result.append(title == null ? "Download" : title)
                        .append("\n")
                        .append(state);

                if (total > 0) {
                    result.append(" • ")
                            .append(String.format(
                                    Locale.US, "%.1f / %.1f MB",
                                    downloaded / 1048576.0,
                                    total / 1048576.0
                            ));
                } else if (downloaded > 0) {
                    result.append(" • ")
                            .append(String.format(
                                    Locale.US, "%.1f MB",
                                    downloaded / 1048576.0
                            ));
                }

                result.append("\n\n");
            } while (cursor.moveToNext());

            nativeDownloadsText.setText(result.toString());

        } catch (Exception e) {
            nativeDownloadsText.setText("Unable to read downloads.");
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @Override
    public void onFragmentDestroy() {
        downloadsContainer = null;
        nativeDownloadsText = null;
        activityContext = null;
        super.onFragmentDestroy();
    }
}
