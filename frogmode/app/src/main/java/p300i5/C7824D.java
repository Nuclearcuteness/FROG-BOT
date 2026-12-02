package p300i5;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6773z;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: i5.D */
/* loaded from: classes3.dex */
public final class C7824D extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3679c f32060q;

    /* renamed from: r */
    public final /* synthetic */ Context f32061r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7824D(InterfaceC2717d interfaceC2717d, C3679c c3679c, Context context) {
        super(2, interfaceC2717d);
        this.f32060q = c3679c;
        this.f32061r = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7824D c7824d = (C7824D) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7824d.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7824D(interfaceC2717d, this.f32060q, this.f32061r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (this.f32060q.m6847i()) {
            AbstractC6773z.m12093u(this.f32061r);
        }
        return C0900B.f3255a;
    }
}
