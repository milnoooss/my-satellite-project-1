package org.apache.cordova;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.EditText;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes2.dex */
public class CordovaDialogsHelper {
    private final Context context;
    private AlertDialog lastHandledDialog;

    public interface Result {
        void gotResult(boolean z, String str);
    }

    public CordovaDialogsHelper(Context context) {
        this.context = context;
    }

    public void showAlert(String message, Result result) {
        AlertDialog.Builder dlg = new AlertDialog.Builder(this.context);
        dlg.setMessage(message);
        dlg.setTitle("Alert");
        dlg.setCancelable(true);
        dlg.setPositiveButton(17039370, new 1(result));
        dlg.setOnCancelListener(new 2(result));
        dlg.setOnKeyListener(new 3(result));
        this.lastHandledDialog = dlg.show();
    }

    class 1 implements DialogInterface.OnClickListener {
        final /* synthetic */ Result val$result;

        1(Result result) {
            this.val$result = result;
        }

        public void onClick(DialogInterface dialog, int which) {
            this.val$result.gotResult(true, null);
        }
    }

    class 2 implements DialogInterface.OnCancelListener {
        final /* synthetic */ Result val$result;

        2(Result result) {
            this.val$result = result;
        }

        public void onCancel(DialogInterface dialog) {
            this.val$result.gotResult(false, null);
        }
    }

    class 3 implements DialogInterface.OnKeyListener {
        final /* synthetic */ Result val$result;

        3(Result result) {
            this.val$result = result;
        }

        public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
            if (keyCode != 4) {
                return true;
            }
            this.val$result.gotResult(true, null);
            return false;
        }
    }

    public void showConfirm(String message, Result result) {
        AlertDialog.Builder dlg = new AlertDialog.Builder(this.context);
        dlg.setMessage(message);
        dlg.setTitle("Confirm");
        dlg.setCancelable(true);
        dlg.setPositiveButton(17039370, new 4(result));
        dlg.setNegativeButton(17039360, new 5(result));
        dlg.setOnCancelListener(new 6(result));
        dlg.setOnKeyListener(new 7(result));
        this.lastHandledDialog = dlg.show();
    }

    class 4 implements DialogInterface.OnClickListener {
        final /* synthetic */ Result val$result;

        4(Result result) {
            this.val$result = result;
        }

        public void onClick(DialogInterface dialog, int which) {
            this.val$result.gotResult(true, null);
        }
    }

    class 5 implements DialogInterface.OnClickListener {
        final /* synthetic */ Result val$result;

        5(Result result) {
            this.val$result = result;
        }

        public void onClick(DialogInterface dialog, int which) {
            this.val$result.gotResult(false, null);
        }
    }

    class 6 implements DialogInterface.OnCancelListener {
        final /* synthetic */ Result val$result;

        6(Result result) {
            this.val$result = result;
        }

        public void onCancel(DialogInterface dialog) {
            this.val$result.gotResult(false, null);
        }
    }

    class 7 implements DialogInterface.OnKeyListener {
        final /* synthetic */ Result val$result;

        7(Result result) {
            this.val$result = result;
        }

        public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
            if (keyCode == 4) {
                this.val$result.gotResult(false, null);
                return false;
            }
            return true;
        }
    }

    public void showPrompt(String message, String defaultValue, Result result) {
        AlertDialog.Builder dlg = new AlertDialog.Builder(this.context);
        dlg.setMessage(message);
        EditText input = new EditText(this.context);
        if (defaultValue != null) {
            input.setText(defaultValue);
        }
        dlg.setView(input);
        dlg.setCancelable(false);
        dlg.setPositiveButton(17039370, new 8(input, result));
        dlg.setNegativeButton(17039360, new 9(result));
        this.lastHandledDialog = dlg.show();
    }

    class 8 implements DialogInterface.OnClickListener {
        final /* synthetic */ EditText val$input;
        final /* synthetic */ Result val$result;

        8(EditText editText, Result result) {
            this.val$input = editText;
            this.val$result = result;
        }

        public void onClick(DialogInterface dialog, int which) {
            String userText = this.val$input.getText().toString();
            this.val$result.gotResult(true, userText);
        }
    }

    class 9 implements DialogInterface.OnClickListener {
        final /* synthetic */ Result val$result;

        9(Result result) {
            this.val$result = result;
        }

        public void onClick(DialogInterface dialog, int which) {
            this.val$result.gotResult(false, null);
        }
    }

    public void destroyLastDialog() {
        if (this.lastHandledDialog != null) {
            this.lastHandledDialog.cancel();
        }
    }
}
