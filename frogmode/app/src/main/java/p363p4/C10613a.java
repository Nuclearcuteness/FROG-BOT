package p363p4;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import org.chromium.net.C10375b;
import p042E7.C0943p;
import p195W6.AbstractC5444k;
import p247c4.C6496e;
import p316k1.AbstractC8970b;
import p358p.C10463l;
import p412v4.AbstractC11539e;

/* renamed from: p4.a */
/* loaded from: classes.dex */
public final class C10613a {

    /* renamed from: a */
    public final Context f45281a;

    /* renamed from: b */
    public double f45282b;

    /* renamed from: c */
    public final boolean f45283c;

    /* renamed from: d */
    public final boolean f45284d;

    public C10613a(Context context) {
        this.f45281a = context;
        Bitmap.Config[] configArr = AbstractC11539e.f49124a;
        double d8 = 0.2d;
        try {
            Object m15001A = AbstractC8970b.m15001A(context, ActivityManager.class);
            AbstractC5444k.m9025e(m15001A);
            if (((ActivityManager) m15001A).isLowRamDevice()) {
                d8 = 0.15d;
            }
        } catch (Exception unused) {
        }
        this.f45282b = d8;
        this.f45283c = true;
        this.f45284d = true;
    }

    /* renamed from: a */
    public final C10617e m17133a() {
        C10375b c10375b;
        InterfaceC10621i interfaceC10621i;
        int i8;
        int i9;
        InterfaceC10622j c0943p = this.f45284d ? new C0943p(2) : new C10463l(2);
        if (this.f45283c) {
            double d8 = this.f45282b;
            if (d8 > 0.0d) {
                Context context = this.f45281a;
                Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                try {
                    Object m15001A = AbstractC8970b.m15001A(context, ActivityManager.class);
                    AbstractC5444k.m9025e(m15001A);
                    ActivityManager activityManager = (ActivityManager) m15001A;
                    i9 = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                } catch (Exception unused) {
                    i9 = 256;
                }
                double d9 = 1024;
                i8 = (int) (d8 * i9 * d9 * d9);
            } else {
                i8 = 0;
            }
            if (i8 > 0) {
                interfaceC10621i = new C6496e(i8, c0943p);
                return new C10617e(interfaceC10621i, c0943p);
            }
            c10375b = new C10375b(4, c0943p);
        } else {
            c10375b = new C10375b(4, c0943p);
        }
        interfaceC10621i = c10375b;
        return new C10617e(interfaceC10621i, c0943p);
    }
}
