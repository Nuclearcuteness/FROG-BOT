package p251d;

import p195W6.AbstractC5444k;

/* renamed from: d.d */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC6794d implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f27237m;

    /* renamed from: n */
    public final /* synthetic */ AbstractActivityC6803m f27238n;

    public /* synthetic */ RunnableC6794d(AbstractActivityC6803m abstractActivityC6803m, int i8) {
        this.f27237m = i8;
        this.f27238n = abstractActivityC6803m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27237m) {
            case 0:
                AbstractActivityC6803m abstractActivityC6803m = this.f27238n;
                AbstractC5444k.m9028h(abstractActivityC6803m, "this$0");
                abstractActivityC6803m.invalidateOptionsMenu();
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e3) {
                    if (!AbstractC5444k.m9023c(e3.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e3;
                    }
                    return;
                } catch (NullPointerException e8) {
                    if (!AbstractC5444k.m9023c(e8.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e8;
                    }
                    return;
                }
        }
    }
}
