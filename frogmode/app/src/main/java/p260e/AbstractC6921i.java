package p260e;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p188W.C5155q;
import p188W.C5173z;
import p195W6.AbstractC5444k;
import p251d.C6790N;
import p251d.InterfaceC6788L;
import p259d7.AbstractC6904o;

/* renamed from: e.i */
/* loaded from: classes.dex */
public abstract class AbstractC6921i {

    /* renamed from: a */
    public static final C5173z f27746a = new C5173z(C6915c.f27735q);

    /* renamed from: a */
    public static InterfaceC6788L m12216a(C5155q c5155q) {
        c5155q.m8507Z(-2068013981);
        InterfaceC6788L interfaceC6788L = (InterfaceC6788L) c5155q.m8530l(f27746a);
        c5155q.m8507Z(1680121597);
        if (interfaceC6788L == null) {
            View view = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
            AbstractC5444k.m9028h(view, "<this>");
            interfaceC6788L = (InterfaceC6788L) AbstractC6904o.m12206s0(AbstractC6904o.m12211x0(AbstractC6904o.m12207t0(view, C6790N.f27229o), C6790N.f27230p));
        }
        c5155q.m8536q(false);
        if (interfaceC6788L == null) {
            Object obj = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            while (true) {
                if (!(obj instanceof ContextWrapper)) {
                    obj = null;
                    break;
                }
                if (obj instanceof InterfaceC6788L) {
                    break;
                }
                obj = ((ContextWrapper) obj).getBaseContext();
            }
            interfaceC6788L = (InterfaceC6788L) obj;
        }
        c5155q.m8536q(false);
        return interfaceC6788L;
    }
}
