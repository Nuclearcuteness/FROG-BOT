package p329l5;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p193W4.C5411w;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p320k5.C9451x4;

/* renamed from: l5.c4 */
/* loaded from: classes3.dex */
public final class C9846c4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41888q;

    /* renamed from: r */
    public final /* synthetic */ C9451x4 f41889r;

    /* renamed from: s */
    public final /* synthetic */ boolean f41890s;

    /* renamed from: t */
    public final /* synthetic */ boolean f41891t;

    /* renamed from: u */
    public final /* synthetic */ List f41892u;

    /* renamed from: v */
    public final /* synthetic */ Context f41893v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f41894w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f41895x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9846c4(C9451x4 c9451x4, boolean z8, boolean z9, List list, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41889r = c9451x4;
        this.f41890s = z8;
        this.f41891t = z9;
        this.f41892u = list;
        this.f41893v = context;
        this.f41894w = interfaceC5122Z;
        this.f41895x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9846c4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9846c4(this.f41889r, this.f41890s, this.f41891t, this.f41892u, this.f41893v, this.f41894w, this.f41895x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Integer num;
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41888q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C5359i2 c5359i2 = (C5359i2) this.f41894w.getValue();
        if (c5359i2 != null && (num = this.f41889r.f39919b) != null) {
            int intValue = num.intValue();
            if (!this.f41890s && this.f41891t && ((str = (String) AbstractC1147p.m2301M0(this.f41892u)) == null || !AbstractC7056w.m12391I0(str, "file:", false))) {
                C5411w c5411w = (C5411w) ((List) this.f41895x.getValue()).get(intValue);
                this.f41888q = 1;
                if (AbstractC6569A.m11647Z(this.f41893v, c5359i2, c5411w, null, 0.0f, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
        }
        return c0900b;
    }
}
