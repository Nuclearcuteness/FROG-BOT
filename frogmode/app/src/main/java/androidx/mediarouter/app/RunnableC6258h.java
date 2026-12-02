package androidx.mediarouter.app;

/* renamed from: androidx.mediarouter.app.h */
/* loaded from: classes3.dex */
public final class RunnableC6258h implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f25145m;

    /* renamed from: n */
    public final /* synthetic */ Object f25146n;

    public /* synthetic */ RunnableC6258h(int i8, Object obj) {
        this.f25145m = i8;
        this.f25146n = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25145m) {
            case 0:
                DialogC6269s dialogC6269s = (DialogC6269s) this.f25146n;
                dialogC6269s.m10672l(true);
                dialogC6269s.f25192Q.requestLayout();
                dialogC6269s.f25192Q.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC6257g(dialogC6269s));
                break;
            default:
                DialogC6269s dialogC6269s2 = ((C6267q) this.f25146n).f25171b;
                if (dialogC6269s2.f25200Y != null) {
                    dialogC6269s2.f25200Y = null;
                    if (dialogC6269s2.f25216o0) {
                        dialogC6269s2.m10678s(dialogC6269s2.f25217p0);
                        break;
                    }
                }
                break;
        }
    }
}
