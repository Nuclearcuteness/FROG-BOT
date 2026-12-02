package p026D;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: D.l */
/* loaded from: classes3.dex */
public final class C0504l extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f1786n;

    /* renamed from: o */
    public final /* synthetic */ Object f1787o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0504l(int i8, Object obj) {
        super(1);
        this.f1786n = i8;
        this.f1787o = obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f1786n) {
            case 0:
                ((Number) obj).intValue();
                return this.f1787o;
            default:
                this.f1787o.get(((Number) obj).intValue());
                return null;
        }
    }
}
