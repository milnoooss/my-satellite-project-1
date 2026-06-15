package org.cloudsky.cordovaPlugins;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import net.sourceforge.zbar.Image;
import net.sourceforge.zbar.ImageScanner;
import net.sourceforge.zbar.Symbol;
import net.sourceforge.zbar.SymbolSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes11.dex */
public class ZBarScannerActivity extends Activity implements SurfaceHolder.Callback {
    private static final int CAMERA_PERMISSION_REQUEST = 1;
    public static final String EXTRA_PARAMS = "params";
    public static final String EXTRA_QRVALUE = "qrValue";
    public static final int RESULT_ERROR = 2;
    private static int autoFocusInterval = 2000;
    private Handler autoFocusHandler;
    private Camera camera;
    String flashMode;
    private SurfaceHolder holder;
    private String package_name;
    private Resources resources;
    private ImageScanner scanner;
    private SurfaceView scannerSurface;
    private int surfH;
    private int surfW;
    String whichCamera;
    private Collection mFormats = null;
    private Camera.AutoFocusCallback autoFocusCb = new 2();
    private Runnable doAutoFocus = new 3();
    private Camera.PreviewCallback previewCb = new 4();

    static /* bridge */ /* synthetic */ Camera.AutoFocusCallback -$$Nest$fgetautoFocusCb(ZBarScannerActivity zBarScannerActivity) {
        return zBarScannerActivity.autoFocusCb;
    }

    static /* bridge */ /* synthetic */ Handler -$$Nest$fgetautoFocusHandler(ZBarScannerActivity zBarScannerActivity) {
        return zBarScannerActivity.autoFocusHandler;
    }

    static /* bridge */ /* synthetic */ Camera -$$Nest$fgetcamera(ZBarScannerActivity zBarScannerActivity) {
        return zBarScannerActivity.camera;
    }

    static /* bridge */ /* synthetic */ Runnable -$$Nest$fgetdoAutoFocus(ZBarScannerActivity zBarScannerActivity) {
        return zBarScannerActivity.doAutoFocus;
    }

