package p192W3;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.internal.cast.BinderC6737q;
import com.google.android.gms.internal.cast.C6600H2;
import com.google.android.gms.internal.cast.C6644T;
import com.google.android.gms.internal.cast.C6684c2;
import com.google.android.gms.internal.cast.C6758v0;
import com.google.android.gms.internal.cast.C6762w0;
import com.google.android.gms.internal.cast.C6768x2;
import com.google.android.gms.internal.cast.InterfaceC6612K2;
import java.io.IOException;
import java.util.HashMap;
import p055G2.RunnableC1237v;
import p134P5.AbstractC3556s;
import p134P5.C3540c;
import p188W.AbstractC5147m;
import p307j1.InterfaceC8890b;
import p320k5.C9091K6;
import p335m2.C10127h;
import p347n5.C10295a;
import p347n5.C10296b;
import p347n5.EnumC10297c;
import p373q5.C10711h;
import p373q5.C10712i;
import p373q5.C10714k;
import p373q5.C10717n;
import p421w5.C11832a;
import p436y3.C12104p;

/* renamed from: W3.h */
/* loaded from: classes3.dex */
public final class RunnableC5244h implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f21118m;

    /* renamed from: n */
    public final int f21119n;

    /* renamed from: o */
    public final Object f21120o;

    /* renamed from: p */
    public final Object f21121p;

    public /* synthetic */ RunnableC5244h(Object obj, Object obj2, int i8, int i9) {
        this.f21118m = i9;
        this.f21120o = obj;
        this.f21121p = obj2;
        this.f21119n = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21118m) {
            case 0:
                ((C5245i) this.f21120o).m8739a((Intent) this.f21121p, this.f21119n);
                return;
            case 1:
                BinderC6737q binderC6737q = (BinderC6737q) this.f21120o;
                C12104p c12104p = (C12104p) this.f21121p;
                int i8 = this.f21119n;
                synchronized (binderC6737q.f27159i) {
                    binderC6737q.m12023R1(c12104p, i8);
                }
                return;
            case 2:
                C6644T c6644t = (C6644T) this.f21120o;
                c6644t.getClass();
                C6758v0 m12052n = C6762w0.m12052n((C6762w0) this.f21121p);
                m12052n.m11999c();
                C6762w0 c6762w0 = (C6762w0) m12052n.f27051n;
                String str = c6644t.f26888d;
                C6762w0.m12060v(c6762w0, str);
                m12052n.m11999c();
                C6762w0.m12061w((C6762w0) m12052n.f27051n, str);
                Long l8 = c6644t.f26889e;
                if (l8 != null) {
                    int longValue = (int) l8.longValue();
                    m12052n.m11999c();
                    C6762w0.m12062x((C6762w0) m12052n.f27051n, longValue);
                }
                C6762w0 c6762w02 = (C6762w0) m12052n.m11997a();
                int i9 = c6644t.f26892h;
                int i10 = i9 - 1;
                C10295a c10295a = null;
                if (i9 == 0) {
                    throw null;
                }
                int i11 = this.f21119n;
                if (i10 == 0) {
                    c10295a = new C10295a(Integer.valueOf(i11 - 1), c6762w02, EnumC10297c.f43958n);
                } else if (i10 == 1) {
                    c10295a = new C10295a(Integer.valueOf(i11 - 1), c6762w02, EnumC10297c.f43957m);
                }
                C6644T.f26883i.m3977b("analytics event: %s", c10295a);
                AbstractC3556s.m6544e(c10295a);
                C10127h c10127h = c6644t.f26891g;
                if (c10127h != null) {
                    C9091K6 c9091k6 = new C9091K6(6);
                    C10712i c10712i = (C10712i) c10127h.f43374n;
                    C10296b c10296b = (C10296b) c10127h.f43375o;
                    C10717n c10717n = (C10717n) c10127h.f43376p;
                    C10127h m17192a = C10712i.m17192a();
                    m17192a.m16226G(c10712i.f45627a);
                    m17192a.f43376p = c10295a.f43955c;
                    m17192a.f43375o = c10712i.f45628b;
                    C10712i m16238p = m17192a.m16238p();
                    C3540c c3540c = new C3540c();
                    c3540c.f12847q = new HashMap();
                    c3540c.f12844n = Long.valueOf(c10717n.f45640a.m5259D());
                    c3540c.f12846p = Long.valueOf(c10717n.f45641b.m5259D());
                    c3540c.f12845o = "CAST_SENDER_SDK";
                    C6762w0 c6762w03 = c10295a.f43954b;
                    try {
                        int m12009i = c6762w03.m12009i();
                        byte[] bArr = new byte[m12009i];
                        C6684c2 c6684c2 = new C6684c2(m12009i, bArr);
                        InterfaceC6612K2 m11818a = C6600H2.f26816c.m11818a(C6762w0.class);
                        C6768x2 c6768x2 = c6684c2.f26972b;
                        if (c6768x2 == null) {
                            c6768x2 = new C6768x2(c6684c2);
                        }
                        m11818a.mo11758c(c6762w03, c6768x2);
                        if (m12009i - c6684c2.f26975e != 0) {
                            throw new IllegalStateException("Did not write as much data as expected.");
                        }
                        c3540c.f12843m = new C10714k(c10296b, bArr);
                        c3540c.f12848r = c10295a.f43953a;
                        C10711h m6524d = c3540c.m6524d();
                        C11832a c11832a = (C11832a) c10717n.f45642c;
                        c11832a.getClass();
                        c11832a.f50106b.execute(new RunnableC1237v(c11832a, m16238p, c9091k6, m6524d));
                        return;
                    } catch (IOException e3) {
                        throw new RuntimeException(AbstractC5147m.m8443n("Serializing ", C6762w0.class.getName(), " to a byte array threw an IOException (should never happen)."), e3);
                    }
                }
                return;
            case 3:
                String[] strArr = (String[]) this.f21120o;
                int[] iArr = new int[strArr.length];
                Activity activity = (Activity) this.f21121p;
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = strArr.length;
                for (int i12 = 0; i12 < length; i12++) {
                    iArr[i12] = packageManager.checkPermission(strArr[i12], packageName);
                }
                ((InterfaceC8890b) activity).onRequestPermissionsResult(this.f21119n, strArr, iArr);
                return;
            default:
                ((TextView) this.f21120o).setTypeface((Typeface) this.f21121p, this.f21119n);
                return;
        }
    }
}
