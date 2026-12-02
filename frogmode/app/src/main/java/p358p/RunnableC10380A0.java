package p358p;

/* renamed from: p.A0 */
/* loaded from: classes3.dex */
public final class RunnableC10380A0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f44278m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC10388E0 f44279n;

    public /* synthetic */ RunnableC10380A0(AbstractC10388E0 abstractC10388E0, int i8) {
        this.f44278m = i8;
        this.f44279n = abstractC10388E0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44278m) {
            case 0:
                C10476r0 c10476r0 = this.f44279n.f44308o;
                if (c10476r0 != null) {
                    c10476r0.setListSelectionHidden(true);
                    c10476r0.requestLayout();
                    break;
                }
                break;
            default:
                AbstractC10388E0 abstractC10388E0 = this.f44279n;
                C10476r0 c10476r02 = abstractC10388E0.f44308o;
                if (c10476r02 != null && c10476r02.isAttachedToWindow() && abstractC10388E0.f44308o.getCount() > abstractC10388E0.f44308o.getChildCount() && abstractC10388E0.f44308o.getChildCount() <= abstractC10388E0.f44318y) {
                    abstractC10388E0.f44305K.setInputMethodMode(2);
                    abstractC10388E0.mo16422c();
                    break;
                }
                break;
        }
    }
}
