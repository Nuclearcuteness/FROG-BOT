package p174U3;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p166T3.C4491G;
import p166T3.C4500a;
import p166T3.C4521v;
import p247c4.C6510s;
import p247c4.C6516y;

/* renamed from: U3.j */
/* loaded from: classes.dex */
public abstract class AbstractC4748j {

    /* renamed from: a */
    public static final String f18791a = C4521v.m7576g("Schedulers");

    /* renamed from: a */
    public static void m7844a(C6516y c6516y, C4491G c4491g, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            c4491g.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                c6516y.m11450l(currentTimeMillis, ((C6510s) obj).f26274a);
            }
        }
    }

    /* renamed from: b */
    public static void m7845b(C4500a c4500a, WorkDatabase workDatabase, List list) {
        ArrayList arrayList;
        if (list == null || list.size() == 0) {
            return;
        }
        C6516y mo10831v = workDatabase.mo10831v();
        workDatabase.m10813c();
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                arrayList = mo10831v.m11444f();
                m7844a(mo10831v, c4500a.f17421d, arrayList);
            } else {
                arrayList = null;
            }
            ArrayList m11443e = mo10831v.m11443e(c4500a.f17428k);
            m7844a(mo10831v, c4500a.f17421d, m11443e);
            if (arrayList != null) {
                m11443e.addAll(arrayList);
            }
            ArrayList m11442d = mo10831v.m11442d();
            workDatabase.m10827q();
            workDatabase.m10821k();
            if (m11443e.size() > 0) {
                C6510s[] c6510sArr = (C6510s[]) m11443e.toArray(new C6510s[m11443e.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC4745g interfaceC4745g = (InterfaceC4745g) it.next();
                    if (interfaceC4745g.mo7843e()) {
                        interfaceC4745g.mo7842d(c6510sArr);
                    }
                }
            }
            if (m11442d.size() > 0) {
                C6510s[] c6510sArr2 = (C6510s[]) m11442d.toArray(new C6510s[m11442d.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC4745g interfaceC4745g2 = (InterfaceC4745g) it2.next();
                    if (!interfaceC4745g2.mo7843e()) {
                        interfaceC4745g2.mo7842d(c6510sArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.m10821k();
            throw th;
        }
    }
}
