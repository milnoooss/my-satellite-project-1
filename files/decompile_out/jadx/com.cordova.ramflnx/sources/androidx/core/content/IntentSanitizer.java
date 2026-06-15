package androidx.core.content;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import androidx.core.util.Predicate;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class IntentSanitizer {
    private static final String TAG = "IntentSanitizer";
    private boolean mAllowAnyComponent;
    private boolean mAllowClipDataText;
    private boolean mAllowIdentifier;
    private boolean mAllowSelector;
    private boolean mAllowSourceBounds;
    private Predicate mAllowedActions;
    private Predicate mAllowedCategories;
    private Predicate mAllowedClipData;
    private Predicate mAllowedClipDataUri;
    private Predicate mAllowedComponents;
    private Predicate mAllowedData;
    private Map mAllowedExtras;
    private int mAllowedFlags;
    private Predicate mAllowedPackages;
    private Predicate mAllowedTypes;

    /* synthetic */ IntentSanitizer(1 x0) {
        this();
    }

    static /* synthetic */ boolean access$1002(IntentSanitizer x0, boolean x1) {
        x0.mAllowClipDataText = x1;
        return x1;
    }

    static /* synthetic */ int access$102(IntentSanitizer x0, int x1) {
        x0.mAllowedFlags = x1;
        return x1;
    }

    static /* synthetic */ Predicate access$1102(IntentSanitizer x0, Predicate x1) {
        x0.mAllowedClipDataUri = x1;
        return x1;
    }

    static /* synthetic */ Predicate access$1202(IntentSanitizer x0, Predicate x1) {
        x0.mAllowedClipData = x1;
        return x1;
    }

    static /* synthetic */ boolean access$1302(IntentSanitizer x0, boolean x1) {
        x0.mAllowIdentifier = x1;
        return x1;
    }

    static /* synthetic */ boolean access$1402(IntentSanitizer x0, boolean x1) {
        x0.mAllowSelector = x1;
        return x1;
    }

    static /* synthetic */ boolean access$1502(IntentSanitizer x0, boolean x1) {
        x0.mAllowSourceBounds = x1;
        return x1;
    }

    static /* synthetic */ Predicate access$202(IntentSanitizer x0, Predicate x1) {
        x0.mAllowedActions = x1;
        return x1;
    }

    static /* synthetic */ Predicate access$302(IntentSanitizer x0, Predicate x1) {
        x0.mAllowedData = x1;
        return x1;
    }

    static /* synthetic */ Predicate access$402(IntentSanitizer x0, Predicate x1) {
        x0.mAllowedTypes = x1;
        return x1;
    }

    static /* synthetic */ Predicate access$502(IntentSanitizer x0, Predicate x1) {
        x0.mAllowedCategories = x1;
        return x1;
    }

    static /* synthetic */ Predicate access$602(IntentSanitizer x0, Predicate x1) {
        x0.mAllowedPackages = x1;
        return x1;
    }

    static /* synthetic */ boolean access$702(IntentSanitizer x0, boolean x1) {
        x0.mAllowAnyComponent = x1;
        return x1;
    }

    static /* synthetic */ Predicate access$802(IntentSanitizer x0, Predicate x1) {
        x0.mAllowedComponents = x1;
        return x1;
    }

    static /* synthetic */ Map access$902(IntentSanitizer x0, Map x1) {
        x0.mAllowedExtras = x1;
        return x1;
    }

    private IntentSanitizer() {
    }

    static /* synthetic */ void lambda$sanitizeByFiltering$0(String msg) {
    }

    public Intent sanitizeByFiltering(Intent in) {
        return sanitize(in, new IntentSanitizer$$ExternalSyntheticLambda1());
    }

    public Intent sanitizeByThrowing(Intent in) {
        return sanitize(in, new IntentSanitizer$$ExternalSyntheticLambda0());
    }

    static /* synthetic */ void lambda$sanitizeByThrowing$1(String msg) {
        throw new SecurityException(msg);
    }

    public Intent sanitize(Intent in, Consumer consumer) {
        Intent intent = new Intent();
        ComponentName componentName = in.getComponent();
        if ((this.mAllowAnyComponent && componentName == null) || this.mAllowedComponents.test(componentName)) {
            intent.setComponent(componentName);
        } else {
            consumer.accept("Component is not allowed: " + componentName);
            intent.setComponent(new ComponentName("android", "java.lang.Void"));
        }
        String packageName = in.getPackage();
        if (packageName == null || this.mAllowedPackages.test(packageName)) {
            intent.setPackage(packageName);
        } else {
            consumer.accept("Package is not allowed: " + packageName);
        }
        if ((this.mAllowedFlags | in.getFlags()) == this.mAllowedFlags) {
            intent.setFlags(in.getFlags());
        } else {
            intent.setFlags(this.mAllowedFlags & in.getFlags());
            consumer.accept("The intent contains flags that are not allowed: 0x" + Integer.toHexString(in.getFlags() & (~this.mAllowedFlags)));
        }
        String action = in.getAction();
        if (action == null || this.mAllowedActions.test(action)) {
            intent.setAction(action);
        } else {
            consumer.accept("Action is not allowed: " + action);
        }
        Uri data = in.getData();
        if (data == null || this.mAllowedData.test(data)) {
            intent.setData(data);
        } else {
            consumer.accept("Data is not allowed: " + data);
        }
        String type = in.getType();
        if (type == null || this.mAllowedTypes.test(type)) {
            intent.setDataAndType(intent.getData(), type);
        } else {
            consumer.accept("Type is not allowed: " + type);
        }
        Set<String> categories = in.getCategories();
        if (categories != null) {
            for (String category : categories) {
                if (this.mAllowedCategories.test(category)) {
                    intent.addCategory(category);
                } else {
                    consumer.accept("Category is not allowed: " + category);
                }
            }
        }
        Bundle extras = in.getExtras();
        if (extras != null) {
            for (String key : extras.keySet()) {
                if (key.equals("android.intent.extra.STREAM") && (this.mAllowedFlags & 1) == 0) {
                    consumer.accept("Allowing Extra Stream requires also allowing at least  FLAG_GRANT_READ_URI_PERMISSION Flag.");
                } else if (key.equals("output") && ((~this.mAllowedFlags) & 3) != 0) {
                    consumer.accept("Allowing Extra Output requires also allowing FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION Flags.");
                } else {
                    Object value = extras.get(key);
                    Predicate<Object> test = (Predicate) this.mAllowedExtras.get(key);
                    if (test != null && test.test(value)) {
                        putExtra(intent, key, value);
                    } else {
                        consumer.accept("Extra is not allowed. Key: " + key + ". Value: " + value);
                    }
                }
            }
        }
        sanitizeClipData(in, intent, this.mAllowedClipData, this.mAllowClipDataText, this.mAllowedClipDataUri, consumer);
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.mAllowIdentifier) {
                Api29Impl.setIdentifier(intent, Api29Impl.getIdentifier(in));
            } else if (Api29Impl.getIdentifier(in) != null) {
                consumer.accept("Identifier is not allowed: " + Api29Impl.getIdentifier(in));
            }
        }
        if (this.mAllowSelector) {
            intent.setSelector(in.getSelector());
        } else if (in.getSelector() != null) {
            consumer.accept("Selector is not allowed: " + in.getSelector());
        }
        if (this.mAllowSourceBounds) {
            intent.setSourceBounds(in.getSourceBounds());
        } else if (in.getSourceBounds() != null) {
            consumer.accept("SourceBounds is not allowed: " + in.getSourceBounds());
        }
        return intent;
    }

    private void putExtra(Intent intent, String key, Object value) {
        if (value == null) {
            intent.getExtras().putString(key, (String) null);
            return;
        }
        if (value instanceof Parcelable) {
            intent.putExtra(key, (Parcelable) value);
        } else if (value instanceof Parcelable[]) {
            intent.putExtra(key, (Parcelable[]) value);
        } else {
            if (value instanceof Serializable) {
                intent.putExtra(key, (Serializable) value);
                return;
            }
            throw new IllegalArgumentException("Unsupported type " + value.getClass());
        }
    }

    public static final class Builder {
        private static final int HISTORY_STACK_FLAGS = 2112614400;
        private static final int RECEIVER_FLAGS = 2015363072;
        private boolean mAllowAnyComponent;
        private boolean mAllowIdentifier;
        private boolean mAllowSelector;
        private boolean mAllowSomeComponents;
        private boolean mAllowSourceBounds;
        private int mAllowedFlags;
        private Predicate mAllowedActions = new IntentSanitizer$Builder$$ExternalSyntheticLambda10();
        private Predicate mAllowedData = new IntentSanitizer$Builder$$ExternalSyntheticLambda11();
        private Predicate mAllowedTypes = new IntentSanitizer$Builder$$ExternalSyntheticLambda12();
        private Predicate mAllowedCategories = new IntentSanitizer$Builder$$ExternalSyntheticLambda13();
        private Predicate mAllowedPackages = new IntentSanitizer$Builder$$ExternalSyntheticLambda14();
        private Predicate mAllowedComponents = new IntentSanitizer$Builder$$ExternalSyntheticLambda15();
        private Map mAllowedExtras = new HashMap();
        private boolean mAllowClipDataText = false;
        private Predicate mAllowedClipDataUri = new IntentSanitizer$Builder$$ExternalSyntheticLambda16();
        private Predicate mAllowedClipData = new IntentSanitizer$Builder$$ExternalSyntheticLambda17();

        static /* synthetic */ boolean lambda$new$0(String v) {
            return false;
        }

        static /* synthetic */ boolean lambda$new$1(Uri v) {
            return false;
        }

        static /* synthetic */ boolean lambda$new$2(String v) {
            return false;
        }

        static /* synthetic */ boolean lambda$new$3(String v) {
            return false;
        }

        static /* synthetic */ boolean lambda$new$4(String v) {
            return false;
        }

        static /* synthetic */ boolean lambda$new$5(ComponentName v) {
            return false;
        }

        static /* synthetic */ boolean lambda$new$6(Uri v) {
            return false;
        }

        static /* synthetic */ boolean lambda$new$7(ClipData v) {
            return false;
        }

        public Builder allowFlags(int flags) {
            this.mAllowedFlags |= flags;
            return this;
        }

        public Builder allowHistoryStackFlags() {
            this.mAllowedFlags |= 2112614400;
            return this;
        }

        public Builder allowReceiverFlags() {
            this.mAllowedFlags |= 2015363072;
            return this;
        }

        public Builder allowAction(String action) {
            Preconditions.checkNotNull(action);
            Objects.requireNonNull(action);
            allowAction(new IntentSanitizer$Builder$$ExternalSyntheticLambda1(action));
            return this;
        }

        public Builder allowAction(Predicate predicate) {
            Preconditions.checkNotNull(predicate);
            this.mAllowedActions = this.mAllowedActions.or(predicate);
            return this;
        }

        public Builder allowDataWithAuthority(String authority) {
            Preconditions.checkNotNull(authority);
            allowData(new IntentSanitizer$Builder$$ExternalSyntheticLambda3(authority));
            return this;
        }

        static /* synthetic */ boolean lambda$allowDataWithAuthority$8(String authority, Uri v) {
            return authority.equals(v.getAuthority());
        }

        public Builder allowData(Predicate predicate) {
            Preconditions.checkNotNull(predicate);
            this.mAllowedData = this.mAllowedData.or(predicate);
            return this;
        }

        public Builder allowType(String type) {
            Preconditions.checkNotNull(type);
            Objects.requireNonNull(type);
            return allowType(new IntentSanitizer$Builder$$ExternalSyntheticLambda1(type));
        }

        public Builder allowType(Predicate predicate) {
            Preconditions.checkNotNull(predicate);
            this.mAllowedTypes = this.mAllowedTypes.or(predicate);
            return this;
        }

        public Builder allowCategory(String category) {
            Preconditions.checkNotNull(category);
            Objects.requireNonNull(category);
            return allowCategory(new IntentSanitizer$Builder$$ExternalSyntheticLambda1(category));
        }

        public Builder allowCategory(Predicate predicate) {
            Preconditions.checkNotNull(predicate);
            this.mAllowedCategories = this.mAllowedCategories.or(predicate);
            return this;
        }

        public Builder allowPackage(String packageName) {
            Preconditions.checkNotNull(packageName);
            Objects.requireNonNull(packageName);
            return allowPackage(new IntentSanitizer$Builder$$ExternalSyntheticLambda1(packageName));
        }

        public Builder allowPackage(Predicate predicate) {
            Preconditions.checkNotNull(predicate);
            this.mAllowedPackages = this.mAllowedPackages.or(predicate);
            return this;
        }

        public Builder allowComponent(ComponentName component) {
            Preconditions.checkNotNull(component);
            Objects.requireNonNull(component);
            return allowComponent(new IntentSanitizer$Builder$$ExternalSyntheticLambda5(component));
        }

        public Builder allowComponent(Predicate predicate) {
            Preconditions.checkNotNull(predicate);
            this.mAllowSomeComponents = true;
            this.mAllowedComponents = this.mAllowedComponents.or(predicate);
            return this;
        }

        public Builder allowComponentWithPackage(String packageName) {
            Preconditions.checkNotNull(packageName);
            return allowComponent(new IntentSanitizer$Builder$$ExternalSyntheticLambda2(packageName));
        }

        static /* synthetic */ boolean lambda$allowComponentWithPackage$9(String packageName, ComponentName v) {
            return packageName.equals(v.getPackageName());
        }

        public Builder allowAnyComponent() {
            this.mAllowAnyComponent = true;
            this.mAllowedComponents = new IntentSanitizer$Builder$$ExternalSyntheticLambda6();
            return this;
        }

        static /* synthetic */ boolean lambda$allowAnyComponent$10(ComponentName v) {
            return true;
        }

        public Builder allowClipDataText() {
            this.mAllowClipDataText = true;
            return this;
        }

        public Builder allowClipDataUriWithAuthority(String authority) {
            Preconditions.checkNotNull(authority);
            return allowClipDataUri(new IntentSanitizer$Builder$$ExternalSyntheticLambda7(authority));
        }

        static /* synthetic */ boolean lambda$allowClipDataUriWithAuthority$11(String authority, Uri v) {
            return authority.equals(v.getAuthority());
        }

        public Builder allowClipDataUri(Predicate predicate) {
            Preconditions.checkNotNull(predicate);
            this.mAllowedClipDataUri = this.mAllowedClipDataUri.or(predicate);
            return this;
        }

        public Builder allowClipData(Predicate predicate) {
            Preconditions.checkNotNull(predicate);
            this.mAllowedClipData = this.mAllowedClipData.or(predicate);
            return this;
        }

        static /* synthetic */ boolean lambda$allowExtra$12(Object v) {
            return true;
        }

        public Builder allowExtra(String key, Class cls) {
            return allowExtra(key, cls, new IntentSanitizer$Builder$$ExternalSyntheticLambda18());
        }

        public Builder allowExtra(String key, Class cls, Predicate predicate) {
            Preconditions.checkNotNull(key);
            Preconditions.checkNotNull(cls);
            Preconditions.checkNotNull(predicate);
            return allowExtra(key, new IntentSanitizer$Builder$$ExternalSyntheticLambda4(cls, predicate));
        }

        static /* synthetic */ boolean lambda$allowExtra$13(Class clazz, Predicate valueFilter, Object v) {
            return clazz.isInstance(v) && valueFilter.test(clazz.cast(v));
        }

        public Builder allowExtra(String key, Predicate predicate) {
            Preconditions.checkNotNull(key);
            Preconditions.checkNotNull(predicate);
            Predicate<Object> allowedExtra = (Predicate) this.mAllowedExtras.get(key);
            if (allowedExtra == null) {
                allowedExtra = new IntentSanitizer$Builder$$ExternalSyntheticLambda8();
            }
            this.mAllowedExtras.put(key, allowedExtra.or(predicate));
            return this;
        }

        static /* synthetic */ boolean lambda$allowExtra$14(Object v) {
            return false;
        }

        public Builder allowExtraStreamUriWithAuthority(String uriAuthority) {
            Preconditions.checkNotNull(uriAuthority);
            allowExtra("android.intent.extra.STREAM", Uri.class, new IntentSanitizer$Builder$$ExternalSyntheticLambda9(uriAuthority));
            return this;
        }

        static /* synthetic */ boolean lambda$allowExtraStreamUriWithAuthority$15(String uriAuthority, Uri v) {
            return uriAuthority.equals(v.getAuthority());
        }

        public Builder allowExtraStream(Predicate predicate) {
            allowExtra("android.intent.extra.STREAM", Uri.class, predicate);
            return this;
        }

        public Builder allowExtraOutput(String uriAuthority) {
            allowExtra("output", Uri.class, new IntentSanitizer$Builder$$ExternalSyntheticLambda0(uriAuthority));
            return this;
        }

        static /* synthetic */ boolean lambda$allowExtraOutput$16(String uriAuthority, Uri v) {
            return uriAuthority.equals(v.getAuthority());
        }

        public Builder allowExtraOutput(Predicate predicate) {
            allowExtra("output", Uri.class, predicate);
            return this;
        }

        public Builder allowIdentifier() {
            this.mAllowIdentifier = true;
            return this;
        }

        public Builder allowSelector() {
            this.mAllowSelector = true;
            return this;
        }

        public Builder allowSourceBounds() {
            this.mAllowSourceBounds = true;
            return this;
        }

        public IntentSanitizer build() {
            if ((this.mAllowAnyComponent && this.mAllowSomeComponents) || (!this.mAllowAnyComponent && !this.mAllowSomeComponents)) {
                throw new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
            }
            IntentSanitizer sanitizer = new IntentSanitizer(null);
            IntentSanitizer.access$102(sanitizer, this.mAllowedFlags);
            IntentSanitizer.access$202(sanitizer, this.mAllowedActions);
            IntentSanitizer.access$302(sanitizer, this.mAllowedData);
            IntentSanitizer.access$402(sanitizer, this.mAllowedTypes);
            IntentSanitizer.access$502(sanitizer, this.mAllowedCategories);
            IntentSanitizer.access$602(sanitizer, this.mAllowedPackages);
            IntentSanitizer.access$702(sanitizer, this.mAllowAnyComponent);
            IntentSanitizer.access$802(sanitizer, this.mAllowedComponents);
            IntentSanitizer.access$902(sanitizer, this.mAllowedExtras);
            IntentSanitizer.access$1002(sanitizer, this.mAllowClipDataText);
            IntentSanitizer.access$1102(sanitizer, this.mAllowedClipDataUri);
            IntentSanitizer.access$1202(sanitizer, this.mAllowedClipData);
            IntentSanitizer.access$1302(sanitizer, this.mAllowIdentifier);
            IntentSanitizer.access$1402(sanitizer, this.mAllowSelector);
            IntentSanitizer.access$1502(sanitizer, this.mAllowSourceBounds);
            return sanitizer;
        }
    }

    static void sanitizeClipData(Intent in, Intent out, Predicate predicate, boolean mAllowClipDataText, Predicate predicate2, Consumer consumer) {
        ClipData clipData = in.getClipData();
        if (clipData == null) {
            return;
        }
        ClipData newClipData = null;
        if (predicate != null && predicate.test(clipData)) {
            out.setClipData(clipData);
            return;
        }
        for (int i = 0; i < clipData.getItemCount(); i++) {
            ClipData.Item item = clipData.getItemAt(i);
            if (Build.VERSION.SDK_INT >= 31) {
                Api31Impl.checkOtherMembers(i, item, consumer);
            } else {
                checkOtherMembers(i, item, consumer);
            }
            CharSequence itemText = null;
            if (mAllowClipDataText) {
                itemText = item.getText();
            } else if (item.getText() != null) {
                consumer.accept("Item text cannot contain value. Item position: " + i + ". Text: " + item.getText());
            }
            Uri itemUri = null;
            if (predicate2 == null) {
                if (item.getUri() != null) {
                    consumer.accept("Item URI is not allowed. Item position: " + i + ". URI: " + item.getUri());
                }
            } else if (item.getUri() == null || predicate2.test(item.getUri())) {
                itemUri = item.getUri();
            } else {
                consumer.accept("Item URI is not allowed. Item position: " + i + ". URI: " + item.getUri());
            }
            if (itemText != null || itemUri != null) {
                if (newClipData == null) {
                    newClipData = new ClipData(clipData.getDescription(), new ClipData.Item(itemText, (Intent) null, itemUri));
                } else {
                    newClipData.addItem(new ClipData.Item(itemText, (Intent) null, itemUri));
                }
            }
        }
        if (newClipData != null) {
            out.setClipData(newClipData);
        }
    }

    private static void checkOtherMembers(int i, ClipData.Item item, Consumer consumer) {
        if (item.getHtmlText() != null || item.getIntent() != null) {
            consumer.accept("ClipData item at position " + i + " contains htmlText, textLinks or intent: " + item);
        }
    }

    private static class Api31Impl {
        private Api31Impl() {
        }

        static void checkOtherMembers(int i, ClipData.Item item, Consumer consumer) {
            if (item.getHtmlText() != null || item.getIntent() != null || item.getTextLinks() != null) {
                consumer.accept("ClipData item at position " + i + " contains htmlText, textLinks or intent: " + item);
            }
        }
    }

    private static class Api29Impl {
        private Api29Impl() {
        }

        static Intent setIdentifier(Intent intent, String identifier) {
            return intent.setIdentifier(identifier);
        }

        static String getIdentifier(Intent intent) {
            return intent.getIdentifier();
        }
    }
}
