package p358p;

import androidx.appcompat.widget.Toolbar;
import p349o.C10319o;

/* renamed from: p.U0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC10419U0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f44386m;

    /* renamed from: n */
    public final /* synthetic */ Toolbar f44387n;

    public /* synthetic */ RunnableC10419U0(Toolbar toolbar, int i8) {
        this.f44386m = i8;
        this.f44387n = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44386m) {
            case 0:
                C10425X0 c10425x0 = this.f44387n.f24265a0;
                C10319o c10319o = c10425x0 == null ? null : c10425x0.f44403n;
                if (c10319o != null) {
                    c10319o.collapseActionView();
                    break;
                }
                break;
            default:
                this.f44387n.m10159m();
                break;
        }
    }
}
