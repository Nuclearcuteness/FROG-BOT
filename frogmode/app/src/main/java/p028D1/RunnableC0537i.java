package p028D1;

import java.util.ArrayList;
import java.util.List;
import p316k1.AbstractC8970b;

/* renamed from: D1.i */
/* loaded from: classes.dex */
public final class RunnableC0537i implements Runnable {

    /* renamed from: m */
    public final ArrayList f1891m;

    /* renamed from: n */
    public final int f1892n;

    public RunnableC0537i(List list, int i8, Throwable th) {
        AbstractC8970b.m15024i(list, "initCallbacks cannot be null");
        this.f1891m = new ArrayList(list);
        this.f1892n = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1891m;
        int size = arrayList.size();
        int i8 = 0;
        if (this.f1892n != 1) {
            while (i8 < size) {
                ((AbstractC0536h) arrayList.get(i8)).mo1332a();
                i8++;
            }
        } else {
            while (i8 < size) {
                ((AbstractC0536h) arrayList.get(i8)).mo1333b();
                i8++;
            }
        }
    }
}
