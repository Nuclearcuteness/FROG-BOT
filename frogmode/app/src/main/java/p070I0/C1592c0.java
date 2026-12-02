package p070I0;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import p026D.C0513u;
import p041E6.C0907f;
import p093K6.InterfaceC2723j;
import p095L.C2743C;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p189W0.C5177C;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p295i0.C7742u;

/* renamed from: I0.c0 */
/* loaded from: classes.dex */
public final class C1592c0 implements InterfaceC7631D {

    /* renamed from: m */
    public final View f5616m;

    /* renamed from: n */
    public final C5177C f5617n;

    /* renamed from: o */
    public final InterfaceC7631D f5618o;

    /* renamed from: p */
    public final AtomicReference f5619p = new AtomicReference(null);

    public C1592c0(View view, C5177C c5177c, InterfaceC7631D interfaceC7631D) {
        this.f5616m = view;
        this.f5617n = c5177c;
        this.f5618o = interfaceC7631D;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3531a(C2743C c2743c, AbstractC3097c abstractC3097c) {
        C1586a0 c1586a0;
        int i8;
        if (abstractC3097c instanceof C1586a0) {
            c1586a0 = (C1586a0) abstractC3097c;
            int i9 = c1586a0.f5598r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1586a0.f5598r = i9 - Integer.MIN_VALUE;
                Object obj = c1586a0.f5596p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1586a0.f5598r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    AtomicReference atomicReference = this.f5619p;
                    C0513u c0513u = new C0513u(c2743c, 2, this);
                    C1589b0 c1589b0 = new C1589b0(this, null);
                    c1586a0.f5598r = 1;
                    if (AbstractC7635F.m13230k(new C7742u(c0513u, atomicReference, c1589b0, null), c1586a0) == enumC2975a) {
                        return;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                throw new C0907f();
            }
        }
        c1586a0 = new C1586a0(this, abstractC3097c);
        Object obj2 = c1586a0.f5596p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1586a0.f5598r;
        if (i8 != 0) {
        }
        throw new C0907f();
    }

    @Override // p293h7.InterfaceC7631D
    /* renamed from: l */
    public final InterfaceC2723j mo3532l() {
        return this.f5618o.mo3532l();
    }
}
