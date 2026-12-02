package p307j1;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.frogmode.skeleton.R;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import p070I0.AbstractC1588b;
import p246c3.C6483m;

/* renamed from: j1.k */
/* loaded from: classes3.dex */
public final class C8899k {

    /* renamed from: A */
    public boolean f37208A;

    /* renamed from: B */
    public final ArrayList f37209B;

    /* renamed from: a */
    public final Context f37210a;

    /* renamed from: e */
    public CharSequence f37214e;

    /* renamed from: f */
    public CharSequence f37215f;

    /* renamed from: g */
    public PendingIntent f37216g;

    /* renamed from: h */
    public IconCompat f37217h;

    /* renamed from: i */
    public int f37218i;

    /* renamed from: j */
    public int f37219j;

    /* renamed from: l */
    public boolean f37221l;

    /* renamed from: m */
    public AbstractC1588b f37222m;

    /* renamed from: n */
    public int f37223n;

    /* renamed from: o */
    public int f37224o;

    /* renamed from: p */
    public boolean f37225p;

    /* renamed from: q */
    public String f37226q;

    /* renamed from: r */
    public boolean f37227r;

    /* renamed from: t */
    public String f37229t;

    /* renamed from: u */
    public Bundle f37230u;

    /* renamed from: w */
    public String f37232w;

    /* renamed from: y */
    public final boolean f37234y;

    /* renamed from: z */
    public final Notification f37235z;

    /* renamed from: b */
    public final ArrayList f37211b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f37212c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f37213d = new ArrayList();

    /* renamed from: k */
    public boolean f37220k = true;

    /* renamed from: s */
    public boolean f37228s = false;

    /* renamed from: v */
    public int f37231v = 0;

    /* renamed from: x */
    public int f37233x = 0;

    public C8899k(Context context, String str) {
        Notification notification = new Notification();
        this.f37235z = notification;
        this.f37210a = context;
        this.f37232w = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f37219j = 0;
        this.f37209B = new ArrayList();
        this.f37234y = true;
    }

    /* renamed from: c */
    public static CharSequence m14789c(CharSequence charSequence) {
        return charSequence == null ? charSequence : charSequence.length() > 5120 ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* renamed from: a */
    public final void m14790a(int i8, String str, PendingIntent pendingIntent) {
        this.f37211b.add(new C8897i(i8 != 0 ? IconCompat.m10289b(null, "", i8) : null, str, pendingIntent));
    }

    /* renamed from: b */
    public final Notification m14791b() {
        Notification build;
        Bundle bundle;
        C6483m c6483m = new C6483m(this);
        C8899k c8899k = (C8899k) c6483m.f26161p;
        AbstractC1588b abstractC1588b = c8899k.f37222m;
        if (abstractC1588b != null) {
            abstractC1588b.mo3511c(c6483m);
        }
        int i8 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) c6483m.f26160o;
        if (i8 >= 26) {
            build = builder.build();
        } else {
            int i9 = c6483m.f26159n;
            if (i8 >= 24) {
                build = builder.build();
                if (i9 != 0) {
                    if (build.getGroup() != null && (build.flags & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 && i9 == 2) {
                        C6483m.m11237e(build);
                    }
                    if (build.getGroup() != null && (build.flags & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0 && i9 == 1) {
                        C6483m.m11237e(build);
                    }
                }
            } else {
                builder.setExtras((Bundle) c6483m.f26162q);
                build = builder.build();
                if (i9 != 0) {
                    if (build.getGroup() != null && (build.flags & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 && i9 == 2) {
                        C6483m.m11237e(build);
                    }
                    if (build.getGroup() != null && (build.flags & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0 && i9 == 1) {
                        C6483m.m11237e(build);
                    }
                }
            }
        }
        if (abstractC1588b != null) {
            c8899k.f37222m.getClass();
        }
        if (abstractC1588b != null && (bundle = build.extras) != null) {
            CharSequence charSequence = (CharSequence) abstractC1588b.f5601b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String mo3516h = abstractC1588b.mo3516h();
            if (mo3516h != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", mo3516h);
            }
        }
        return build;
    }

    /* renamed from: d */
    public final void m14792d() {
        m14797i(16, true);
    }

    /* renamed from: e */
    public final void m14793e() {
        this.f37229t = "event";
    }

    /* renamed from: f */
    public final void m14794f(PendingIntent pendingIntent) {
        this.f37216g = pendingIntent;
    }

    /* renamed from: g */
    public final void m14795g(CharSequence charSequence) {
        this.f37215f = m14789c(charSequence);
    }

    /* renamed from: h */
    public final void m14796h(String str) {
        this.f37214e = m14789c(str);
    }

    /* renamed from: i */
    public final void m14797i(int i8, boolean z8) {
        Notification notification = this.f37235z;
        if (z8) {
            notification.flags = i8 | notification.flags;
        } else {
            notification.flags = (~i8) & notification.flags;
        }
    }

    /* renamed from: j */
    public final void m14798j() {
        this.f37226q = "anilist_account_notifications";
    }

    /* renamed from: k */
    public final void m14799k() {
        this.f37227r = true;
    }

    /* renamed from: l */
    public final void m14800l(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f37210a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f24572k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f24574b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f37217h = iconCompat;
    }

    /* renamed from: m */
    public final void m14801m(int i8) {
        this.f37218i = i8;
    }

    /* renamed from: n */
    public final void m14802n() {
        m14797i(8, true);
    }

    /* renamed from: o */
    public final void m14803o(int i8) {
        this.f37219j = i8;
    }

    /* renamed from: p */
    public final void m14804p() {
        this.f37220k = true;
    }

    /* renamed from: q */
    public final void m14805q() {
        this.f37208A = true;
    }

    /* renamed from: r */
    public final void m14806r() {
        this.f37235z.icon = R.drawable.ic_notification;
    }

    /* renamed from: s */
    public final void m14807s(AbstractC1588b abstractC1588b) {
        if (this.f37222m != abstractC1588b) {
            this.f37222m = abstractC1588b;
            if (abstractC1588b == null || ((C8899k) abstractC1588b.f5600a) == this) {
                return;
            }
            abstractC1588b.f5600a = this;
            m14807s(abstractC1588b);
        }
    }
}
