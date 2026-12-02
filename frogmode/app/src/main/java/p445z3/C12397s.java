package p445z3;

import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.C6208c0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p071I1.C1678P;
import p195W6.AbstractC5444k;

/* renamed from: z3.s */
/* loaded from: classes.dex */
public final class C12397s extends AbstractC6201Y {

    /* renamed from: c */
    public static final C1678P f52327c = new C1678P(3);

    /* renamed from: b */
    public final LinkedHashMap f52328b = new LinkedHashMap();

    @Override // androidx.lifecycle.AbstractC6201Y
    /* renamed from: d */
    public final void mo359d() {
        LinkedHashMap linkedHashMap = this.f52328b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((C6208c0) it.next()).m10594a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator it = this.f52328b.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "sb.toString()");
        return sb2;
    }
}
