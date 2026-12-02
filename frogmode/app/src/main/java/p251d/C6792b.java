package p251d;

import android.window.BackEvent;
import p188W.AbstractC5147m;

/* renamed from: d.b */
/* loaded from: classes3.dex */
public final class C6792b {

    /* renamed from: a */
    public final float f27233a;

    /* renamed from: b */
    public final float f27234b;

    /* renamed from: c */
    public final float f27235c;

    /* renamed from: d */
    public final int f27236d;

    public C6792b(BackEvent backEvent) {
        C6791a c6791a = C6791a.f27232a;
        float m12119d = c6791a.m12119d(backEvent);
        float m12120e = c6791a.m12120e(backEvent);
        float m12117b = c6791a.m12117b(backEvent);
        int m12118c = c6791a.m12118c(backEvent);
        this.f27233a = m12119d;
        this.f27234b = m12120e;
        this.f27235c = m12117b;
        this.f27236d = m12118c;
    }

    /* renamed from: a */
    public final float m12121a() {
        return this.f27235c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f27233a);
        sb.append(", touchY=");
        sb.append(this.f27234b);
        sb.append(", progress=");
        sb.append(this.f27235c);
        sb.append(", swipeEdge=");
        return AbstractC5147m.m8446q(sb, this.f27236d, '}');
    }
}
