package p307j1;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

/* renamed from: j1.i */
/* loaded from: classes3.dex */
public final class C8897i {

    /* renamed from: a */
    public final Bundle f37198a;

    /* renamed from: b */
    public IconCompat f37199b;

    /* renamed from: c */
    public final AbstractC8910v[] f37200c;

    /* renamed from: d */
    public final boolean f37201d;

    /* renamed from: e */
    public final boolean f37202e;

    /* renamed from: f */
    public final int f37203f;

    /* renamed from: g */
    public final CharSequence f37204g;

    /* renamed from: h */
    public final PendingIntent f37205h;

    public C8897i(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8897i(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, AbstractC8910v[] abstractC8910vArr, AbstractC8910v[] abstractC8910vArr2, boolean z8, boolean z9) {
        int i8;
        this.f37202e = true;
        this.f37199b = iconCompat;
        if (iconCompat != null) {
            int i9 = iconCompat.f24573a;
            if (i9 == -1 && (i8 = Build.VERSION.SDK_INT) >= 23) {
                Object obj = iconCompat.f24574b;
                if (i8 >= 28) {
                    i9 = AbstractC8902n.m14844k(obj);
                } else {
                    try {
                        i9 = ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
                    } catch (IllegalAccessException e3) {
                        Log.e("IconCompat", "Unable to get icon type " + obj, e3);
                        i9 = -1;
                        if (i9 == 2) {
                        }
                        this.f37204g = C8899k.m14789c(charSequence);
                        this.f37205h = pendingIntent;
                        this.f37198a = bundle == null ? new Bundle() : bundle;
                        this.f37200c = abstractC8910vArr;
                        this.f37201d = z8;
                        this.f37202e = z9;
                    } catch (NoSuchMethodException e8) {
                        Log.e("IconCompat", "Unable to get icon type " + obj, e8);
                        i9 = -1;
                        if (i9 == 2) {
                        }
                        this.f37204g = C8899k.m14789c(charSequence);
                        this.f37205h = pendingIntent;
                        this.f37198a = bundle == null ? new Bundle() : bundle;
                        this.f37200c = abstractC8910vArr;
                        this.f37201d = z8;
                        this.f37202e = z9;
                    } catch (InvocationTargetException e9) {
                        Log.e("IconCompat", "Unable to get icon type " + obj, e9);
                        i9 = -1;
                        if (i9 == 2) {
                        }
                        this.f37204g = C8899k.m14789c(charSequence);
                        this.f37205h = pendingIntent;
                        this.f37198a = bundle == null ? new Bundle() : bundle;
                        this.f37200c = abstractC8910vArr;
                        this.f37201d = z8;
                        this.f37202e = z9;
                    }
                }
            }
            if (i9 == 2) {
                this.f37203f = iconCompat.m10290c();
            }
        }
        this.f37204g = C8899k.m14789c(charSequence);
        this.f37205h = pendingIntent;
        this.f37198a = bundle == null ? new Bundle() : bundle;
        this.f37200c = abstractC8910vArr;
        this.f37201d = z8;
        this.f37202e = z9;
    }
}
