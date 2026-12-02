package p008B;

import androidx.compose.p231ui.focus.C6094b;
import androidx.lifecycle.InterfaceC6230w;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import p035E.C0654K;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p251d.C6786J;
import p260e.C6918f;
import p260e.C6925m;
import p268f0.C7064f;
import p268f0.C7065g;
import p268f0.C7066h;
import p277g0.C7365r;
import p293h7.InterfaceC7692l0;
import p342n0.C10263v;
import p359p0.C10516Y;
import p359p0.C10529f0;
import p399u.C11191n;
import p407v.C11386n0;
import p432y.C11953H0;
import p432y.C11959K0;
import p432y.C12019k;

/* renamed from: B.o0 */
/* loaded from: classes.dex */
public final class C0247o0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f825n;

    /* renamed from: o */
    public final /* synthetic */ Object f826o;

    /* renamed from: p */
    public final /* synthetic */ Object f827p;

    /* renamed from: q */
    public final /* synthetic */ Object f828q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0247o0(AbstractC1007U abstractC1007U, InterfaceC0999L interfaceC0999L, C0255s0 c0255s0) {
        super(1);
        this.f825n = 1;
        this.f826o = abstractC1007U;
        this.f827p = interfaceC0999L;
        this.f828q = c0255s0;
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean booleanValue;
        switch (this.f825n) {
            case 0:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                C0249p0 c0249p0 = (C0249p0) this.f828q;
                boolean z8 = c0249p0.f835D;
                InterfaceC0999L interfaceC0999L = (InterfaceC0999L) this.f827p;
                AbstractC1007U abstractC1007U = (AbstractC1007U) this.f826o;
                if (z8) {
                    AbstractC1006T.m2110f(interfaceC0999L.mo611N(c0249p0.f836z), interfaceC0999L.mo611N(c0249p0.f832A), abstractC1006T, abstractC1007U);
                } else {
                    AbstractC1006T.m2108d(interfaceC0999L.mo611N(c0249p0.f836z), interfaceC0999L.mo611N(c0249p0.f832A), abstractC1006T, abstractC1007U);
                }
                return C0900B.f3255a;
            case 1:
                C0255s0 c0255s0 = (C0255s0) this.f828q;
                InterfaceC0251q0 interfaceC0251q0 = c0255s0.f851z;
                InterfaceC0999L interfaceC0999L2 = (InterfaceC0999L) this.f827p;
                AbstractC1006T.m2108d(interfaceC0999L2.mo611N(interfaceC0251q0.mo567d(interfaceC0999L2.getLayoutDirection())), interfaceC0999L2.mo611N(c0255s0.f851z.mo566c()), (AbstractC1006T) obj, (AbstractC1007U) this.f826o);
                return C0900B.f3255a;
            case 2:
                C6786J c6786j = (C6786J) this.f828q;
                InterfaceC6230w interfaceC6230w = (InterfaceC6230w) this.f826o;
                C6918f c6918f = (C6918f) this.f827p;
                c6786j.m12111a(interfaceC6230w, c6918f);
                return new C0654K(5, c6918f);
            case 3:
                C6786J c6786j2 = (C6786J) this.f828q;
                InterfaceC6230w interfaceC6230w2 = (InterfaceC6230w) this.f826o;
                C6925m c6925m = (C6925m) this.f827p;
                c6786j2.m12111a(interfaceC6230w2, c6925m);
                return new C0654K(6, c6925m);
            case 4:
                C7066h c7066h = (C7066h) this.f828q;
                LinkedHashMap linkedHashMap = c7066h.f28425b;
                Object obj2 = this.f826o;
                if (linkedHashMap.containsKey(obj2)) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                c7066h.f28424a.remove(obj2);
                LinkedHashMap linkedHashMap2 = c7066h.f28425b;
                C7064f c7064f = (C7064f) this.f827p;
                linkedHashMap2.put(obj2, c7064f);
                return new C7065g(c7064f, c7066h, obj2);
            case 5:
                C10263v c10263v = (C10263v) obj;
                if (AbstractC5444k.m9023c(c10263v, (C10263v) this.f828q)) {
                    booleanValue = false;
                } else {
                    if (AbstractC5444k.m9023c(c10263v, ((C6094b) this.f826o).f24518f)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    booleanValue = ((Boolean) ((AbstractC5445l) this.f827p).mo350c(c10263v)).booleanValue();
                }
                return Boolean.valueOf(booleanValue);
            case 6:
                return new C7065g((C7365r) this.f828q, this.f826o, (C11191n) this.f827p);
            case 7:
                C10516Y c10516y = (C10516Y) obj;
                C11386n0 c11386n0 = (C11386n0) this.f828q;
                c10516y.m16921a(c11386n0 != null ? ((Number) c11386n0.getValue()).floatValue() : 1.0f);
                C11386n0 c11386n02 = (C11386n0) this.f826o;
                c10516y.m16930l(c11386n02 != null ? ((Number) c11386n02.getValue()).floatValue() : 1.0f);
                c10516y.m16931m(c11386n02 != null ? ((Number) c11386n02.getValue()).floatValue() : 1.0f);
                C11386n0 c11386n03 = (C11386n0) this.f827p;
                c10516y.m16935r(c11386n03 != null ? ((C10529f0) c11386n03.getValue()).f44685a : C10529f0.f44683b);
                return C0900B.f3255a;
            default:
                float floatValue = ((Number) obj).floatValue();
                C12019k c12019k = (C12019k) this.f828q;
                float f8 = c12019k.f50735B ? 1.0f : -1.0f;
                C11959K0 c11959k0 = c12019k.f50734A;
                long m19193d = c11959k0.m19193d(c11959k0.m19196g(f8 * floatValue));
                C11959K0 c11959k02 = ((C11953H0) this.f827p).f50500a;
                float m19195f = c11959k0.m19195f(c11959k0.m19193d(C11959K0.m19190a(c11959k02, c11959k02.f50533h, m19193d, 1))) * f8;
                if (Math.abs(m19195f) < Math.abs(floatValue)) {
                    String str = "Scroll animation cancelled because scroll was not consumed (" + m19195f + " < " + floatValue + ')';
                    InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) this.f826o;
                    CancellationException cancellationException = new CancellationException(str);
                    cancellationException.initCause(null);
                    interfaceC7692l0.mo13203c(cancellationException);
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0247o0(Object obj, Object obj2, Object obj3, int i8) {
        super(1);
        this.f825n = i8;
        this.f828q = obj;
        this.f826o = obj2;
        this.f827p = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0247o0(C10263v c10263v, C6094b c6094b, InterfaceC5042c interfaceC5042c) {
        super(1);
        this.f825n = 5;
        this.f828q = c10263v;
        this.f826o = c6094b;
        this.f827p = (AbstractC5445l) interfaceC5042c;
    }
}
