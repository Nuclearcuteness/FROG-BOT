package p436y3;

import android.util.SparseArray;

/* renamed from: y3.I */
/* loaded from: classes3.dex */
public final class RunnableC12074I implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f50938m;

    /* renamed from: n */
    public final /* synthetic */ C12075J f50939n;

    public /* synthetic */ RunnableC12074I(C12075J c12075j, int i8) {
        this.f50938m = i8;
        this.f50939n = c12075j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f50938m) {
            case 0:
                SparseArray sparseArray = this.f50939n.f50947h;
                int size = sparseArray.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((C12077L) sparseArray.valueAt(i8)).getClass();
                    C12077L.m19263a(null, null);
                }
                sparseArray.clear();
                break;
            default:
                C12075J c12075j = this.f50939n;
                ServiceConnectionC12080O serviceConnectionC12080O = c12075j.f50948i;
                if (serviceConnectionC12080O.f50975z == c12075j) {
                    serviceConnectionC12080O.m19282k();
                    break;
                }
                break;
        }
    }
}
