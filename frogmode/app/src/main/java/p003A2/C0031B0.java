package p003A2;

import p172U1.C4708q0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;

/* renamed from: A2.B0 */
/* loaded from: classes3.dex */
public final class C0031B0 {

    /* renamed from: d */
    public static final C0031B0 f56d = new C0031B0(new C4708q0[0]);

    /* renamed from: e */
    public static final String f57e;

    /* renamed from: a */
    public final int f58a;

    /* renamed from: b */
    public final C8354n0 f59b;

    /* renamed from: c */
    public int f60c;

    static {
        String str = AbstractC5617G.f22445a;
        f57e = Integer.toString(0, 36);
    }

    public C0031B0(C4708q0... c4708q0Arr) {
        this.f59b = AbstractC8318Q.m13923q(c4708q0Arr);
        this.f58a = c4708q0Arr.length;
        int i8 = 0;
        while (true) {
            C8354n0 c8354n0 = this.f59b;
            if (i8 >= c8354n0.f35982p) {
                return;
            }
            int i9 = i8 + 1;
            for (int i10 = i9; i10 < c8354n0.f35982p; i10++) {
                if (((C4708q0) c8354n0.get(i8)).equals(c8354n0.get(i10))) {
                    AbstractC5622e.m9358e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i8 = i9;
        }
    }

    /* renamed from: a */
    public final C4708q0 m43a(int i8) {
        return (C4708q0) this.f59b.get(i8);
    }

    /* renamed from: b */
    public final int m44b(C4708q0 c4708q0) {
        int indexOf = this.f59b.indexOf(c4708q0);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0031B0.class != obj.getClass()) {
            return false;
        }
        C0031B0 c0031b0 = (C0031B0) obj;
        if (this.f58a != c0031b0.f58a) {
            return false;
        }
        C8354n0 c8354n0 = this.f59b;
        c8354n0.getClass();
        return AbstractC8367u.m13983l(c8354n0, c0031b0.f59b);
    }

    public final int hashCode() {
        if (this.f60c == 0) {
            this.f60c = this.f59b.hashCode();
        }
        return this.f60c;
    }

    public final String toString() {
        return this.f59b.toString();
    }
}
