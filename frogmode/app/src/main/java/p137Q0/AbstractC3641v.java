package p137Q0;

import p129P.AbstractC3488b;
import p235b1.C6305g;
import p235b1.C6313o;
import p235b1.C6314p;
import p244c1.C6460o;
import p244c1.C6461p;

/* renamed from: Q0.v */
/* loaded from: classes.dex */
public abstract class AbstractC3641v {

    /* renamed from: a */
    public static final long f13204a;

    /* renamed from: b */
    public static final /* synthetic */ int f13205b = 0;

    static {
        C6461p[] c6461pArr = C6460o.f26003b;
        f13204a = C6460o.f26004c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0022, code lost:
    
        if (p244c1.C6460o.m11151a(r10, r12.f13197c) != false) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C3640u m6771a(C3640u c3640u, int i8, int i9, long j8, C6313o c6313o, C3642w c3642w, C6305g c6305g, int i10, int i11, C6314p c6314p) {
        long j9;
        C6313o c6313o2 = c6313o;
        C3642w c3642w2 = c3642w;
        C6305g c6305g2 = c6305g;
        int i12 = i10;
        int i13 = i11;
        if (i8 == Integer.MIN_VALUE || i8 == c3640u.f13195a) {
            if (AbstractC3488b.m6375P(j8)) {
                j9 = j8;
            } else {
                j9 = j8;
            }
            if ((c6313o2 == null || c6313o2.equals(c3640u.f13198d)) && ((i9 == Integer.MIN_VALUE || i9 == c3640u.f13196b) && ((c3642w2 == null || c3642w2.equals(c3640u.f13199e)) && ((c6305g2 == null || c6305g2.equals(c3640u.f13200f)) && ((i12 == 0 || i12 == c3640u.f13201g) && ((i13 == Integer.MIN_VALUE || i13 == c3640u.f13202h) && (c6314p == null || c6314p.equals(c3640u.f13203i)))))))) {
                return c3640u;
            }
        } else {
            j9 = j8;
        }
        long j10 = AbstractC3488b.m6375P(j9) ? c3640u.f13197c : j9;
        if (c6313o2 == null) {
            c6313o2 = c3640u.f13198d;
        }
        if (i8 == Integer.MIN_VALUE) {
            i8 = c3640u.f13195a;
        }
        int i14 = i9 == Integer.MIN_VALUE ? c3640u.f13196b : i9;
        C3642w c3642w3 = c3640u.f13199e;
        if (c3642w3 != null && c3642w2 == null) {
            c3642w2 = c3642w3;
        }
        if (c6305g2 == null) {
            c6305g2 = c3640u.f13200f;
        }
        if (i12 == 0) {
            i12 = c3640u.f13201g;
        }
        if (i13 == Integer.MIN_VALUE) {
            i13 = c3640u.f13202h;
        }
        return new C3640u(i8, i14, j10, c6313o2, c3642w2, c6305g2, i12, i13, c6314p == null ? c3640u.f13203i : c6314p);
    }
}
