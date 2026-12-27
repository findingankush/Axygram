package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.MessageObject;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.SearchDownloadsContainer;

public class DownloadManagerActivity extends BaseFragment {

    private SearchDownloadsContainer downloadsContainer;

    @Override
    public View createView(Context context) {
        actionBar.setBackButtonImage(org.telegram.messenger.R.drawable.ic_ab_back);
        actionBar.setTitle("Download Manager");
        actionBar.setAllowOverlayTitle(true);

        FrameLayout layout = new FrameLayout(context);
        fragmentView = layout;

        downloadsContainer = new SearchDownloadsContainer(
                this, UserConfig.selectedAccount
        );

        downloadsContainer.setUiCallback(new FilteredSearchView.UiCallback() {
            @Override
            public void goToMessage(MessageObject messageObject) {
            }

            @Override
            public boolean actionModeShowing() {
                return false;
            }

            @Override
            public void toggleItemSelection(MessageObject item, View view, int a) {
            }

            @Override
            public boolean isSelected(FilteredSearchView.MessageHashId messageHashId) {
                return false;
            }

            @Override
            public void showActionMode() {
            }

            @Override
            public int getFolderId() {
                return 0;
            }
        });

        layout.addView(downloadsContainer, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
        ));

        return fragmentView;
    }

    @Override
    public void onFragmentDestroy() {
        downloadsContainer = null;
        super.onFragmentDestroy();
    }
}
