package p396t3;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import p129P.AbstractC3489c;
import p172U1.BinderC4685f;
import p172U1.C4662M;
import p172U1.C4676a0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: t3.e1 */
/* loaded from: classes3.dex */
public final class C11070e1 implements InterfaceC11111s0 {

    /* renamed from: m */
    public final InterfaceC11089l f47070m;

    /* renamed from: n */
    public final int f47071n;

    public C11070e1(InterfaceC11089l interfaceC11089l, int i8) {
        this.f47070m = interfaceC11089l;
        this.f47071n = i8;
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: a */
    public final void mo15107a() {
        AbstractC11085j1.m18292g(this.f47070m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
    
        if (r3 != 4) goto L28;
     */
    @Override // p396t3.InterfaceC11111s0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo15108b(int i8, C11110s c11110s) {
        Bundle bundle = new Bundle();
        bundle.putInt(C11110s.f47285g, c11110s.f47291a);
        bundle.putLong(C11110s.f47286h, c11110s.f47292b);
        C11078h0 c11078h0 = c11110s.f47295e;
        if (c11078h0 != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle(C11078h0.f47092e, c11078h0.f47096a);
            bundle2.putBoolean(C11078h0.f47093f, c11078h0.f47097b);
            bundle2.putBoolean(C11078h0.f47094g, c11078h0.f47098c);
            bundle2.putBoolean(C11078h0.f47095h, c11078h0.f47099d);
            bundle.putBundle(C11110s.f47287i, bundle2);
        }
        C11118u1 c11118u1 = c11110s.f47296f;
        if (c11118u1 != null) {
            bundle.putBundle(C11110s.f47290l, c11118u1.m18372b());
        }
        String str = C11110s.f47289k;
        int i9 = c11110s.f47294d;
        bundle.putInt(str, i9);
        Object obj = c11110s.f47293c;
        if (obj != null) {
            if (i9 != 1) {
                String str2 = C11110s.f47288j;
                if (i9 == 2) {
                    bundle.putBundle(str2, ((C4662M) obj).m7715c(false));
                } else if (i9 == 3) {
                    AbstractC8318Q abstractC8318Q = (AbstractC8318Q) obj;
                    C8316O c8316o = AbstractC8318Q.f35904n;
                    AbstractC8367u.m13979g(4, "initialCapacity");
                    Object[] objArr = new Object[4];
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < abstractC8318Q.size()) {
                        Bundle m7715c = ((C4662M) abstractC8318Q.get(i10)).m7715c(false);
                        int i12 = i11 + 1;
                        int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                        if (m13903g > objArr.length) {
                            objArr = Arrays.copyOf(objArr, m13903g);
                        }
                        objArr[i11] = m7715c;
                        i10++;
                        i11 = i12;
                    }
                    bundle.putBinder(str2, new BinderC4685f(AbstractC8318Q.m13920n(i11, objArr)));
                }
            }
            throw new IllegalStateException();
        }
        this.f47070m.mo18205B(i8, bundle);
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: c */
    public final void mo15109c(int i8, C11094m1 c11094m1, C4676a0 c4676a0, boolean z8, boolean z9) {
        Bundle m18318t;
        int i9 = this.f47071n;
        AbstractC3489c.m6426F(i9 != 0);
        boolean z10 = z8 || !c4676a0.m7755a(17);
        boolean z11 = z9 || !c4676a0.m7755a(30);
        InterfaceC11089l interfaceC11089l = this.f47070m;
        if (i9 < 2) {
            interfaceC11089l.mo18219w0(c11094m1.m18316q(c4676a0, z8, true).m18318t(i9), i8, z10);
            return;
        }
        C11094m1 m18316q = c11094m1.m18316q(c4676a0, z8, z9);
        if (interfaceC11089l instanceof BinderC11075g0) {
            m18318t = new Bundle();
            m18318t.putBinder(C11094m1.f47199l0, new BinderC11091l1(m18316q));
        } else {
            m18318t = m18316q.m18318t(i9);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(C11088k1.f47155d, z10);
        bundle.putBoolean(C11088k1.f47156e, z11);
        interfaceC11089l.mo18208G1(i8, m18318t, bundle);
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: e */
    public final void mo15110e(int i8, List list) {
        int i9 = 0;
        int i10 = this.f47071n;
        InterfaceC11089l interfaceC11089l = this.f47070m;
        if (i10 >= 7) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i11 = 0;
            while (i9 < list.size()) {
                Bundle m18192g = ((C11059b) list.get(i9)).m18192g();
                int i12 = i11 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i11] = m18192g;
                i9++;
                i11 = i12;
            }
            interfaceC11089l.mo18211L1(i8, AbstractC8318Q.m13920n(i11, objArr));
            return;
        }
        C8354n0 m18189e = C11059b.m18189e(list, true, true);
        C8316O c8316o2 = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i13 = 0;
        while (i9 < m18189e.size()) {
            Bundle m18192g2 = ((C11059b) m18189e.get(i9)).m18192g();
            int i14 = i13 + 1;
            int m13903g2 = AbstractC8312K.m13903g(objArr2.length, i14);
            if (m13903g2 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, m13903g2);
            }
            objArr2[i13] = m18192g2;
            i9++;
            i13 = i14;
        }
        interfaceC11089l.mo18218u(i8, AbstractC8318Q.m13920n(i13, objArr2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != C11070e1.class) {
            return false;
        }
        return Objects.equals(this.f47070m.asBinder(), ((C11070e1) obj).f47070m.asBinder());
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: f */
    public final void mo15111f(int i8, PendingIntent pendingIntent) {
        this.f47070m.mo18214f(i8, pendingIntent);
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: g */
    public final void mo15112g(int i8, C11112s1 c11112s1) {
        Bundle bundle = Bundle.EMPTY;
        this.f47070m.mo18207D1(i8, c11112s1.m18368b(), bundle);
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: h */
    public final void mo15113h(int i8, C11124w1 c11124w1) {
        this.f47070m.mo18209J1(i8, c11124w1.m18393b());
    }

    public final int hashCode() {
        return Objects.hash(this.f47070m.asBinder());
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: i */
    public final void mo15114i(int i8, C4676a0 c4676a0) {
        this.f47070m.mo18217t1(i8, c4676a0.m7756c());
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: j */
    public final void mo15115j(int i8, C11121v1 c11121v1, boolean z8, boolean z9, int i9) {
        this.f47070m.mo18220y1(i8, c11121v1.m18383a(z8, z9).m18384c(i9));
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: m */
    public final void mo15117m(int i8) {
        this.f47070m.mo18216m(i8);
    }
}
