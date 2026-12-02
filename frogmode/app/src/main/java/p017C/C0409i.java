package p017C;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: C.i */
/* loaded from: classes.dex */
public final class C0409i extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f1405n;

    /* renamed from: o */
    public final /* synthetic */ Object f1406o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0409i(int i8, Object obj) {
        super(1);
        this.f1405n = i8;
        this.f1406o = obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f1405n) {
            case 0:
                ((Number) obj).intValue();
                return this.f1406o;
            case 1:
                ?? r02 = this.f1406o;
                int size = r02.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((InterfaceC5042c) r02.get(i8)).mo350c(obj);
                }
                return C0900B.f3255a;
            default:
                return Boolean.valueOf(AbstractC5444k.m9023c(obj, this.f1406o));
        }
    }
}
