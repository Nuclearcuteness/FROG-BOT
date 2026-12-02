package p026D;

import p188W.InterfaceC5113U0;
import p195W6.AbstractC5450q;
import p293h7.AbstractC7635F;
import p340m7.C10213k;

/* renamed from: D.q */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0509q extends AbstractC5450q {

    /* renamed from: t */
    public final /* synthetic */ int f1798t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0509q(int i8, int i9, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i8);
        this.f1798t = i9;
    }

    @Override // p249c7.InterfaceC6564c
    public final Object get() {
        switch (this.f1798t) {
            case 0:
                return ((InterfaceC5113U0) this.f22094n).getValue();
            case 1:
                return ((InterfaceC5113U0) this.f22094n).getValue();
            default:
                return this.f22094n.getClass().getSimpleName();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0509q(C10213k c10213k) {
        super(c10213k, AbstractC7635F.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
        this.f1798t = 2;
    }
}
