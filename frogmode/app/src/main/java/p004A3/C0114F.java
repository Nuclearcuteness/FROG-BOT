package p004A3;

import android.content.Context;
import android.os.Build;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p008B.C0194G0;
import p035E.C0696n0;
import p070I0.ComponentCallbacks2C1581Y;
import p070I0.ComponentCallbacks2C1583Z;
import p150R4.C3832T2;
import p188W.InterfaceC5087H;
import p188W.InterfaceC5113U0;
import p394t1.AbstractC10906B;
import p394t1.AbstractC10914J;
import p394t1.C10924U;
import p407v.C11335G;
import p407v.C11341J;
import p407v.C11386n0;
import p407v.C11388o0;
import p407v.C11400u0;
import p445z3.C12391m;

/* renamed from: A3.F */
/* loaded from: classes.dex */
public final class C0114F implements InterfaceC5087H {

    /* renamed from: a */
    public final /* synthetic */ int f438a;

    /* renamed from: b */
    public final /* synthetic */ Object f439b;

    /* renamed from: c */
    public final /* synthetic */ Object f440c;

    public /* synthetic */ C0114F(Object obj, int i8, Object obj2) {
        this.f438a = i8;
        this.f439b = obj;
        this.f440c = obj2;
    }

    @Override // p188W.InterfaceC5087H
    /* renamed from: a */
    public final void mo353a() {
        Object obj = this.f440c;
        Object obj2 = this.f439b;
        switch (this.f438a) {
            case 0:
                Iterator it = ((List) ((InterfaceC5113U0) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((C0135i) obj).m19616b().m19635b((C12391m) it.next());
                }
                break;
            case 1:
                C0194G0 c0194g0 = (C0194G0) obj2;
                int i8 = c0194g0.f685u - 1;
                c0194g0.f685u = i8;
                if (i8 == 0) {
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    View view = (View) obj;
                    AbstractC10906B.m17745i(view, null);
                    if (Build.VERSION.SDK_INT >= 30) {
                        view.setWindowInsetsAnimationCallback(null);
                    } else {
                        C10924U.m17790j(view, null);
                    }
                    view.removeOnAttachStateChangeListener(c0194g0.f686v);
                    break;
                }
                break;
            case 2:
                ((C0696n0) obj2).f2454c.add(obj);
                break;
            case 3:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C1581Y) obj);
                break;
            case 4:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C1583Z) obj);
                break;
            case 5:
                ((Context) obj2).getContentResolver().unregisterContentObserver((C3832T2) obj);
                break;
            case 6:
                ((C11341J) obj2).f48108a.m9513m((C11335G) obj);
                break;
            case 7:
                ((C11400u0) obj2).f48383j.remove((C11400u0) obj);
                break;
            default:
                C11400u0 c11400u0 = (C11400u0) obj2;
                c11400u0.getClass();
                C11386n0 c11386n0 = (C11386n0) ((C11388o0) obj).f48321b.getValue();
                if (c11386n0 != null) {
                    c11400u0.f48382i.remove(c11386n0.f48314m);
                    break;
                }
                break;
        }
    }
}
