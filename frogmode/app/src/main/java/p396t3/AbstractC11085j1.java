package p396t3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.C6030c;
import android.util.SparseBooleanArray;
import p129P.AbstractC3489c;
import p172U1.C4662M;
import p172U1.C4676a0;
import p172U1.C4682d0;
import p172U1.C4707q;
import p172U1.InterfaceC4684e0;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p315k0.AbstractC8965a;

/* renamed from: t3.j1 */
/* loaded from: classes3.dex */
public abstract class AbstractC11085j1 {

    /* renamed from: a */
    public static final C6030c f47147a = new C6030c((Bundle) null);

    /* renamed from: a */
    public static Object m18286a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* renamed from: b */
    public static Object m18287b(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* renamed from: c */
    public static void m18288c(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    /* renamed from: d */
    public static void m18289d(Parcel parcel, C8354n0 c8354n0) {
        if (c8354n0 == null) {
            parcel.writeInt(-1);
            return;
        }
        int i8 = c8354n0.f35982p;
        parcel.writeInt(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            m18298m(parcel, (Parcelable) c8354n0.get(i9));
        }
    }

    /* renamed from: e */
    public static boolean m18290e(C11121v1 c11121v1, C11121v1 c11121v12) {
        C4682d0 c4682d0 = c11121v1.f47341a;
        int i8 = c4682d0.f18323b;
        C4682d0 c4682d02 = c11121v12.f47341a;
        return i8 == c4682d02.f18323b && c4682d0.f18326e == c4682d02.f18326e && c4682d0.f18329h == c4682d02.f18329h && c4682d0.f18330i == c4682d02.f18330i;
    }

    /* renamed from: f */
    public static int m18291f(long j8, long j9) {
        if (j8 == -9223372036854775807L || j9 == -9223372036854775807L) {
            return 0;
        }
        if (j9 == 0) {
            return 100;
        }
        return AbstractC5617G.m9298i(AbstractC5617G.m9283a0(j8, j9), 0, 100);
    }

    /* renamed from: g */
    public static void m18292g(InterfaceC11089l interfaceC11089l) {
        if (interfaceC11089l != null) {
            try {
                interfaceC11089l.mo18213a();
            } catch (RemoteException unused) {
            }
        }
    }

    /* renamed from: h */
    public static long m18293h(C11094m1 c11094m1, long j8, long j9, long j10) {
        boolean equals = c11094m1.f47207c.equals(C11121v1.f47330l);
        C11121v1 c11121v1 = c11094m1.f47207c;
        boolean z8 = equals || j9 < c11121v1.f47343c;
        if (c11094m1.f47226v) {
            if (z8 || j8 == -9223372036854775807L) {
                if (j10 == -9223372036854775807L) {
                    j10 = SystemClock.elapsedRealtime() - c11121v1.f47343c;
                }
                long j11 = c11121v1.f47341a.f18327f + ((long) (j10 * c11094m1.f47211g.f18258a));
                long j12 = c11121v1.f47344d;
                return j12 != -9223372036854775807L ? Math.min(j11, j12) : j11;
            }
        } else if (z8 || j8 == -9223372036854775807L) {
            return c11121v1.f47341a.f18327f;
        }
        return j8;
    }

    /* renamed from: i */
    public static boolean m18294i(IllegalStateException illegalStateException) {
        return AbstractC8965a.m14961A(illegalStateException);
    }

    /* renamed from: j */
    public static C4676a0 m18295j(C4676a0 c4676a0, C4676a0 c4676a02) {
        if (c4676a0 == null || c4676a02 == null) {
            return C4676a0.f18285b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int i8 = 0;
        while (true) {
            C4707q c4707q = c4676a0.f18287a;
            if (i8 >= c4707q.f18446a.size()) {
                AbstractC3489c.m6426F(!false);
                return new C4676a0(new C4707q(sparseBooleanArray));
            }
            if (c4676a02.m7755a(c4707q.m7799b(i8))) {
                int m7799b = c4707q.m7799b(i8);
                AbstractC3489c.m6426F(!false);
                sparseBooleanArray.append(m7799b, true);
            }
            i8++;
        }
    }

    /* renamed from: k */
    public static C11094m1 m18296k(C11094m1 c11094m1, C11094m1 c11094m12, C11088k1 c11088k1, C4676a0 c4676a0) {
        if (c11088k1.f47157a && c4676a0.m7755a(17)) {
            c11094m12 = c11094m12.m18311l(c11094m1.f47214j);
        }
        return (c11088k1.f47158b && c4676a0.m7755a(30)) ? c11094m12.m18301b(c11094m1.f47203D) : c11094m12;
    }

    /* renamed from: l */
    public static void m18297l(InterfaceC4684e0 interfaceC4684e0, C11117u0 c11117u0) {
        int i8 = c11117u0.f47318b;
        AbstractC8318Q abstractC8318Q = c11117u0.f47317a;
        if (i8 == -1) {
            if (interfaceC4684e0.mo5680Q0(20)) {
                interfaceC4684e0.mo5666J0(abstractC8318Q);
                return;
            } else {
                if (abstractC8318Q.isEmpty()) {
                    return;
                }
                interfaceC4684e0.mo5741v0((C4662M) abstractC8318Q.get(0));
                return;
            }
        }
        boolean mo5680Q0 = interfaceC4684e0.mo5680Q0(20);
        long j8 = c11117u0.f47319c;
        if (mo5680Q0) {
            interfaceC4684e0.mo5722m(abstractC8318Q, c11117u0.f47318b, j8);
        } else {
            if (abstractC8318Q.isEmpty()) {
                return;
            }
            interfaceC4684e0.mo5675O((C4662M) abstractC8318Q.get(0), j8);
        }
    }

    /* renamed from: m */
    public static void m18298m(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }
}
