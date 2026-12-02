package p396t3;

import android.media.VolumeProvider;
import android.os.Build;
import android.os.Handler;
import p138Q1.C3649d;
import p138Q1.C3650e;

/* renamed from: t3.I0 */
/* loaded from: classes3.dex */
public final class C11022I0 {

    /* renamed from: a */
    public final int f46854a;

    /* renamed from: b */
    public final int f46855b;

    /* renamed from: c */
    public final String f46856c;

    /* renamed from: d */
    public int f46857d;

    /* renamed from: e */
    public VolumeProvider f46858e;

    /* renamed from: f */
    public final /* synthetic */ Handler f46859f;

    /* renamed from: g */
    public final /* synthetic */ C11100o1 f46860g;

    public C11022I0(int i8, int i9, int i10, String str, Handler handler, C11100o1 c11100o1) {
        this.f46859f = handler;
        this.f46860g = c11100o1;
        this.f46854a = i8;
        this.f46855b = i9;
        this.f46857d = i10;
        this.f46856c = str;
    }

    /* renamed from: a */
    public final VolumeProvider m18017a() {
        C11022I0 c11022i0;
        if (this.f46858e != null) {
            c11022i0 = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            c11022i0 = this;
            c11022i0.f46858e = new C3649d(c11022i0, this.f46854a, this.f46855b, this.f46857d, this.f46856c, 1);
        } else {
            c11022i0 = this;
            c11022i0.f46858e = new C3650e(c11022i0, c11022i0.f46854a, c11022i0.f46855b, c11022i0.f46857d, 1);
        }
        return c11022i0.f46858e;
    }
}
