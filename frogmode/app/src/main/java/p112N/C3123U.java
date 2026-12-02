package p112N;

import android.os.Build;
import androidx.compose.foundation.MagnifierElement;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6452g;
import p244c1.C6457l;
import p244c1.InterfaceC6447b;
import p295i0.C7735n;
import p415w.AbstractC11675j0;
import p415w.C11701w0;

/* renamed from: N.U */
/* loaded from: classes3.dex */
public final class C3123U extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f11193n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC6447b f11194o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f11195p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3123U(InterfaceC6447b interfaceC6447b, InterfaceC5122Z interfaceC5122Z, int i8) {
        super(1);
        this.f11193n = i8;
        this.f11194o = interfaceC6447b;
        this.f11195p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f11193n) {
            case 0:
                ((AbstractC6452g) obj).getClass();
                float m11071b = AbstractC6452g.m11071b(0L);
                InterfaceC6447b interfaceC6447b = this.f11194o;
                this.f11195p.setValue(new C6457l(AbstractC3487a.m6332g(interfaceC6447b.mo611N(m11071b), interfaceC6447b.mo611N(AbstractC6452g.m11070a(0L)))));
                return C0900B.f3255a;
            default:
                C7735n c7735n = C7735n.f31624m;
                C3122T c3122t = new C3122T(0, (InterfaceC5040a) obj);
                C3123U c3123u = new C3123U(this.f11194o, this.f11195p, 0);
                if (AbstractC11675j0.m18891a()) {
                    return AbstractC11675j0.m18891a() ? new MagnifierElement(c3122t, c3123u, Build.VERSION.SDK_INT == 28 ? C11701w0.f49530b : C11701w0.f49531c) : c7735n;
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }
}
