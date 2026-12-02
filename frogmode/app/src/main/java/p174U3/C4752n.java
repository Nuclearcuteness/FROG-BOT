package p174U3;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p256d4.AbstractC6843j;

/* renamed from: U3.n */
/* loaded from: classes.dex */
public final class C4752n extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ boolean f18799q;

    /* renamed from: r */
    public final /* synthetic */ Context f18800r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4752n(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f18800r = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        C4752n c4752n = (C4752n) mo4m((InterfaceC2717d) obj2, bool);
        C0900B c0900b = C0900B.f3255a;
        c4752n.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4752n c4752n = new C4752n(this.f18800r, interfaceC2717d);
        c4752n.f18799q = ((Boolean) obj).booleanValue();
        return c4752n;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        AbstractC6843j.m12164a(this.f18800r, RescheduleReceiver.class, this.f18799q);
        return C0900B.f3255a;
    }
}
