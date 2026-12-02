package androidx.mediarouter.app;

import android.util.Log;
import android.view.View;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p038E3.AbstractC0762X;
import p419w3.C11728C;
import p436y3.AbstractC12101m;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12100l;
import p436y3.C12112x;

/* renamed from: androidx.mediarouter.app.D */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC6237D implements View.OnClickListener {

    /* renamed from: m */
    public final /* synthetic */ int f24987m;

    /* renamed from: n */
    public final /* synthetic */ Object f24988n;

    public /* synthetic */ ViewOnClickListenerC6237D(int i8, Object obj) {
        this.f24987m = i8;
        this.f24988n = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int max;
        C12100l c12100l;
        C12100l c12100l2;
        C12100l c12100l3;
        switch (this.f24987m) {
            case 0:
                AbstractC6238E abstractC6238E = (AbstractC6238E) this.f24988n;
                DialogC6247N dialogC6247N = abstractC6238E.f24992w;
                if (dialogC6247N.f25049I != null) {
                    dialogC6247N.f25044D.removeMessages(2);
                }
                DialogC6247N dialogC6247N2 = abstractC6238E.f24992w;
                dialogC6247N2.f25049I = abstractC6238E.f24989t;
                boolean isActivated = view.isActivated();
                boolean z8 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) dialogC6247N2.f25050J.get(abstractC6238E.f24989t.f50909c);
                    max = num == null ? 1 : Math.max(1, num.intValue());
                } else {
                    max = 0;
                }
                abstractC6238E.m10617q(z8);
                abstractC6238E.f24991v.setProgress(max);
                abstractC6238E.f24989t.m19233j(max);
                dialogC6247N2.f25044D.sendEmptyMessageDelayed(2, 500L);
                return;
            case 1:
                MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) this.f24988n;
                boolean z9 = mediaRouteExpandCollapseButton.f25033t;
                mediaRouteExpandCollapseButton.f25033t = !z9;
                if (z9) {
                    mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.f25030q);
                    mediaRouteExpandCollapseButton.f25030q.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f25031r);
                } else {
                    mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.f25029p);
                    mediaRouteExpandCollapseButton.f25029p.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f25032s);
                }
                View.OnClickListener onClickListener = mediaRouteExpandCollapseButton.f25034u;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                ((DialogC6234A) this.f24988n).dismiss();
                return;
            case 3:
                C6240G c6240g = (C6240G) this.f24988n;
                DialogC6247N dialogC6247N3 = c6240g.f25001z.f25027l;
                C12066A c12066a = c6240g.f25000y;
                dialogC6247N3.f25072r.getClass();
                if (c12066a == null) {
                    throw new NullPointerException("route must not be null");
                }
                C12068C.m19243b();
                C12112x m19244c = C12068C.m19244c();
                if (!(m19244c.f51100u instanceof AbstractC12101m)) {
                    throw new IllegalStateException("There is no currently selected dynamic group route.");
                }
                C11728C m19225b = m19244c.f51099t.m19225b(c12066a);
                if (m19225b == null || (c12100l = (C12100l) m19225b.f49597n) == null || !c12100l.f51045e) {
                    Log.w("MediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                } else {
                    ((AbstractC12101m) m19244c.f51100u).mo19275o(Collections.singletonList(c12066a.f50908b));
                }
                c6240g.f24996u.setVisibility(4);
                c6240g.f24997v.setVisibility(0);
                return;
            default:
                C6244K c6244k = (C6244K) this.f24988n;
                boolean m10628r = c6244k.m10628r(c6244k.f24989t);
                boolean z10 = !m10628r;
                boolean m19228e = c6244k.f24989t.m19228e();
                C6245L c6245l = c6244k.f25014G;
                if (m10628r) {
                    DialogC6247N dialogC6247N4 = c6245l.f25027l;
                    C12066A c12066a2 = c6244k.f24989t;
                    dialogC6247N4.f25072r.getClass();
                    if (c12066a2 == null) {
                        throw new NullPointerException("route must not be null");
                    }
                    C12068C.m19243b();
                    C12112x m19244c2 = C12068C.m19244c();
                    if (!(m19244c2.f51100u instanceof AbstractC12101m)) {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                    }
                    C11728C m19225b2 = m19244c2.f51099t.m19225b(c12066a2);
                    if (!Collections.unmodifiableList(m19244c2.f51099t.f50927u).contains(c12066a2) || m19225b2 == null || ((c12100l2 = (C12100l) m19225b2.f49597n) != null && !c12100l2.f51043c)) {
                        Log.w("MediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + c12066a2);
                    } else if (Collections.unmodifiableList(m19244c2.f51099t.f50927u).size() <= 1) {
                        Log.w("MediaRouter", "Ignoring attempt to remove the last member route.");
                    } else {
                        ((AbstractC12101m) m19244c2.f51100u).mo19274n(c12066a2.f50908b);
                    }
                } else {
                    DialogC6247N dialogC6247N5 = c6245l.f25027l;
                    C12066A c12066a3 = c6244k.f24989t;
                    dialogC6247N5.f25072r.getClass();
                    if (c12066a3 == null) {
                        throw new NullPointerException("route must not be null");
                    }
                    C12068C.m19243b();
                    C12112x m19244c3 = C12068C.m19244c();
                    if (!(m19244c3.f51100u instanceof AbstractC12101m)) {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                    }
                    C11728C m19225b3 = m19244c3.f51099t.m19225b(c12066a3);
                    if (Collections.unmodifiableList(m19244c3.f51099t.f50927u).contains(c12066a3) || m19225b3 == null || (c12100l3 = (C12100l) m19225b3.f49597n) == null || !c12100l3.f51044d) {
                        Log.w("MediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + c12066a3);
                    } else {
                        ((AbstractC12101m) m19244c3.f51100u).mo19273m(c12066a3.f50908b);
                    }
                }
                c6244k.m10629s(z10, !m19228e);
                if (m19228e) {
                    List unmodifiableList = Collections.unmodifiableList(c6245l.f25027l.f25075u.f50927u);
                    for (C12066A c12066a4 : Collections.unmodifiableList(c6244k.f24989t.f50927u)) {
                        if (unmodifiableList.contains(c12066a4) != z10) {
                            AbstractC6238E abstractC6238E2 = (AbstractC6238E) c6245l.f25027l.f25048H.get(c12066a4.f50909c);
                            if (abstractC6238E2 instanceof C6244K) {
                                ((C6244K) abstractC6238E2).m10629s(z10, true);
                            }
                        }
                    }
                }
                C12066A c12066a5 = c6244k.f24989t;
                DialogC6247N dialogC6247N6 = c6245l.f25027l;
                List unmodifiableList2 = Collections.unmodifiableList(dialogC6247N6.f25075u.f50927u);
                int max2 = Math.max(1, unmodifiableList2.size());
                if (c12066a5.m19228e()) {
                    Iterator it = Collections.unmodifiableList(c12066a5.f50927u).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((C12066A) it.next()) != z10) {
                            max2 += !m10628r ? 1 : -1;
                        }
                    }
                } else {
                    max2 += m10628r ? -1 : 1;
                }
                DialogC6247N dialogC6247N7 = c6245l.f25027l;
                boolean z11 = dialogC6247N7.f25071e0 && Collections.unmodifiableList(dialogC6247N7.f25075u.f50927u).size() > 1;
                boolean z12 = dialogC6247N6.f25071e0 && max2 >= 2;
                if (z11 != z12) {
                    AbstractC0762X m10732C = dialogC6247N6.f25045E.m10732C(0);
                    if (m10732C instanceof C6241H) {
                        C6241H c6241h = (C6241H) m10732C;
                        c6245l.m10630f(c6241h.f2660a, z12 ? c6241h.f25003y : 0);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
