package p150R4;

import p041E6.C0900B;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p293h7.AbstractC7635F;
import p340m7.C10207e;
import p437y4.C12189b;
import p446z4.EnumC12436d;

/* renamed from: R4.L */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3798L extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: A */
    public final /* synthetic */ C5130d0 f13754A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f13755B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f13756C;

    /* renamed from: u */
    public final /* synthetic */ boolean f13757u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f13758v;

    /* renamed from: w */
    public final /* synthetic */ EnumC12436d f13759w;

    /* renamed from: x */
    public final /* synthetic */ int f13760x;

    /* renamed from: y */
    public final /* synthetic */ C10207e f13761y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f13762z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3798L(boolean z8, InterfaceC5040a interfaceC5040a, EnumC12436d enumC12436d, int i8, C10207e c10207e, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        super(0, AbstractC5443j.class, "save", "AnimeProgressDialog$save(ZLkotlin/jvm/functions/Function0;Lcom/anilili/data/auth/AccountService;ILkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f13757u = z8;
        this.f13758v = interfaceC5040a;
        this.f13759w = enumC12436d;
        this.f13760x = i8;
        this.f13761y = c10207e;
        this.f13762z = interfaceC5122Z;
        this.f13754A = c5130d0;
        this.f13755B = interfaceC5122Z2;
        this.f13756C = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C12189b c12189b = (C12189b) this.f13762z.getValue();
        if (c12189b != null && !this.f13757u) {
            C5130d0 c5130d0 = this.f13754A;
            int m8389f = c5130d0.m8389f();
            InterfaceC5040a interfaceC5040a = this.f13758v;
            int i8 = c12189b.f51443a;
            if (m8389f == i8) {
                interfaceC5040a.mo15a();
            } else {
                InterfaceC5122Z interfaceC5122Z = this.f13755B;
                interfaceC5122Z.setValue(Boolean.TRUE);
                InterfaceC5122Z interfaceC5122Z2 = this.f13756C;
                interfaceC5122Z2.setValue(null);
                C3057n0 c3057n0 = C3057n0.f11008a;
                EnumC12436d enumC12436d = this.f13759w;
                String str = enumC12436d.f52431m;
                int m8389f2 = c5130d0.m8389f();
                StringBuilder m8452w = AbstractC5147m.m8452w("List episode count requested service=", str, " id=");
                int i9 = this.f13760x;
                AbstractC5147m.m8424C(m8452w, i9, " from=", i8, " to=");
                m8452w.append(m8389f2);
                c3057n0.m5415e(m8452w.toString());
                AbstractC7635F.m13243x(this.f13761y, null, null, new C3806N(i9, c5130d0, interfaceC5040a, enumC12436d, interfaceC5122Z2, interfaceC5122Z, null), 3);
            }
        }
        return C0900B.f3255a;
    }
}
