package p008B;

import java.io.Serializable;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC1019d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.C5083F;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;
import p261e0.C6930c;
import p277g0.InterfaceC7341A;
import p316k1.AbstractC8970b;
import p342n0.C10263v;
import p350o0.C10334d;
import p384s.C10843w;

/* renamed from: B.w0 */
/* loaded from: classes.dex */
public final class C0263w0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f870n;

    /* renamed from: o */
    public final /* synthetic */ int f871o;

    /* renamed from: p */
    public final /* synthetic */ Object f872p;

    /* renamed from: q */
    public final /* synthetic */ Object f873q;

    /* renamed from: r */
    public final /* synthetic */ Object f874r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0263w0(C5083F c5083f, C6930c c6930c, C10843w c10843w, int i8) {
        super(1);
        this.f870n = 1;
        this.f872p = c5083f;
        this.f873q = c6930c;
        this.f874r = c10843w;
        this.f871o = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f870n) {
            case 0:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC1007U[] abstractC1007UArr = (AbstractC1007U[]) this.f872p;
                int length = abstractC1007UArr.length;
                int i8 = 0;
                int i9 = 0;
                while (i8 < length) {
                    AbstractC1007U abstractC1007U = abstractC1007UArr[i8];
                    int i10 = i9 + 1;
                    AbstractC5444k.m9025e(abstractC1007U);
                    Object mo2102h = abstractC1007U.mo2102h();
                    C0259u0 c0259u0 = mo2102h instanceof C0259u0 ? (C0259u0) mo2102h : null;
                    C0265x0 c0265x0 = (C0265x0) this.f873q;
                    c0265x0.getClass();
                    AbstractC4759u abstractC4759u = c0259u0 != null ? c0259u0.f866c : null;
                    int i11 = this.f871o;
                    AbstractC1006T.m2108d(((int[]) this.f874r)[i9], abstractC4759u != null ? abstractC4759u.mo486s(i11 - abstractC1007U.f3639n, EnumC6458m.f25999m) : c0265x0.f882b.m13356a(0, i11 - abstractC1007U.f3639n), abstractC1006T, abstractC1007U);
                    i8++;
                    i9 = i10;
                }
                return C0900B.f3255a;
            case 1:
                if (obj == ((C5083F) this.f872p)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof InterfaceC7341A) {
                    int i12 = ((C6930c) this.f873q).f27768a - this.f871o;
                    C10843w c10843w = (C10843w) this.f874r;
                    int m17449c = c10843w.m17449c(obj);
                    c10843w.m17453g(Math.min(i12, m17449c >= 0 ? c10843w.f46106c[m17449c] : Integer.MAX_VALUE), obj);
                }
                return C0900B.f3255a;
            default:
                InterfaceC1019d interfaceC1019d = (InterfaceC1019d) obj;
                boolean m15012M = AbstractC8970b.m15012M(this.f871o, (C0247o0) this.f874r, (C10263v) this.f872p, (C10334d) this.f873q);
                Boolean valueOf = Boolean.valueOf(m15012M);
                if (m15012M || !interfaceC1019d.mo1570a()) {
                    return valueOf;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0263w0(Object obj, Object obj2, int i8, Serializable serializable, int i9) {
        super(1);
        this.f870n = i9;
        this.f872p = obj;
        this.f873q = obj2;
        this.f871o = i8;
        this.f874r = serializable;
    }
}
