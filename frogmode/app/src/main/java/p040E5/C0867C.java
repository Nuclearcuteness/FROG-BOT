package p040E5;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.AbstractC6753u;
import java.util.HashMap;
import p083J5.C1934f;
import p083J5.C1951w;
import p118N5.InterfaceC3191k;
import p283g6.C7516d;

/* renamed from: E5.C */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0867C implements InterfaceC3191k {

    /* renamed from: m */
    public final /* synthetic */ int f3064m;

    /* renamed from: n */
    public final /* synthetic */ C0872H f3065n;

    /* renamed from: o */
    public final /* synthetic */ String f3066o;

    /* renamed from: p */
    public final /* synthetic */ String f3067p;

    public /* synthetic */ C0867C(C0872H c0872h, String str, String str2, int i8) {
        this.f3064m = i8;
        this.f3065n = c0872h;
        this.f3066o = str;
        this.f3067p = str2;
    }

    @Override // p118N5.InterfaceC3191k
    public final void accept(Object obj, Object obj2) {
        switch (this.f3064m) {
            case 0:
                C7516d c7516d = (C7516d) obj2;
                C0872H c0872h = this.f3065n;
                c0872h.m1957g();
                C1934f c1934f = (C1934f) ((C1951w) obj).m11621e();
                Parcel m9630k0 = c1934f.m9630k0();
                m9630k0.writeString(this.f3066o);
                m9630k0.writeString(this.f3067p);
                int i8 = AbstractC6753u.f27176a;
                m9630k0.writeInt(0);
                c1934f.m9628Q1(m9630k0, 14);
                synchronized (c0872h.f3091q) {
                    try {
                        if (c0872h.f3088n != null) {
                            c0872h.m1959i(2477);
                        }
                        c0872h.f3088n = c7516d;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                String str = this.f3066o;
                String str2 = this.f3067p;
                C1951w c1951w = (C1951w) obj;
                C7516d c7516d2 = (C7516d) obj2;
                C0872H c0872h2 = this.f3065n;
                HashMap hashMap = c0872h2.f3079A;
                long incrementAndGet = c0872h2.f3090p.incrementAndGet();
                c0872h2.m1957g();
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), c7516d2);
                    C1934f c1934f2 = (C1934f) c1951w.m11621e();
                    Parcel m9630k02 = c1934f2.m9630k0();
                    m9630k02.writeString(str);
                    m9630k02.writeString(str2);
                    m9630k02.writeLong(incrementAndGet);
                    c1934f2.m9628Q1(m9630k02, 9);
                    return;
                } catch (RemoteException e3) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    c7516d2.m13035a(e3);
                    return;
                }
        }
    }
}
