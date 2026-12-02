package p303j;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
import p241b7.AbstractC6437i;
import p288h2.C7541b;
import p394t1.AbstractC10914J;
import p394t1.AbstractC10974z;

/* renamed from: j.l */
/* loaded from: classes3.dex */
public final class C8868l extends AbstractC6437i {

    /* renamed from: A */
    public final /* synthetic */ Object f37077A;

    /* renamed from: z */
    public final /* synthetic */ int f37078z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8868l(int i8, Object obj) {
        super(14);
        this.f37078z = i8;
        this.f37077A = obj;
    }

    @Override // p394t1.InterfaceC10921Q
    /* renamed from: a */
    public final void mo1264a() {
        Object obj = this.f37077A;
        switch (this.f37078z) {
            case 0:
                LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = ((RunnableC8866j) obj).f37074n;
                layoutInflaterFactory2C8877u.f37157z.setAlpha(1.0f);
                layoutInflaterFactory2C8877u.f37111C.m17782d(null);
                layoutInflaterFactory2C8877u.f37111C = null;
                break;
            case 1:
                LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u2 = (LayoutInflaterFactory2C8877u) obj;
                layoutInflaterFactory2C8877u2.f37157z.setAlpha(1.0f);
                layoutInflaterFactory2C8877u2.f37111C.m17782d(null);
                layoutInflaterFactory2C8877u2.f37111C = null;
                break;
            default:
                C7541b c7541b = (C7541b) obj;
                ((LayoutInflaterFactory2C8877u) c7541b.f31040n).f37157z.setVisibility(8);
                LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u3 = (LayoutInflaterFactory2C8877u) c7541b.f31040n;
                PopupWindow popupWindow = layoutInflaterFactory2C8877u3.f37109A;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C8877u3.f37157z.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C8877u3.f37157z.getParent();
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    AbstractC10974z.m17896c(view);
                }
                layoutInflaterFactory2C8877u3.f37157z.m10125e();
                layoutInflaterFactory2C8877u3.f37111C.m17782d(null);
                layoutInflaterFactory2C8877u3.f37111C = null;
                ViewGroup viewGroup = layoutInflaterFactory2C8877u3.f37114F;
                WeakHashMap weakHashMap2 = AbstractC10914J.f46500a;
                AbstractC10974z.m17896c(viewGroup);
                break;
        }
    }

    @Override // p241b7.AbstractC6437i, p394t1.InterfaceC10921Q
    /* renamed from: d */
    public void mo1266d() {
        Object obj = this.f37077A;
        switch (this.f37078z) {
            case 0:
                ((RunnableC8866j) obj).f37074n.f37157z.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u = (LayoutInflaterFactory2C8877u) obj;
                layoutInflaterFactory2C8877u.f37157z.setVisibility(0);
                if (layoutInflaterFactory2C8877u.f37157z.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C8877u.f37157z.getParent();
                    WeakHashMap weakHashMap = AbstractC10914J.f46500a;
                    AbstractC10974z.m17896c(view);
                    break;
                }
                break;
        }
    }
}
