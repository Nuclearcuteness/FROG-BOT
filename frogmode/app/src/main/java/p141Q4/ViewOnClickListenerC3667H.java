package p141Q4;

import android.view.View;
import androidx.mediarouter.app.DialogC6255e;
import androidx.recyclerview.widget.RecyclerView;
import com.frogmode.skeleton.R;
import p038E3.AbstractC0797z;
import p172U1.C4718v0;
import p172U1.InterfaceC4684e0;
import p199X1.AbstractC5617G;
import p419w3.C11748g;
import p419w3.C11754m;
import p419w3.C11760s;
import p419w3.C11765x;

/* renamed from: Q4.H */
/* loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC3667H implements View.OnClickListener {

    /* renamed from: m */
    public final /* synthetic */ int f13334m;

    /* renamed from: n */
    public final /* synthetic */ Object f13335n;

    public /* synthetic */ ViewOnClickListenerC3667H(int i8, Object obj) {
        this.f13334m = i8;
        this.f13335n = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RecyclerView recyclerView;
        AbstractC0797z adapter;
        int m10733D;
        Object obj = this.f13335n;
        switch (this.f13334m) {
            case 0:
                AbstractC3673N.m6833b((C3698v) obj);
                break;
            case 1:
                ((DialogC6255e) obj).dismiss();
                break;
            case 2:
                ((C11760s) obj).m18990o(!r2.f49781D0);
                break;
            case 3:
                C11760s c11760s = ((C11748g) obj).f49748f;
                InterfaceC4684e0 interfaceC4684e0 = c11760s.f49777B0;
                if (interfaceC4684e0 != null && interfaceC4684e0.mo5680Q0(29)) {
                    C4718v0 mo5747y0 = c11760s.f49777B0.mo5747y0();
                    InterfaceC4684e0 interfaceC4684e02 = c11760s.f49777B0;
                    String str = AbstractC5617G.f22445a;
                    interfaceC4684e02.mo5729p0(mo5747y0.mo1404a().mo1393d(1).mo1403p(1, false).mo1391b());
                    c11760s.f49850x.f49761d[1] = c11760s.getResources().getString(R.string.exo_track_selection_auto);
                    c11760s.f49778C.dismiss();
                    break;
                }
                break;
            case 4:
                C11754m c11754m = (C11754m) obj;
                int i8 = -1;
                if (c11754m.f2677r != null && (recyclerView = c11754m.f2676q) != null && (adapter = recyclerView.getAdapter()) != null && (m10733D = c11754m.f2676q.m10733D(c11754m)) != -1 && c11754m.f2677r == adapter) {
                    i8 = m10733D;
                }
                C11760s c11760s2 = c11754m.f49759w;
                View view2 = c11760s2.f49808R;
                if (i8 != 0) {
                    if (i8 != 1) {
                        c11760s2.f49778C.dismiss();
                        break;
                    } else {
                        view2.getClass();
                        c11760s2.m18980e(c11760s2.f49774A, view2);
                        break;
                    }
                } else {
                    view2.getClass();
                    c11760s2.m18980e(c11760s2.f49852y, view2);
                    break;
                }
                break;
            case 5:
                C11760s c11760s3 = ((C11748g) obj).f49748f;
                InterfaceC4684e0 interfaceC4684e03 = c11760s3.f49777B0;
                if (interfaceC4684e03 != null && interfaceC4684e03.mo5680Q0(29)) {
                    c11760s3.f49777B0.mo5729p0(c11760s3.f49777B0.mo5747y0().mo1404a().mo1393d(3).mo1396i().mo1400m().mo1402o().mo1391b());
                    c11760s3.f49778C.dismiss();
                    break;
                }
                break;
            default:
                C11765x c11765x = (C11765x) obj;
                c11765x.m19007g();
                if (view.getId() != R.id.exo_overflow_show) {
                    if (view.getId() == R.id.exo_overflow_hide) {
                        c11765x.f49885r.start();
                        break;
                    }
                } else {
                    c11765x.f49884q.start();
                    break;
                }
                break;
        }
    }
}
