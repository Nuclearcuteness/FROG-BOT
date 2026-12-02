package p008B;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.C6454i;
import p244c1.EnumC6458m;

/* renamed from: B.h0 */
/* loaded from: classes3.dex */
public final class C0233h0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f797n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC1007U f798o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0233h0(AbstractC1007U abstractC1007U, int i8) {
        super(1);
        this.f797n = i8;
        this.f798o = abstractC1007U;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f797n) {
            case 0:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                EnumC6458m mo2080b = abstractC1006T.mo2080b();
                EnumC6458m enumC6458m = EnumC6458m.f25999m;
                AbstractC1007U abstractC1007U = this.f798o;
                if (mo2080b == enumC6458m || abstractC1006T.mo2081c() == 0) {
                    AbstractC1006T.m2107a(abstractC1006T, abstractC1007U);
                    abstractC1007U.mo2119e0(C6454i.m11110d(0L, abstractC1007U.f3642q), 0.0f, null);
                } else {
                    int i8 = (int) 0;
                    long m6465j = AbstractC3489c.m6465j((abstractC1006T.mo2081c() - abstractC1007U.f3638m) - i8, i8);
                    AbstractC1006T.m2107a(abstractC1006T, abstractC1007U);
                    abstractC1007U.mo2119e0(C6454i.m11110d(m6465j, abstractC1007U.f3642q), 0.0f, null);
                }
                break;
            case 1:
                AbstractC1006T.m2110f(0, 0, (AbstractC1006T) obj, this.f798o);
                break;
            case 2:
                AbstractC1006T.m2110f(0, 0, (AbstractC1006T) obj, this.f798o);
                break;
            case 3:
                AbstractC1006T.m2108d(0, 0, (AbstractC1006T) obj, this.f798o);
                break;
            default:
                AbstractC1006T.m2108d(0, 0, (AbstractC1006T) obj, this.f798o);
                break;
        }
        return C0900B.f3255a;
    }
}
