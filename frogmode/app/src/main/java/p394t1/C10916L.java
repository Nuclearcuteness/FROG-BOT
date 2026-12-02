package p394t1;

import android.view.View;
import android.view.ViewGroup;
import p041E6.C0900B;
import p041E6.C0919r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p259d7.C6903n;

/* renamed from: t1.L */
/* loaded from: classes3.dex */
public final class C10916L extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f46506o;

    /* renamed from: p */
    public /* synthetic */ InterfaceC2717d f46507p;

    /* renamed from: q */
    public final /* synthetic */ View f46508q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10916L(View view, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f46508q = view;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10916L) mo4m((InterfaceC2717d) obj2, (C6903n) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10916L c10916l = new C10916L(this.f46508q, interfaceC2717d);
        c10916l.f46507p = (InterfaceC2717d) obj;
        return c10916l;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2;
        Object obj3 = EnumC2975a.f10724m;
        int i8 = this.f46506o;
        View view = this.f46508q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C6903n c6903n = (C6903n) this.f46507p;
            this.f46507p = c6903n;
            this.f46506o = 1;
            c6903n.m12197d(view, this);
            return obj3;
        }
        Object obj4 = C0900B.f3255a;
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj4;
        }
        C6903n c6903n2 = (C6903n) this.f46507p;
        AbstractC4759u.m7881Y(obj);
        if (view instanceof ViewGroup) {
            this.f46507p = null;
            this.f46506o = 2;
            c6903n2.getClass();
            C10966s c10966s = new C10966s(new C0919r(4, (ViewGroup) view));
            if (c10966s.f46601n.hasNext()) {
                c6903n2.f27710o = c10966s;
                c6903n2.f27708m = 2;
                c6903n2.f27711p = this;
                obj2 = obj3;
            } else {
                obj2 = obj4;
            }
            if (obj2 != obj3) {
                obj2 = obj4;
            }
            if (obj2 == obj3) {
                return obj3;
            }
        }
        return obj4;
    }
}
