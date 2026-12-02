package p300i5;

import android.content.Context;
import com.anilili.data.model.StreamItem;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3453u2;
import p125O4.C3461w2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.m7 */
/* loaded from: classes3.dex */
public final class C8168m7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f34836q;

    /* renamed from: r */
    public final /* synthetic */ C7851F6 f34837r;

    /* renamed from: s */
    public final /* synthetic */ Context f34838s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8168m7(boolean z8, C7851F6 c7851f6, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34836q = z8;
        this.f34837r = c7851f6;
        this.f34838s = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8168m7 c8168m7 = (C8168m7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8168m7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8168m7(this.f34836q, this.f34837r, this.f34838s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        StreamItem streamItem;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0900B c0900b = C0900B.f3255a;
        if (!this.f34836q && (streamItem = this.f34837r.f32271i) != null) {
            C3461w2 c3461w2 = C3461w2.f12496a;
            AbstractC7635F.m13243x(C3461w2.f12497b, null, null, new C3453u2(this.f34838s.getApplicationContext(), streamItem, null), 3);
        }
        return c0900b;
    }
}
