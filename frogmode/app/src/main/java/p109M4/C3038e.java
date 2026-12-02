package p109M4;

import android.content.Context;
import android.widget.Toast;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p194W5.AbstractC5427e;
import p293h7.InterfaceC7631D;

/* renamed from: M4.e */
/* loaded from: classes3.dex */
public final class C3038e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f10957q;

    /* renamed from: r */
    public final /* synthetic */ Context f10958r;

    /* renamed from: s */
    public final /* synthetic */ C3024U f10959s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f10960t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f10961u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f10962v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3038e(Context context, C3024U c3024u, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10958r = context;
        this.f10959s = c3024u;
        this.f10960t = interfaceC5040a;
        this.f10961u = interfaceC5122Z;
        this.f10962v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3038e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3038e(this.f10958r, this.f10959s, this.f10960t, this.f10961u, this.f10962v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f10957q;
        Context context = this.f10958r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C3069t0 c3069t0 = C3069t0.f11055a;
            EnumC3025V enumC3025V = EnumC3025V.f10904o;
            this.f10957q = 1;
            obj = c3069t0.m5427c(context, enumC3025V, this.f10959s, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        InterfaceC3009E interfaceC3009E = (InterfaceC3009E) obj;
        if ((interfaceC3009E instanceof C3006C) || (interfaceC3009E instanceof C3004B)) {
            this.f10961u.setValue(interfaceC3009E.mo5297a());
            this.f10962v.setValue(Boolean.FALSE);
        } else {
            if (!(interfaceC3009E instanceof C3008D)) {
                throw new C0907f();
            }
            C3008D c3008d = (C3008D) interfaceC3009E;
            c3008d.getClass();
            Toast.makeText(context, AbstractC5427e.m8910W(c3008d), 1).show();
            this.f10960t.mo15a();
        }
        return C0900B.f3255a;
    }
}
