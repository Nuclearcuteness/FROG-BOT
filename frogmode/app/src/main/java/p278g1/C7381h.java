package p278g1;

import android.os.Handler;
import android.os.Looper;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p055G2.RunnableC1218c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6457l;

/* renamed from: g1.h */
/* loaded from: classes3.dex */
public final class C7381h extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f30263n;

    /* renamed from: o */
    public final /* synthetic */ C7392s f30264o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7381h(C7392s c7392s, int i8) {
        super(1);
        this.f30263n = i8;
        this.f30264o = c7392s;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f30263n) {
            case 0:
                InterfaceC1041r mo2091i = ((InterfaceC1041r) obj).mo2091i();
                AbstractC5444k.m9025e(mo2091i);
                this.f30264o.m12772n(mo2091i);
                break;
            case 1:
                C6457l c6457l = new C6457l(((C6457l) obj).f25998a);
                C7392s c7392s = this.f30264o;
                c7392s.m19802setPopupContentSizefhxjrPA(c6457l);
                c7392s.m12773o();
                break;
            default:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj;
                C7392s c7392s2 = this.f30264o;
                Handler handler = c7392s2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC5040a.mo15a();
                } else {
                    Handler handler2 = c7392s2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC1218c(21, interfaceC5040a));
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}
