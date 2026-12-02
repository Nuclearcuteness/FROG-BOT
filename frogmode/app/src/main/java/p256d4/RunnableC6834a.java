package p256d4;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import p047F3.C1079r;
import p129P.AbstractC3488b;
import p174U3.C4757s;
import p247c4.C6516y;
import p442z0.AbstractC12295c;

/* renamed from: d4.a */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC6834a implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f27363m;

    /* renamed from: n */
    public final /* synthetic */ WorkDatabase f27364n;

    /* renamed from: o */
    public final /* synthetic */ String f27365o;

    /* renamed from: p */
    public final /* synthetic */ C4757s f27366p;

    public /* synthetic */ RunnableC6834a(WorkDatabase workDatabase, String str, C4757s c4757s, int i8) {
        this.f27363m = i8;
        this.f27364n = workDatabase;
        this.f27365o = str;
        this.f27366p = c4757s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1079r m2161c;
        Cursor m19516K;
        switch (this.f27363m) {
            case 0:
                C6516y mo10831v = this.f27364n.mo10831v();
                mo10831v.getClass();
                m2161c = C1079r.m2161c(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                m2161c.mo2166h(1, this.f27365o);
                WorkDatabase_Impl workDatabase_Impl = mo10831v.f26307a;
                workDatabase_Impl.m10812b();
                int i8 = 0;
                m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
                try {
                    ArrayList arrayList = new ArrayList(m19516K.getCount());
                    while (m19516K.moveToNext()) {
                        arrayList.add(m19516K.getString(0));
                    }
                    m19516K.close();
                    m2161c.m2167i();
                    int size = arrayList.size();
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        AbstractC3488b.m6406n(this.f27366p, (String) obj);
                    }
                    return;
                } finally {
                }
            default:
                C6516y mo10831v2 = this.f27364n.mo10831v();
                mo10831v2.getClass();
                m2161c = C1079r.m2161c(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                m2161c.mo2166h(1, this.f27365o);
                WorkDatabase_Impl workDatabase_Impl2 = mo10831v2.f26307a;
                workDatabase_Impl2.m10812b();
                int i9 = 0;
                m19516K = AbstractC12295c.m19516K(workDatabase_Impl2, m2161c, false);
                try {
                    ArrayList arrayList2 = new ArrayList(m19516K.getCount());
                    while (m19516K.moveToNext()) {
                        arrayList2.add(m19516K.getString(0));
                    }
                    m19516K.close();
                    m2161c.m2167i();
                    int size2 = arrayList2.size();
                    while (i9 < size2) {
                        Object obj2 = arrayList2.get(i9);
                        i9++;
                        AbstractC3488b.m6406n(this.f27366p, (String) obj2);
                    }
                    return;
                } finally {
                }
        }
    }
}
