package p273f5;

import java.util.List;
import p041E6.C0900B;
import p100L4.C2821J1;
import p100L4.C2880c2;
import p100L4.EnumC2892f2;
import p109M4.C3057n0;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p228a5.C5946N;
import p244c1.C6450e;
import p293h7.AbstractC7635F;
import p300i5.AbstractC8276x5;
import p322k7.C9528m0;
import p342n0.EnumC10262u;
import p419w3.C11729D;

/* renamed from: f5.g0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7261g0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f29521m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f29522n;

    public /* synthetic */ C7261g0(C5136g0 c5136g0, int i8) {
        this.f29521m = i8;
        this.f29522n = c5136g0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f29522n;
        switch (this.f29521m) {
            case 0:
                EnumC2892f2 enumC2892f2 = (EnumC2892f2) obj;
                AbstractC5444k.m9028h(enumC2892f2, "accent");
                C9528m0 c9528m0 = C2880c2.f10224c1;
                c9528m0.getClass();
                c9528m0.m15773k(null, enumC2892f2);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2821J1(enumC2892f2, null), 3);
                if (enumC2892f2 == EnumC2892f2.f10398t) {
                    EnumC7314y enumC7314y = EnumC7314y.f30039P;
                    List list = AbstractC7277l1.f29576a;
                    c5136g0.setValue(enumC7314y);
                    break;
                }
                break;
            case 1:
                List list2 = AbstractC7277l1.f29576a;
                c5136g0.setValue((C5946N) obj);
                break;
            case 2:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                c5136g0.setValue(Boolean.valueOf(enumC10262u.m16367a()));
                break;
            case 3:
                C11729D c11729d = (C11729D) obj;
                AbstractC5444k.m9028h(c11729d, "it");
                c11729d.setPlayer(null);
                List list3 = AbstractC8276x5.f35673a;
                c5136g0.setValue(null);
                C3057n0.f11008a.m5415e("PlayerSurface AndroidView release size=" + c11729d.getWidth() + "x" + c11729d.getHeight());
                break;
            case 4:
                float f8 = ((C6450e) obj).f25985m;
                List list4 = AbstractC8276x5.f35673a;
                c5136g0.setValue(new C6450e(f8));
                break;
            case 5:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                boolean m16367a = enumC10262u2.m16367a();
                List list5 = AbstractC8276x5.f35673a;
                c5136g0.setValue(Boolean.valueOf(m16367a));
                break;
            default:
                float f9 = ((C6450e) obj).f25985m;
                List list6 = AbstractC8276x5.f35673a;
                c5136g0.setValue(new C6450e(f9));
                break;
        }
        return c0900b;
    }
}
