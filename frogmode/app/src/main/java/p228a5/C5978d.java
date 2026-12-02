package p228a5;

import p041E6.C0900B;
import p070I0.C1616k0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p446z4.EnumC12436d;

/* renamed from: a5.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5978d implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f23715m;

    /* renamed from: n */
    public final /* synthetic */ C1616k0 f23716n;

    /* renamed from: o */
    public final /* synthetic */ EnumC12436d f23717o;

    /* renamed from: p */
    public final /* synthetic */ String f23718p;

    public /* synthetic */ C5978d(C1616k0 c1616k0, EnumC12436d enumC12436d, String str, int i8) {
        this.f23715m = i8;
        this.f23716n = c1616k0;
        this.f23717o = enumC12436d;
        this.f23718p = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f23715m) {
            case 0:
                try {
                    this.f23716n.m3549a(AbstractC5988i.m9881y(this.f23717o, this.f23718p));
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
                break;
            default:
                try {
                    this.f23716n.m3549a(AbstractC5988i.m9881y(this.f23717o, this.f23718p));
                } catch (Throwable th2) {
                    AbstractC4759u.m7903z(th2);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
