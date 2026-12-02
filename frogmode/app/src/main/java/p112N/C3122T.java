package p112N;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3219g;
import p121O0.C3223k;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p241b7.C6429a;
import p350o0.C10333c;

/* renamed from: N.T */
/* loaded from: classes3.dex */
public final class C3122T extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f11191n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f11192o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3122T(int i8, InterfaceC5040a interfaceC5040a) {
        super(1);
        this.f11191n = i8;
        this.f11192o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f11191n) {
            case 0:
                break;
            case 1:
                this.f11192o.mo15a();
                break;
            case 2:
                long j8 = ((C10333c) obj).f44133a;
                this.f11192o.mo15a();
                break;
            case 3:
                AbstractC3234v.m5638i((C3223k) obj, new C3219g(((Number) this.f11192o.mo15a()).floatValue(), new C6429a(0.0f, 1.0f), 0));
                break;
            case 4:
                AbstractC3234v.m5638i((C3223k) obj, new C3219g(((Number) this.f11192o.mo15a()).floatValue(), new C6429a(0.0f, 1.0f), 0));
                break;
            default:
                this.f11192o.mo15a();
                break;
        }
        return C0900B.f3255a;
    }
}
