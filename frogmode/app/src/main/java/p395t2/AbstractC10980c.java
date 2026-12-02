package p395t2;

import android.content.ContentProviderClient;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.concurrent.ExecutorService;
import p055G2.AbstractC1226k;
import p093K6.InterfaceC2721h;
import p109M4.C3057n0;
import p172U1.C4662M;
import p188W.C5130d0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p247c4.C6502k;
import p266e7.AbstractC7049p;
import p271f3.AbstractC7166j;
import p301i6.C8316O;
import p301i6.C8354n0;
import p335m2.InterfaceC10136q;
import p339m6.C10161A;
import p339m6.InterfaceFutureC10167G;
import p359p0.C10548x;
import p407v.C11331E;
import p407v.InterfaceC11327C;
import p432y.C11948F;
import p432y.C11949F0;
import p432y.C11951G0;
import p441z.C12286i;
import p445z3.AbstractC12403y;

/* renamed from: t2.c */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC10980c implements InterfaceC10136q {
    /* renamed from: a */
    public static float m17920a(C11331E c11331e, float f8, float f9, float f10) {
        return c11331e.mo18543c(c11331e.mo18544d(f8, f9, f10), f8, f9, f10);
    }

    /* renamed from: b */
    public static InterfaceFutureC10167G m17921b(C8354n0 c8354n0) {
        C8316O listIterator = c8354n0.listIterator(0);
        while (listIterator.hasNext()) {
            if (((C4662M) listIterator.next()).f18121b == null) {
                UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
                C10161A c10161a = new C10161A();
                c10161a.m16291o(unsupportedOperationException);
                return c10161a;
            }
        }
        return AbstractC6577C.m11693F(c8354n0);
    }

    /* renamed from: c */
    public static Object m17922c(C12286i c12286i, C11949F0 c11949f0, float f8, C11951G0 c11951g0) {
        return c12286i.m19500d(c11949f0, f8, C11948F.f50477q, c11951g0);
    }

    /* renamed from: d */
    public static void m17923d(C5155q c5155q) {
        c5155q.m8506Y(1257603829);
        c5155q.m8536q(false);
    }

    /* renamed from: e */
    public static C6502k m17924e(InterfaceC11327C interfaceC11327C) {
        return new C6502k(interfaceC11327C);
    }

    /* renamed from: h */
    public static /* synthetic */ int m17926h() {
        long doubleToLongBits = Double.doubleToLongBits(10.0d);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    /* renamed from: i */
    public static /* synthetic */ int m17927i(double d8) {
        long doubleToLongBits = Double.doubleToLongBits(d8);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    /* renamed from: j */
    public static int m17928j(float f8, int i8, int i9) {
        return (Float.floatToIntBits(f8) + i8) * i9;
    }

    /* renamed from: k */
    public static int m17929k(int i8, long j8, int i9) {
        return (AbstractC7166j.m12518l(j8) + i8) * i9;
    }

    /* renamed from: l */
    public static /* synthetic */ int m17930l(boolean z8) {
        return z8 ? 1231 : 1237;
    }

    /* renamed from: m */
    public static ClassCastException m17931m(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    /* renamed from: n */
    public static String m17932n(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, str2);
        return AbstractC7049p.m12333E1(str3).toString();
    }

    /* renamed from: o */
    public static String m17933o(StringBuilder sb, float f8, char c6) {
        sb.append(f8);
        sb.append(c6);
        return sb.toString();
    }

    /* renamed from: p */
    public static void m17934p(long j8, String str, StringBuilder sb) {
        sb.append((Object) C10548x.m17068j(j8));
        sb.append(str);
    }

    /* renamed from: q */
    public static /* synthetic */ void m17935q(InterfaceC2721h interfaceC2721h) {
        if (interfaceC2721h != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: r */
    public static void m17936r(C5130d0 c5130d0, int i8) {
        c5130d0.m8390g(c5130d0.m8389f() + i8);
    }

    /* renamed from: s */
    public static /* synthetic */ void m17937s(Object obj) {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof ExecutorService) {
            AbstractC1226k.m2567l((ExecutorService) obj);
            return;
        }
        if (obj instanceof TypedArray) {
            ((TypedArray) obj).recycle();
            return;
        }
        if (obj instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) obj).release();
            return;
        }
        if (obj instanceof MediaDrm) {
            ((MediaDrm) obj).release();
        } else if (obj instanceof DrmManagerClient) {
            ((DrmManagerClient) obj).release();
        } else {
            if (!(obj instanceof ContentProviderClient)) {
                throw new IllegalArgumentException();
            }
            ((ContentProviderClient) obj).release();
        }
    }

    /* renamed from: t */
    public static void m17938t(String str, String str2, C3057n0 c3057n0) {
        c3057n0.m5415e(str + str2);
    }

    /* renamed from: u */
    public static boolean m17939u(int i8, int i9, C5155q c5155q, boolean z8) {
        c5155q.m8536q(z8);
        c5155q.m8506Y(i8);
        return c5155q.m8516e(i9);
    }

    /* renamed from: v */
    public static /* synthetic */ boolean m17940v(AbstractC12403y abstractC12403y) {
        return abstractC12403y != null;
    }

    /* renamed from: w */
    public static /* synthetic */ String m17941w(int i8) {
        return i8 != 1 ? i8 != 2 ? "null" : "Finished" : "BoundReached";
    }
}
