package p184V4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p041E6.C0911j;
import p100L4.C2792A;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;
import p359p0.C10548x;

/* renamed from: V4.z0 */
/* loaded from: classes3.dex */
public final class C5035z0 implements InterfaceC5042c {

    /* renamed from: n */
    public static final C5035z0 f20437n = new C5035z0(0);

    /* renamed from: o */
    public static final C5035z0 f20438o = new C5035z0(1);

    /* renamed from: p */
    public static final C5035z0 f20439p = new C5035z0(2);

    /* renamed from: q */
    public static final C5035z0 f20440q = new C5035z0(3);

    /* renamed from: r */
    public static final C5035z0 f20441r = new C5035z0(4);

    /* renamed from: m */
    public final /* synthetic */ int f20442m;

    public /* synthetic */ C5035z0(int i8) {
        this.f20442m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f20442m) {
            case 0:
                AbstractC5444k.m9028h((Media) obj, "it");
                return null;
            case 1:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3056e(C10257p.f43721c);
                return c0900b;
            case 2:
                long j8 = ((C10548x) obj).f44723a;
                return C2792A.m5114t(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(j8)), new C0911j(Float.valueOf(0.4f), new C10548x(C10548x.m17061c(0.92f, j8))), new C0911j(Float.valueOf(0.55f), new C10548x(C10548x.m17061c(0.4f, j8))), new C0911j(Float.valueOf(0.75f), new C10548x(C10548x.m17061c(0.08f, j8))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.f44720h))}, 0.0f, 0.0f, 14);
            case 3:
                long j9 = ((C10548x) obj).f44723a;
                return C2792A.m5119z(new C0911j[]{new C0911j(Float.valueOf(0.0f), new C10548x(C10548x.m17061c(0.24f, j9))), new C0911j(Float.valueOf(0.58f), new C10548x(C10548x.f44720h)), new C0911j(Float.valueOf(1.0f), new C10548x(j9))}, 0.0f, 0.0f, 14);
            default:
                InterfaceC10251j interfaceC10251j2 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j2, "$this$focusProperties");
                interfaceC10251j2.mo3056e(C10257p.f43721c);
                return c0900b;
        }
    }
}
