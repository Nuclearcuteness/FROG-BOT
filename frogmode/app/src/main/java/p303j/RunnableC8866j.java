package p303j;

import android.view.ViewGroup;
import p394t1.AbstractC10914J;
import p394t1.C10920P;

/* renamed from: j.j */
/* loaded from: classes3.dex */
public final class RunnableC8866j implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f37073m;

    /* renamed from: n */
    public final /* synthetic */ LayoutInflaterFactory2C8877u f37074n;

    public /* synthetic */ RunnableC8866j(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u, int i8) {
        this.f37073m = i8;
        this.f37074n = layoutInflaterFactory2C8877u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f37073m) {
            case 0:
                LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = this.f37074n;
                if ((layoutInflaterFactory2C8877u.f37139e0 & 1) != 0) {
                    layoutInflaterFactory2C8877u.m14726j(0);
                }
                if ((layoutInflaterFactory2C8877u.f37139e0 & 4096) != 0) {
                    layoutInflaterFactory2C8877u.m14726j(108);
                }
                layoutInflaterFactory2C8877u.f37138d0 = false;
                layoutInflaterFactory2C8877u.f37139e0 = 0;
                break;
            default:
                LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u2 = this.f37074n;
                layoutInflaterFactory2C8877u2.f37109A.showAtLocation(layoutInflaterFactory2C8877u2.f37157z, 55, 0, 0);
                C10920P c10920p = layoutInflaterFactory2C8877u2.f37111C;
                if (c10920p != null) {
                    c10920p.m17780b();
                }
                if (!(layoutInflaterFactory2C8877u2.f37113E && (viewGroup = layoutInflaterFactory2C8877u2.f37114F) != null && viewGroup.isLaidOut())) {
                    layoutInflaterFactory2C8877u2.f37157z.setAlpha(1.0f);
                    layoutInflaterFactory2C8877u2.f37157z.setVisibility(0);
                    break;
                } else {
                    layoutInflaterFactory2C8877u2.f37157z.setAlpha(0.0f);
                    C10920P m17767a = AbstractC10914J.m17767a(layoutInflaterFactory2C8877u2.f37157z);
                    m17767a.m17779a(1.0f);
                    layoutInflaterFactory2C8877u2.f37111C = m17767a;
                    m17767a.m17782d(new C8868l(0, this));
                    break;
                }
        }
    }
}
