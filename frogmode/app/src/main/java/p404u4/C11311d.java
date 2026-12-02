package p404u4;

import android.graphics.drawable.Drawable;
import p041E6.C0907f;
import p290h4.C7584o;
import p380r4.AbstractC10782i;
import p380r4.C10777d;
import p380r4.C10789p;

/* renamed from: u4.d */
/* loaded from: classes.dex */
public final class C11311d implements InterfaceC11313f {

    /* renamed from: a */
    public final C7584o f48031a;

    /* renamed from: b */
    public final AbstractC10782i f48032b;

    public C11311d(C7584o c7584o, AbstractC10782i abstractC10782i) {
        this.f48031a = c7584o;
        this.f48032b = abstractC10782i;
    }

    @Override // p404u4.InterfaceC11313f
    /* renamed from: a */
    public final void mo18534a() {
        AbstractC10782i abstractC10782i = this.f48032b;
        boolean z8 = abstractC10782i instanceof C10789p;
        C7584o c7584o = this.f48031a;
        if (z8) {
            Drawable drawable = ((C10789p) abstractC10782i).f45951a;
            c7584o.getClass();
        } else {
            if (!(abstractC10782i instanceof C10777d)) {
                throw new C0907f();
            }
            ((C10777d) abstractC10782i).mo17335a();
            c7584o.getClass();
        }
    }
}
