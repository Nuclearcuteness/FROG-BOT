package p188W;

import android.content.Context;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p261e0.C6932e;
import p432y.AbstractC12007g;
import p432y.C11995c;
import p432y.C12001e;
import p432y.InterfaceC11998d;

/* renamed from: W.A */
/* loaded from: classes.dex */
public final class C5073A implements InterfaceC5119X0 {
    @Override // p188W.InterfaceC5119X0
    /* renamed from: a */
    public final Object mo8311a(InterfaceC5142j0 interfaceC5142j0) {
        C5115V0 c5115v0 = AndroidCompositionLocals_androidKt.f24548b;
        C6932e c6932e = (C6932e) interfaceC5142j0;
        c6932e.getClass();
        if (((Context) AbstractC5157r.m8569X(c6932e, c5115v0)).getPackageManager().hasSystemFeature("android.software.leanback")) {
            return AbstractC12007g.f50681b;
        }
        InterfaceC11998d.f50655a.getClass();
        return C11995c.f50646c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5073A)) {
            return false;
        }
        Object obj2 = C12001e.f50660o;
        ((C5073A) obj).getClass();
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C12001e.f50660o.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + C12001e.f50660o + ')';
    }
}
