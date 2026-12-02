package p344n2;

import java.util.ArrayList;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p194W5.C5429g;
import p241b7.AbstractC6437i;

/* renamed from: n2.c */
/* loaded from: classes3.dex */
public final class C10273c {

    /* renamed from: c */
    public static final int[] f43762c = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: a */
    public C5429g f43763a;

    /* renamed from: b */
    public boolean f43764b;

    /* renamed from: a */
    public static void m16382a(int i8, ArrayList arrayList) {
        if (AbstractC6437i.m11018H(i8, 0, 7, f43762c) == -1 || arrayList.contains(Integer.valueOf(i8))) {
            return;
        }
        arrayList.add(Integer.valueOf(i8));
    }

    /* renamed from: b */
    public final C4711s m16383b(C4711s c4711s) {
        if (!this.f43764b || !this.f43763a.mo8988j(c4711s)) {
            return c4711s;
        }
        C4709r m7810a = c4711s.m7810a();
        m7810a.f18480m = AbstractC4668T.m7742q("application/x-media3-cues");
        m7810a.f18464K = this.f43763a.mo8996v(c4711s);
        StringBuilder sb = new StringBuilder();
        sb.append(c4711s.f18564n);
        String str = c4711s.f18561k;
        sb.append(str != null ? " ".concat(str) : "");
        m7810a.f18477j = sb.toString();
        m7810a.f18485r = Long.MAX_VALUE;
        return new C4711s(m7810a);
    }
}
