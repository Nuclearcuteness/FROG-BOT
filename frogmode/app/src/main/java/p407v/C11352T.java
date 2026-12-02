package p407v;

import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p241b7.C6434f;
import p384s.C10844x;

/* renamed from: v.T */
/* loaded from: classes.dex */
public final class C11352T extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f48153n;

    /* renamed from: o */
    public final /* synthetic */ C11362b0 f48154o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11352T(C11362b0 c11362b0, int i8) {
        super(1);
        this.f48153n = i8;
        this.f48154o = c11362b0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f48153n) {
            case 0:
                long longValue = ((Number) obj).longValue();
                C11362b0 c11362b0 = this.f48154o;
                long j8 = longValue - c11362b0.f48212l;
                c11362b0.f48212l = longValue;
                long m9571N = AbstractC5779a.m9571N(j8 / c11362b0.f48216p);
                C10844x c10844x = c11362b0.f48213m;
                int i8 = c10844x.f46111b;
                int i9 = 0;
                if (i8 != 0) {
                    Object[] objArr = c10844x.f46110a;
                    for (int i10 = 0; i10 < i8; i10++) {
                        C11351S c11351s = (C11351S) objArr[i10];
                        C11362b0.m18555j(c11362b0, c11351s, m9571N);
                        c11351s.f48147c = true;
                    }
                    C11400u0 c11400u0 = c11362b0.f48205e;
                    if (c11400u0 != null) {
                        c11400u0.m18640p();
                    }
                    int i11 = c10844x.f46111b;
                    Object[] objArr2 = c10844x.f46110a;
                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, i11);
                    int i12 = m6345m0.f25935m;
                    int i13 = m6345m0.f25936n;
                    if (i12 <= i13) {
                        while (true) {
                            objArr2[i12 - i9] = objArr2[i12];
                            if (((C11351S) objArr2[i12]).f48147c) {
                                i9++;
                            }
                            if (i12 != i13) {
                                i12++;
                            }
                        }
                    }
                    AbstractC1145n.m2273g0(objArr2, null, i11 - i9, i11);
                    c10844x.f46111b -= i9;
                }
                C11351S c11351s2 = c11362b0.f48214n;
                if (c11351s2 != null) {
                    c11351s2.f48151g = c11362b0.f48206f;
                    C11362b0.m18555j(c11362b0, c11351s2, m9571N);
                    c11362b0.m18563r(c11351s2.f48148d);
                    if (c11351s2.f48148d == 1.0f) {
                        c11362b0.f48214n = null;
                    }
                    c11362b0.m18562q();
                }
                break;
            default:
                this.f48154o.f48212l = ((Number) obj).longValue();
                break;
        }
        return C0900B.f3255a;
    }
}