    static /* bridge */ /* synthetic */ ImageScanner -$$Nest$fgetscanner(ZBarScannerActivity zBarScannerActivity) {
        return zBarScannerActivity.scanner;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$fputsurfH(ZBarScannerActivity zBarScannerActivity, int i) {
        zBarScannerActivity.surfH = i;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$fputsurfW(ZBarScannerActivity zBarScannerActivity, int i) {
        zBarScannerActivity.surfW = i;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$mmatchSurfaceToPreviewRatio(ZBarScannerActivity zBarScannerActivity) {
        zBarScannerActivity.matchSurfaceToPreviewRatio();
    }

    static /* bridge */ /* synthetic */ int -$$Nest$sfgetautoFocusInterval() {
        return autoFocusInterval;
    }

    static {
        System.loadLibrary("iconv");
    }

    public void onCreate(Bundle savedInstanceState) {
        int permissionCheck = ContextCompat.checkSelfPermission(getBaseContext(), "android.permission.CAMERA");
        if (permissionCheck == 0) {
            setUpCamera();
        } else {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 1);
        }
        super.onCreate(savedInstanceState);
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        switch (requestCode) {
            case 1:
                if (grantResults.length > 0 && grantResults[0] == 0) {
                    setUpCamera();
                    break;
                } else {
                    onBackPressed();
                    break;
                }
                break;
        }
    }

    private void setUpCamera() {
        JSONObject params;
        Intent startIntent = getIntent();
        String paramStr = startIntent.getStringExtra("params");
        try {
            params = new JSONObject(paramStr);
        } catch (JSONException e) {
            params = new JSONObject();
        }
        String textTitle = params.optString("text_title");
        String textInstructions = params.optString("text_instructions");
        Boolean drawSight = Boolean.valueOf(params.optBoolean("drawSight", true));
        this.whichCamera = params.optString("camera");
        this.flashMode = params.optString("flash");
        this.autoFocusHandler = new Handler();
        this.scanner = new ImageScanner();
        this.scanner.setConfig(0, 256, 3);
        this.scanner.setConfig(0, 257, 3);
        for (ZBarcodeFormat format : getFormats()) {
            this.scanner.setConfig(format.getId(), 0, 1);
        }
        setContentView(getResourceId("layout/cszbarscanner"));
        TextView view_textTitle = findViewById(getResourceId("id/csZbarScannerTitle"));
        TextView view_textInstructions = findViewById(getResourceId("id/csZbarScannerInstructions"));
        view_textTitle.setText(textTitle);
        view_textInstructions.setText(textInstructions);
        if (!drawSight.booleanValue()) {
            findViewById(getResourceId("id/csZbarScannerSight")).setVisibility(4);
        }
        this.scannerSurface = new 1(this);
        this.scannerSurface.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        this.scannerSurface.getHolder().addCallback(this);
        FrameLayout scannerView = findViewById(getResourceId("id/csZbarScannerView"));
        scannerView.addView(this.scannerSurface);
        findViewById(getResourceId("id/csZbarScannerTitle")).bringToFront();
        findViewById(getResourceId("id/csZbarScannerInstructions")).bringToFront();
        findViewById(getResourceId("id/csZbarScannerSightContainer")).bringToFront();
        findViewById(getResourceId("id/csZbarScannerSight")).bringToFront();
        scannerView.requestLayout();
        scannerView.invalidate();
    }

    class 1 extends SurfaceView {
        1(Context arg0) {
            super(arg0);
        }

        public void onSizeChanged(int w, int h, int oldW, int oldH) {
            ZBarScannerActivity.-$$Nest$fputsurfW(ZBarScannerActivity.this, w);
            ZBarScannerActivity.-$$Nest$fputsurfH(ZBarScannerActivity.this, h);
            ZBarScannerActivity.-$$Nest$mmatchSurfaceToPreviewRatio(ZBarScannerActivity.this);
        }
    }

    public void onResume() {
        super.onResume();
        try {
            if (this.whichCamera.equals("front")) {
                int numCams = Camera.getNumberOfCameras();
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                for (int i = 0; i < numCams; i++) {
                    Camera.getCameraInfo(i, cameraInfo);
                    if (cameraInfo.facing == 1) {
                        this.camera = Camera.open(i);
                    }
                }
            } else {
                this.camera = Camera.open();
            }
            if (this.camera == null) {
                throw new Exception("Error: No suitable camera found.");
            }
        } catch (Exception e) {
        } catch (RuntimeException e2) {
        }
    }

    private void setCameraDisplayOrientation(Activity activity, int cameraId) {
        int result;
        Camera.CameraInfo info = new Camera.CameraInfo();
        Camera.getCameraInfo(cameraId, info);
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        int degrees = 0;
        switch (rotation) {
            case 0:
                degrees = 0;
                break;
            case 1:
                degrees = 90;
                break;
            case 2:
                degrees = 180;
                break;
            case 3:
                degrees = 270;
                break;
        }
        if (info.facing == 1) {
            int result2 = (info.orientation + degrees) % 360;
            result = (360 - result2) % 360;
        } else {
            result = ((info.orientation - degrees) + 360) % 360;
        }
        this.camera.setDisplayOrientation(result);
    }

    public void onPause() {
        releaseCamera();
        super.onPause();
    }

    public void onDestroy() {
        if (this.scanner != null) {
            this.scanner.destroy();
        }
        super.onDestroy();
    }

    public void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    public void surfaceCreated(SurfaceHolder hld) {
        tryStopPreview();
        this.holder = hld;
        tryStartPreview();
    }

    public void surfaceDestroyed(SurfaceHolder holder) {
        die("The camera surface was destroyed");
    }

    public void surfaceChanged(SurfaceHolder hld, int fmt, int w, int h) {
        if (hld.getSurface() == null) {
            die("There is no camera surface");
        }
        this.surfW = w;
        this.surfH = h;
        matchSurfaceToPreviewRatio();
        tryStopPreview();
        this.holder = hld;
        tryStartPreview();
    }

    public void onConfigurationChanged(Configuration newConfig) {
        int rotation;
        super.onConfigurationChanged(newConfig);
        int rotation2 = getWindowManager().getDefaultDisplay().getRotation();
        switch (rotation2) {
            case 0:
                rotation = 90;
                break;
            case 1:
                rotation = 0;
                break;
            case 2:
                rotation = 270;
                break;
            case 3:
                rotation = 180;
                break;
            default:
                rotation = 90;
                break;
        }
        this.camera.setDisplayOrientation(rotation);
        this.camera.getParameters();
        tryStopPreview();
        tryStartPreview();
    }

    public void toggleFlash(View view) {
        this.camera.startPreview();
        Camera.Parameters camParams = this.camera.getParameters();
        try {
            if (camParams.getFlashMode().equals("off") && !camParams.getFlashMode().equals("torch") && !camParams.getFlashMode().equals("on")) {
                camParams.setFlashMode("torch");
            } else {
                camParams.setFlashMode("off");
            }
        } catch (RuntimeException e) {
        }
        try {
            this.camera.setPreviewDisplay(this.holder);
            this.camera.setPreviewCallback(this.previewCb);
            this.camera.startPreview();
            this.camera.autoFocus(this.autoFocusCb);
            camParams.setFocusMode("continuous-picture");
            this.camera.setParameters(camParams);
        } catch (RuntimeException e2) {
            Log.d("csZBar", "Unsupported camera parameter reported for flash mode: " + this.flashMode);
        } catch (IOException e3) {
            Log.d("csZBar", "Wrong holder data" + this.flashMode);
        }
    }

    class 2 implements Camera.AutoFocusCallback {
        2() {
        }

        public void onAutoFocus(boolean success, Camera camera) {
            try {
                camera.cancelAutoFocus();
                ZBarScannerActivity.-$$Nest$fgetautoFocusHandler(ZBarScannerActivity.this).postDelayed(ZBarScannerActivity.-$$Nest$fgetdoAutoFocus(ZBarScannerActivity.this), ZBarScannerActivity.-$$Nest$sfgetautoFocusInterval());
            } catch (Exception e) {
            }
        }
    }

    class 3 implements Runnable {
        3() {
        }

        public void run() {
            if (ZBarScannerActivity.-$$Nest$fgetcamera(ZBarScannerActivity.this) != null) {
                ZBarScannerActivity.-$$Nest$fgetcamera(ZBarScannerActivity.this).autoFocus(ZBarScannerActivity.-$$Nest$fgetautoFocusCb(ZBarScannerActivity.this));
            }
        }
    }

    class 4 implements Camera.PreviewCallback {
        4() {
        }

        public void onPreviewFrame(byte[] data, Camera camera) {
            Camera.Parameters parameters = camera.getParameters();
            Camera.Size size = parameters.getPreviewSize();
            Image barcode = new Image(size.width, size.height, "Y800");
            barcode.setData(data);
            if (ZBarScannerActivity.-$$Nest$fgetscanner(ZBarScannerActivity.this).scanImage(barcode) != 0) {
                SymbolSet syms = ZBarScannerActivity.-$$Nest$fgetscanner(ZBarScannerActivity.this).getResults();
                Iterator it = syms.iterator();
                while (it.hasNext()) {
                    Symbol sym = (Symbol) it.next();
                    String qrValue = sym.getData();
                    Intent result = new Intent();
                    result.putExtra("qrValue", qrValue);
                    ZBarScannerActivity.this.setResult(-1, result);
                    ZBarScannerActivity.this.finish();
                }
            }
        }
    }

    private void die(String msg) {
        setResult(2);
        finish();
    }

    private int getResourceId(String typeAndName) {
        if (this.package_name == null) {
            this.package_name = getApplication().getPackageName();
        }
        if (this.resources == null) {
            this.resources = getApplication().getResources();
        }
        return this.resources.getIdentifier(typeAndName, (String) null, this.package_name);
    }

    private void releaseCamera() {
        if (this.camera != null) {
            this.autoFocusHandler.removeCallbacks(this.doAutoFocus);
            this.camera.setPreviewCallback((Camera.PreviewCallback) null);
            this.camera.release();
            this.camera = null;
        }
    }

    private void matchSurfaceToPreviewRatio() {
        if (this.camera == null || this.surfW == 0 || this.surfH == 0) {
            return;
        }
        Camera.Parameters params = this.camera.getParameters();
        Camera.Size size = params.getPreviewSize();
        float previewRatio = size.height / size.width;
        float surfaceRatio = this.surfW / this.surfH;
        if (previewRatio > surfaceRatio) {
            this.scannerSurface.setLayoutParams(new FrameLayout.LayoutParams(this.surfW, Math.round(this.surfW / previewRatio), 17));
        } else if (previewRatio < surfaceRatio) {
            this.scannerSurface.setLayoutParams(new FrameLayout.LayoutParams(Math.round(this.surfH * previewRatio), this.surfH, 17));
        }
    }

    private void tryStopPreview() {
        try {
            this.camera.stopPreview();
        } catch (Exception e) {
        }
    }

    public Collection getFormats() {
        if (this.mFormats == null) {
            return ZBarcodeFormat.ALL_FORMATS;
        }
        return this.mFormats;
    }

    private void tryStartPreview() {
        if (this.holder != null) {
            try {
                int rotation = getWindowManager().getDefaultDisplay().getRotation();
                switch (rotation) {
                }
                setCameraDisplayOrientation(this, 0);
                Camera.Parameters camParams = this.camera.getParameters();
                try {
                    camParams.setFocusMode("continuous-picture");
                    this.camera.setParameters(camParams);
                } catch (Exception e) {
                }
                this.camera.setPreviewDisplay(this.holder);
                this.camera.setPreviewCallback(this.previewCb);
                this.camera.startPreview();
                this.camera.autoFocus(this.autoFocusCb);
            } catch (IOException e2) {
                die("Could not start camera preview: " + e2.getMessage());
            }
        }
    }
}
