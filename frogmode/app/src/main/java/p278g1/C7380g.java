package p278g1;

import p041E6.C0900B;
import p070I0.C1546H0;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: g1.g */
/* loaded from: classes3.dex */
public final class C7380g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f30260q;

    /* renamed from: r */
    public /* synthetic */ Object f30261r;

    /* renamed from: s */
    public final /* synthetic */ C7392s f30262s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7380g(C7392s c7392s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30262s = c7392s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7380g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7380g c7380g = new C7380g(this.f30262s, interfaceC2717d);
        c7380g.f30261r = obj;
        return c7380g;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:5:0x0048). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f30260q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f30261r;
            if (AbstractC7635F.m13242w(interfaceC7631D)) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7631D = (InterfaceC7631D) this.f30261r;
            AbstractC4759u.m7881Y(obj);
            C7392s c7392s = this.f30262s;
            int[] iArr = c7392s.f30302M;
            int i9 = iArr[0];
            int i10 = iArr[1];
            c7392s.f30306x.getLocationOnScreen(iArr);
            if (i9 == iArr[0] || i10 != iArr[1]) {
                c7392s.m12771m();
            }
            if (AbstractC7635F.m13242w(interfaceC7631D)) {
                C7375b c7375b = C7375b.f30242p;
                this.f30261r = interfaceC7631D;
                this.f30260q = 1;
                InterfaceC2723j interfaceC2723j = this.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j);
                if (interfaceC2723j.mo3363z(C1546H0.f5432m) != null) {
                    throw new ClassCastException();
                }
                AbstractC5444k.m9025e(interfaceC2723j);
                if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c7375b, this) == enumC2975a) {
                    return enumC2975a;
                }
                C7392s c7392s2 = this.f30262s;
                int[] iArr2 = c7392s2.f30302M;
                int i92 = iArr2[0];
                int i102 = iArr2[1];
                c7392s2.f30306x.getLocationOnScreen(iArr2);
                if (i92 == iArr2[0]) {
                }
                c7392s2.m12771m();
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                    return C0900B.f3255a;
                }
            }
        }
    }
}
