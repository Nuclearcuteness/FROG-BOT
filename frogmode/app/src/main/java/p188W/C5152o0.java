package p188W;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p384s.C10843w;
import p384s.C10846z;
import p415w.C11635E0;

/* renamed from: W.o0 */
/* loaded from: classes.dex */
public final class C5152o0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f20712n;

    /* renamed from: o */
    public final /* synthetic */ int f20713o;

    /* renamed from: p */
    public final /* synthetic */ Object f20714p;

    /* renamed from: q */
    public final /* synthetic */ Object f20715q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5152o0(Object obj, int i8, Object obj2, int i9) {
        super(1);
        this.f20712n = i9;
        this.f20714p = obj;
        this.f20713o = i8;
        this.f20715q = obj2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC5159s interfaceC5159s;
        InterfaceC5159s interfaceC5159s2;
        char c6;
        switch (this.f20712n) {
            case 0:
                InterfaceC5159s interfaceC5159s3 = (InterfaceC5159s) obj;
                C5154p0 c5154p0 = (C5154p0) this.f20714p;
                int i8 = c5154p0.f20722e;
                int i9 = this.f20713o;
                if (i8 == i9) {
                    C10843w c10843w = c5154p0.f20723f;
                    C10843w c10843w2 = (C10843w) this.f20715q;
                    if (AbstractC5444k.m9023c(c10843w2, c10843w) && (interfaceC5159s3 instanceof C5165v)) {
                        long[] jArr = c10843w2.f46104a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i10 = 0;
                            while (true) {
                                long j8 = jArr[i10];
                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                                    int i12 = 0;
                                    while (i12 < i11) {
                                        if ((255 & j8) < 128) {
                                            int i13 = (i10 << 3) + i12;
                                            Object obj2 = c10843w2.f46105b[i13];
                                            boolean z8 = c10843w2.f46106c[i13] != i9;
                                            if (z8) {
                                                c6 = '\b';
                                                C5165v c5165v = (C5165v) interfaceC5159s3;
                                                c5165v.f20813s.m719K(obj2, c5154p0);
                                                if (obj2 instanceof C5083F) {
                                                    C5083F c5083f = (C5083F) obj2;
                                                    interfaceC5159s2 = interfaceC5159s3;
                                                    if (!((C10846z) c5165v.f20813s.f990n).m17463b(c5083f)) {
                                                        c5165v.f20816v.m720L(c5083f);
                                                    }
                                                    C10846z c10846z = c5154p0.f20724g;
                                                    if (c10846z != null) {
                                                        c10846z.m17468g(obj2);
                                                    }
                                                } else {
                                                    interfaceC5159s2 = interfaceC5159s3;
                                                }
                                            } else {
                                                interfaceC5159s2 = interfaceC5159s3;
                                                c6 = '\b';
                                            }
                                            if (z8) {
                                                c10843w2.m17452f(i13);
                                            }
                                        } else {
                                            interfaceC5159s2 = interfaceC5159s3;
                                            c6 = '\b';
                                        }
                                        j8 >>= c6;
                                        i12++;
                                        interfaceC5159s3 = interfaceC5159s2;
                                    }
                                    interfaceC5159s = interfaceC5159s3;
                                    if (i11 != 8) {
                                    }
                                } else {
                                    interfaceC5159s = interfaceC5159s3;
                                }
                                if (i10 != length) {
                                    i10++;
                                    interfaceC5159s3 = interfaceC5159s;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                C11635E0 c11635e0 = (C11635E0) this.f20714p;
                int i14 = -AbstractC3487a.m6301E(c11635e0.f49314z.f49301a.m8389f(), 0, this.f20713o);
                boolean z9 = c11635e0.f49313A;
                int i15 = z9 ? 0 : i14;
                if (!z9) {
                    i14 = 0;
                }
                AbstractC1007U abstractC1007U = (AbstractC1007U) this.f20715q;
                abstractC1006T.f3637a = true;
                AbstractC1006T.m2111g(i15, i14, abstractC1006T, abstractC1007U);
                abstractC1006T.f3637a = false;
                break;
        }
        return C0900B.f3255a;
    }
}
