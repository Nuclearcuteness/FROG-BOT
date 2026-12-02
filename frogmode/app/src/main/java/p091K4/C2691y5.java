package p091K4;

import android.os.SystemClock;
import android.webkit.ValueCallback;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0913l;
import p174U3.AbstractC4759u;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.C7703r;
import p423w7.AbstractC11858o;

/* renamed from: K4.y5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2691y5 implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f9628a;

    /* renamed from: b */
    public final /* synthetic */ C7703r f9629b;

    public /* synthetic */ C2691y5(C7703r c7703r, int i8) {
        this.f9628a = i8;
        this.f9629b = c7703r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.lang.CharSequence, java.lang.String] */
    @Override // android.webkit.ValueCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceiveValue(Object obj) {
        List list;
        String obj2;
        Object m7903z;
        C7703r c7703r = this.f9629b;
        String str = (String) obj;
        switch (this.f9628a) {
            case 0:
                String m12388F0 = (str == null || (obj2 = AbstractC7049p.m12333E1(str).toString()) == null) ? null : AbstractC7056w.m12388F0(AbstractC7049p.m12365n1(obj2), "\\\"", "\"", false);
                if (m12388F0 != null) {
                    list = AbstractC7049p.m12369r1(m12388F0, new char[]{'|'}, 0, 6);
                    if (list.size() == 2) {
                        List list2 = list;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (AbstractC7049p.m12354c1((String) it.next())) {
                                }
                            }
                        }
                        c7703r.m13344c0(list != null ? new C2705z5(SystemClock.elapsedRealtime(), (String) list.get(0), (String) list.get(1)) : null);
                        break;
                    }
                }
                list = null;
                c7703r.m13344c0(list != null ? new C2705z5(SystemClock.elapsedRealtime(), (String) list.get(0), (String) list.get(1)) : null);
                break;
            case 1:
                c7703r.m13344c0(str);
                break;
            case 2:
                if (str != null) {
                    if (AbstractC7049p.m12354c1(str) || str.equals("null")) {
                        str = null;
                    }
                    if (str != null) {
                        try {
                            m7903z = AbstractC11858o.m19054k(C2153L5.f7815g.m19040d(str)).mo19035a();
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        ?? r72 = (String) m7903z;
                        if (r72 != 0 && !AbstractC7049p.m12354c1(r72)) {
                            r2 = r72;
                        }
                    }
                }
                c7703r.m13344c0(r2);
                break;
            default:
                c7703r.m13344c0(str);
                break;
        }
    }
}
