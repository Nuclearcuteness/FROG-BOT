package p359p0;

import android.os.Build;
import p070I0.C1660z;
import p385s0.C10849c;
import p385s0.C10853g;
import p385s0.C10855i;
import p385s0.C10857k;
import p385s0.InterfaceC10852f;
import p393t0.C10904c;

/* renamed from: p0.g */
/* loaded from: classes.dex */
public final class C10530g implements InterfaceC10501I {

    /* renamed from: d */
    public static boolean f44686d = true;

    /* renamed from: a */
    public final C1660z f44687a;

    /* renamed from: b */
    public final Object f44688b = new Object();

    /* renamed from: c */
    public C10904c f44689c;

    public C10530g(C1660z c1660z) {
        this.f44687a = c1660z;
    }

    @Override // p359p0.InterfaceC10501I
    /* renamed from: a */
    public final void mo16868a(C10849c c10849c) {
        synchronized (this.f44688b) {
            if (!c10849c.f46146r) {
                c10849c.f46146r = true;
                c10849c.m17472b();
            }
        }
    }

    @Override // p359p0.InterfaceC10501I
    /* renamed from: b */
    public final C10849c mo16869b() {
        InterfaceC10852f c10857k;
        C10849c c10849c;
        synchronized (this.f44688b) {
            try {
                C1660z c1660z = this.f44687a;
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 29) {
                    AbstractC10528f.m17024a(c1660z);
                }
                if (i8 >= 29) {
                    c10857k = new C10855i();
                } else if (!f44686d || i8 < 23) {
                    C1660z c1660z2 = this.f44687a;
                    C10904c c10904c = this.f44689c;
                    if (c10904c == null) {
                        C10904c c10904c2 = new C10904c(c1660z2.getContext());
                        c1660z2.addView(c10904c2, -1);
                        this.f44689c = c10904c2;
                        c10904c = c10904c2;
                    }
                    c10857k = new C10857k(c10904c);
                } else {
                    try {
                        c10857k = new C10853g(this.f44687a);
                    } catch (Throwable unused) {
                        f44686d = false;
                        C1660z c1660z3 = this.f44687a;
                        C10904c c10904c3 = this.f44689c;
                        if (c10904c3 == null) {
                            C10904c c10904c4 = new C10904c(c1660z3.getContext());
                            c1660z3.addView(c10904c4, -1);
                            this.f44689c = c10904c4;
                            c10904c3 = c10904c4;
                        }
                        c10857k = new C10857k(c10904c3);
                    }
                }
                c10849c = new C10849c(c10857k);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10849c;
    }
}
