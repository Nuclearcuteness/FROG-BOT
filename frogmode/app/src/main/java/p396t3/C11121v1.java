package p396t3;

import android.os.Bundle;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p172U1.C4682d0;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: t3.v1 */
/* loaded from: classes3.dex */
public final class C11121v1 {

    /* renamed from: k */
    public static final C4682d0 f47329k;

    /* renamed from: l */
    public static final C11121v1 f47330l;

    /* renamed from: m */
    public static final String f47331m;

    /* renamed from: n */
    public static final String f47332n;

    /* renamed from: o */
    public static final String f47333o;

    /* renamed from: p */
    public static final String f47334p;

    /* renamed from: q */
    public static final String f47335q;

    /* renamed from: r */
    public static final String f47336r;

    /* renamed from: s */
    public static final String f47337s;

    /* renamed from: t */
    public static final String f47338t;

    /* renamed from: u */
    public static final String f47339u;

    /* renamed from: v */
    public static final String f47340v;

    /* renamed from: a */
    public final C4682d0 f47341a;

    /* renamed from: b */
    public final boolean f47342b;

    /* renamed from: c */
    public final long f47343c;

    /* renamed from: d */
    public final long f47344d;

    /* renamed from: e */
    public final long f47345e;

    /* renamed from: f */
    public final int f47346f;

    /* renamed from: g */
    public final long f47347g;

    /* renamed from: h */
    public final long f47348h;

    /* renamed from: i */
    public final long f47349i;

    /* renamed from: j */
    public final long f47350j;

    static {
        C4682d0 c4682d0 = new C4682d0(null, 0, null, null, 0, 0L, 0L, -1, -1);
        f47329k = c4682d0;
        f47330l = new C11121v1(c4682d0, false, -9223372036854775807L, -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L);
        String str = AbstractC5617G.f22445a;
        f47331m = Integer.toString(0, 36);
        f47332n = Integer.toString(1, 36);
        f47333o = Integer.toString(2, 36);
        f47334p = Integer.toString(3, 36);
        f47335q = Integer.toString(4, 36);
        f47336r = Integer.toString(5, 36);
        f47337s = Integer.toString(6, 36);
        f47338t = Integer.toString(7, 36);
        f47339u = Integer.toString(8, 36);
        f47340v = Integer.toString(9, 36);
    }

    public C11121v1(C4682d0 c4682d0, boolean z8, long j8, long j9, long j10, int i8, long j11, long j12, long j13, long j14) {
        AbstractC3489c.m6489z(z8 == (c4682d0.f18329h != -1));
        this.f47341a = c4682d0;
        this.f47342b = z8;
        this.f47343c = j8;
        this.f47344d = j9;
        this.f47345e = j10;
        this.f47346f = i8;
        this.f47347g = j11;
        this.f47348h = j12;
        this.f47349i = j13;
        this.f47350j = j14;
    }

    /* renamed from: b */
    public static C11121v1 m18382b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f47331m);
        return new C11121v1(bundle2 == null ? f47329k : C4682d0.m7763c(bundle2), bundle.getBoolean(f47332n, false), bundle.getLong(f47333o, -9223372036854775807L), bundle.getLong(f47334p, -9223372036854775807L), bundle.getLong(f47335q, 0L), bundle.getInt(f47336r, 0), bundle.getLong(f47337s, 0L), bundle.getLong(f47338t, -9223372036854775807L), bundle.getLong(f47339u, -9223372036854775807L), bundle.getLong(f47340v, 0L));
    }

    /* renamed from: a */
    public final C11121v1 m18383a(boolean z8, boolean z9) {
        if (z8 && z9) {
            return this;
        }
        return new C11121v1(this.f47341a.m7765b(z8, z9), z8 && this.f47342b, this.f47343c, z8 ? this.f47344d : -9223372036854775807L, z8 ? this.f47345e : 0L, z8 ? this.f47346f : 0, z8 ? this.f47347g : 0L, z8 ? this.f47348h : -9223372036854775807L, z8 ? this.f47349i : -9223372036854775807L, z8 ? this.f47350j : 0L);
    }

    /* renamed from: c */
    public final Bundle m18384c(int i8) {
        Bundle bundle = new Bundle();
        C4682d0 c4682d0 = this.f47341a;
        if (i8 < 3 || !f47329k.m7764a(c4682d0)) {
            bundle.putBundle(f47331m, c4682d0.m7766d(i8));
        }
        boolean z8 = this.f47342b;
        if (z8) {
            bundle.putBoolean(f47332n, z8);
        }
        long j8 = this.f47343c;
        if (j8 != -9223372036854775807L) {
            bundle.putLong(f47333o, j8);
        }
        long j9 = this.f47344d;
        if (j9 != -9223372036854775807L) {
            bundle.putLong(f47334p, j9);
        }
        long j10 = this.f47345e;
        if (i8 < 3 || j10 != 0) {
            bundle.putLong(f47335q, j10);
        }
        int i9 = this.f47346f;
        if (i9 != 0) {
            bundle.putInt(f47336r, i9);
        }
        long j11 = this.f47347g;
        if (j11 != 0) {
            bundle.putLong(f47337s, j11);
        }
        long j12 = this.f47348h;
        if (j12 != -9223372036854775807L) {
            bundle.putLong(f47338t, j12);
        }
        long j13 = this.f47349i;
        if (j13 != -9223372036854775807L) {
            bundle.putLong(f47339u, j13);
        }
        long j14 = this.f47350j;
        if (i8 >= 3 && j14 == 0) {
            return bundle;
        }
        bundle.putLong(f47340v, j14);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11121v1.class == obj.getClass()) {
            C11121v1 c11121v1 = (C11121v1) obj;
            if (this.f47343c == c11121v1.f47343c && this.f47341a.equals(c11121v1.f47341a) && this.f47342b == c11121v1.f47342b && this.f47344d == c11121v1.f47344d && this.f47345e == c11121v1.f47345e && this.f47346f == c11121v1.f47346f && this.f47347g == c11121v1.f47347g && this.f47348h == c11121v1.f47348h && this.f47349i == c11121v1.f47349i && this.f47350j == c11121v1.f47350j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f47341a, Boolean.valueOf(this.f47342b));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        C4682d0 c4682d0 = this.f47341a;
        sb.append(c4682d0.f18323b);
        sb.append(", periodIndex=");
        sb.append(c4682d0.f18326e);
        sb.append(", positionMs=");
        sb.append(c4682d0.f18327f);
        sb.append(", contentPositionMs=");
        sb.append(c4682d0.f18328g);
        sb.append(", adGroupIndex=");
        sb.append(c4682d0.f18329h);
        sb.append(", adIndexInAdGroup=");
        sb.append(c4682d0.f18330i);
        sb.append("}, isPlayingAd=");
        sb.append(this.f47342b);
        sb.append(", eventTimeMs=");
        sb.append(this.f47343c);
        sb.append(", durationMs=");
        sb.append(this.f47344d);
        sb.append(", bufferedPositionMs=");
        sb.append(this.f47345e);
        sb.append(", bufferedPercentage=");
        sb.append(this.f47346f);
        sb.append(", totalBufferedDurationMs=");
        sb.append(this.f47347g);
        sb.append(", currentLiveOffsetMs=");
        sb.append(this.f47348h);
        sb.append(", contentDurationMs=");
        sb.append(this.f47349i);
        sb.append(", contentBufferedPositionMs=");
        return AbstractC4069E1.m7230p(this.f47350j, "}", sb);
    }
}
