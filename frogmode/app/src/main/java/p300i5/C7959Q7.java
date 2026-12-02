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

/* renamed from: i5.Q7 */
/* loaded from: classes3.dex */
public final class C7959Q7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C3679c f33251q;

    /* renamed from: r */
    public final /* synthetic */ Context f33252r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7959Q7(InterfaceC2717d interfaceC2717d, C3679c c3679c, Context context) {
        super(2, interfaceC2717d);
        this.f33251q = c3679c;
        this.f33252r = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7959Q7 c7959q7 = (C7959Q7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7959q7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7959Q7(interfaceC2717d, this.f33251q, this.f33252r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (this.f33251q.m6847i()) {
            AbstractC6773z.m12093u(this.f33252r);
        }
        return C0900B.f3255a;
    }
}
