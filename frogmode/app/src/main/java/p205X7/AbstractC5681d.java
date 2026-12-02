package p205X7;

import java.util.ArrayList;
import p304j$.util.Comparator;
import p304j$.util.List;

/* renamed from: X7.d */
/* loaded from: classes3.dex */
public abstract class AbstractC5681d extends AbstractC5693p {

    /* renamed from: e */
    public boolean f22587e;

    /* renamed from: c */
    public int f22585c = 0;

    /* renamed from: d */
    public int f22586d = 0;

    /* renamed from: a */
    public final ArrayList f22583a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f22584b = new ArrayList();

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        return this.f22586d;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: g */
    public final void mo9470g() {
        ArrayList arrayList = this.f22583a;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC5693p) obj).mo9470g();
        }
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: h */
    public final boolean mo9476h() {
        return this.f22587e;
    }

    /* renamed from: i */
    public final void m9478i() {
        ArrayList arrayList = this.f22583a;
        this.f22585c = arrayList.size();
        int i8 = 0;
        this.f22586d = 0;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            this.f22586d = ((AbstractC5693p) obj).mo9469c() + this.f22586d;
        }
        ArrayList arrayList2 = this.f22584b;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        List.EL.sort(arrayList2, Comparator.CC.comparingInt(new C5678a()));
        int size2 = arrayList.size();
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (((AbstractC5693p) obj2).mo9476h()) {
                this.f22587e = true;
                return;
            }
        }
    }
}
