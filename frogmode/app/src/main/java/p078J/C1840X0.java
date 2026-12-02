package p078J;

import p137Q0.C3625f;
import p189W0.C5176B;
import p195W6.AbstractC5444k;
import p403u3.C11272S;

/* renamed from: J.X0 */
/* loaded from: classes3.dex */
public final class C1840X0 {

    /* renamed from: a */
    public C11272S f6581a;

    /* renamed from: b */
    public C11272S f6582b;

    /* renamed from: c */
    public int f6583c;

    /* renamed from: d */
    public Long f6584d;

    /* renamed from: e */
    public boolean f6585e;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[LOOP:0: B:23:0x0060->B:28:0x0070, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075 A[EDGE_INSN: B:29:0x0075->B:30:0x0075 BREAK  A[LOOP:0: B:23:0x0060->B:28:0x0070], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3893a(C5176B c5176b) {
        C11272S c11272s;
        this.f6585e = false;
        C11272S c11272s2 = this.f6581a;
        if (c5176b.equals(c11272s2 != null ? (C5176B) c11272s2.f47927o : null)) {
            return;
        }
        C3625f c3625f = c5176b.f20867a;
        String str = c3625f.f13147m;
        C11272S c11272s3 = this.f6581a;
        if (AbstractC5444k.m9023c(str, c11272s3 != null ? ((C5176B) c11272s3.f47927o).f20867a.f13147m : null)) {
            C11272S c11272s4 = this.f6581a;
            if (c11272s4 == null) {
                return;
            }
            c11272s4.f47927o = c5176b;
            return;
        }
        this.f6581a = new C11272S(this.f6581a, 9, c5176b);
        this.f6582b = null;
        int length = c3625f.f13147m.length() + this.f6583c;
        this.f6583c = length;
        if (length > 100000) {
            C11272S c11272s5 = this.f6581a;
            if ((c11272s5 != null ? (C11272S) c11272s5.f47926n : null) == null) {
                return;
            }
            while (true) {
                if (c11272s5 != null) {
                    C11272S c11272s6 = (C11272S) c11272s5.f47926n;
                    if (c11272s6 != null) {
                        c11272s = (C11272S) c11272s6.f47926n;
                        if (c11272s != null) {
                            break;
                        } else {
                            c11272s5 = (C11272S) c11272s5.f47926n;
                        }
                    }
                }
                c11272s = null;
                if (c11272s != null) {
                }
            }
            if (c11272s5 == null) {
                return;
            }
            c11272s5.f47926n = null;
        }
    }
}
