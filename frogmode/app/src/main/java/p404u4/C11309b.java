package p404u4;

import p041E6.C0907f;
import p290h4.C7584o;
import p319k4.C8993a;
import p380r4.AbstractC10782i;
import p380r4.C10777d;
import p380r4.C10789p;

/* renamed from: u4.b */
/* loaded from: classes.dex */
public final class C11309b implements InterfaceC11313f {

    /* renamed from: a */
    public final C7584o f48028a;

    /* renamed from: b */
    public final AbstractC10782i f48029b;

    /* renamed from: c */
    public final int f48030c;

    public C11309b(C7584o c7584o, AbstractC10782i abstractC10782i, int i8) {
        this.f48028a = c7584o;
        this.f48029b = abstractC10782i;
        this.f48030c = i8;
        if (i8 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // p404u4.InterfaceC11313f
    /* renamed from: a */
    public final void mo18534a() {
        this.f48028a.getClass();
        AbstractC10782i abstractC10782i = this.f48029b;
        boolean z8 = abstractC10782i instanceof C10789p;
        new C8993a(abstractC10782i.mo17335a(), abstractC10782i.mo17336b().f45929y, this.f48030c, (z8 && ((C10789p) abstractC10782i).f45957g) ? false : true);
        if (!z8 && !(abstractC10782i instanceof C10777d)) {
            throw new C0907f();
        }
    }
}
