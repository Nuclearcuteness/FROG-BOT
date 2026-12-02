package p078J;

import java.util.List;
import p041E6.C0900B;
import p104M.C2986f;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p350o0.C10333c;

/* renamed from: J.l */
/* loaded from: classes3.dex */
public final class C1867l extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6701n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f6702o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1867l(int i8, InterfaceC5122Z interfaceC5122Z) {
        super(1);
        this.f6701n = i8;
        this.f6702o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f6701n) {
            case 0:
                C2986f c2986f = (C2986f) obj;
                this.f6702o.setValue(c2986f.f10783c ? c2986f.f10782b : c2986f.f10781a);
                return C0900B.f3255a;
            case 1:
                List list = (List) obj;
                InterfaceC5122Z interfaceC5122Z = this.f6702o;
                if (interfaceC5122Z != null) {
                    interfaceC5122Z.setValue(list);
                }
                return C0900B.f3255a;
            case 2:
                ((InterfaceC5042c) this.f6702o.getValue()).mo350c(new C10333c(((C10333c) obj).f44133a));
                return C0900B.f3255a;
            default:
                return (Float) ((InterfaceC5042c) this.f6702o.getValue()).mo350c(Float.valueOf(((Number) obj).floatValue()));
        }
    }
}
