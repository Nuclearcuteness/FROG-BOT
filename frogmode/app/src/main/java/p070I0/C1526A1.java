package p070I0;

import android.view.View;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import java.util.ArrayList;
import p025C7.C0471c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p188W.C5168w0;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p340m7.C10207e;

/* renamed from: I0.A1 */
/* loaded from: classes.dex */
public final class C1526A1 implements InterfaceC6228u {

    /* renamed from: m */
    public final /* synthetic */ C10207e f5363m;

    /* renamed from: n */
    public final /* synthetic */ C1613j0 f5364n;

    /* renamed from: o */
    public final /* synthetic */ C5168w0 f5365o;

    /* renamed from: p */
    public final /* synthetic */ C5457x f5366p;

    /* renamed from: q */
    public final /* synthetic */ View f5367q;

    public C1526A1(C10207e c10207e, C1613j0 c1613j0, C5168w0 c5168w0, C5457x c5457x, View view) {
        this.f5363m = c10207e;
        this.f5364n = c1613j0;
        this.f5365o = c5168w0;
        this.f5366p = c5457x;
        this.f5367q = view;
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        int i8 = AbstractC1653w1.f5741a[enumC6222o.ordinal()];
        if (i8 == 1) {
            AbstractC7635F.m13243x(this.f5363m, null, EnumC7633E.f31446p, new C1662z1(this.f5366p, this.f5365o, interfaceC6230w, this, this.f5367q, null), 1);
            return;
        }
        if (i8 != 2) {
            if (i8 == 3) {
                this.f5365o.m8642B();
                return;
            } else {
                if (i8 != 4) {
                    return;
                }
                this.f5365o.m8648w();
                return;
            }
        }
        C1613j0 c1613j0 = this.f5364n;
        if (c1613j0 != null) {
            C0471c c0471c = (C0471c) c1613j0.f5655o;
            synchronized (c0471c.f1651c) {
                try {
                    if (!c0471c.m1185g()) {
                        ArrayList arrayList = (ArrayList) c0471c.f1649a;
                        c0471c.f1649a = (ArrayList) c0471c.f1652d;
                        c0471c.f1652d = arrayList;
                        c0471c.f1650b = true;
                        int size = arrayList.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            ((InterfaceC2717d) arrayList.get(i9)).mo623k(C0900B.f3255a);
                        }
                        arrayList.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f5365o.m8647H();
    }
}
