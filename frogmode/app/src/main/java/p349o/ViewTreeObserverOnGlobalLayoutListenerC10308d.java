package p349o;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import p358p.C10398J0;
import p358p.C10405N;
import p358p.C10411Q;

/* renamed from: o.d */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC10308d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: m */
    public final /* synthetic */ int f44001m;

    /* renamed from: n */
    public final /* synthetic */ Object f44002n;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC10308d(int i8, Object obj) {
        this.f44001m = i8;
        this.f44002n = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f44001m) {
            case 0:
                ViewOnKeyListenerC10311g viewOnKeyListenerC10311g = (ViewOnKeyListenerC10311g) this.f44002n;
                if (viewOnKeyListenerC10311g.mo16421a()) {
                    ArrayList arrayList = viewOnKeyListenerC10311g.f44026t;
                    if (arrayList.size() > 0) {
                        int i8 = 0;
                        if (!((C10310f) arrayList.get(0)).f44005a.f44304J) {
                            View view = viewOnKeyListenerC10311g.f44008A;
                            if (view != null && view.isShown()) {
                                int size = arrayList.size();
                                while (i8 < size) {
                                    Object obj = arrayList.get(i8);
                                    i8++;
                                    ((C10310f) obj).f44005a.mo16422c();
                                }
                                break;
                            } else {
                                viewOnKeyListenerC10311g.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                ViewOnKeyListenerC10302D viewOnKeyListenerC10302D = (ViewOnKeyListenerC10302D) this.f44002n;
                if (viewOnKeyListenerC10302D.mo16421a()) {
                    C10398J0 c10398j0 = viewOnKeyListenerC10302D.f43974t;
                    if (!c10398j0.f44304J) {
                        View view2 = viewOnKeyListenerC10302D.f43979y;
                        if (view2 != null && view2.isShown()) {
                            c10398j0.mo16422c();
                            break;
                        } else {
                            viewOnKeyListenerC10302D.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 2:
                C10411Q c10411q = (C10411Q) this.f44002n;
                if (!c10411q.getInternalPopup().mo16664a()) {
                    c10411q.f44375r.mo16672l(c10411q.getTextDirection(), c10411q.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = c10411q.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            default:
                C10405N c10405n = (C10405N) this.f44002n;
                C10411Q c10411q2 = c10405n.f44359S;
                c10405n.getClass();
                if (!c10411q2.isAttachedToWindow() || !c10411q2.getGlobalVisibleRect(c10405n.f44357Q)) {
                    c10405n.dismiss();
                    break;
                } else {
                    c10405n.m16689s();
                    c10405n.mo16422c();
                    break;
                }
                break;
        }
    }
}
