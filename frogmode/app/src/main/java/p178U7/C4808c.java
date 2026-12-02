package p178U7;

import java.util.WeakHashMap;
import java.util.function.Supplier;

/* renamed from: U7.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4808c extends ThreadLocal {

    /* renamed from: a */
    public final /* synthetic */ int f19066a;

    /* renamed from: b */
    public final /* synthetic */ Supplier f19067b;

    public /* synthetic */ C4808c(Supplier supplier, int i8) {
        this.f19066a = i8;
        this.f19067b = supplier;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f19066a) {
            case 0:
                return ((C4807b) this.f19067b).get();
            case 1:
                ((C4807b) this.f19067b).getClass();
                return new char[2];
            default:
                ((C4807b) this.f19067b).getClass();
                return new WeakHashMap();
        }
    }
}
