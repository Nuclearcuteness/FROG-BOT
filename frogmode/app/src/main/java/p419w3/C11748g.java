package p419w3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.List;
import p038E3.AbstractC0762X;
import p038E3.AbstractC0797z;
import p141Q4.ViewOnClickListenerC3667H;
import p172U1.C4708q0;
import p172U1.C4710r0;
import p172U1.C4716u0;
import p172U1.C4718v0;
import p172U1.InterfaceC4684e0;
import p301i6.AbstractC8318Q;

/* renamed from: w3.g */
/* loaded from: classes3.dex */
public final class C11748g extends AbstractC0797z {

    /* renamed from: c */
    public List f49745c = new ArrayList();

    /* renamed from: d */
    public final /* synthetic */ C11760s f49746d;

    /* renamed from: e */
    public final /* synthetic */ int f49747e;

    /* renamed from: f */
    public final /* synthetic */ C11760s f49748f;

    public C11748g(C11760s c11760s, int i8) {
        this.f49747e = i8;
        this.f49748f = c11760s;
        this.f49746d = c11760s;
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: a */
    public final int mo1827a() {
        if (this.f49745c.isEmpty()) {
            return 0;
        }
        return this.f49745c.size() + 1;
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: c */
    public /* bridge */ /* synthetic */ void mo1829c(AbstractC0762X abstractC0762X, int i8) {
        switch (this.f49747e) {
            case 1:
                m18973h((C11756o) abstractC0762X, i8);
                break;
            default:
                m18973h((C11756o) abstractC0762X, i8);
                break;
        }
    }

    @Override // p038E3.AbstractC0797z
    /* renamed from: d */
    public final AbstractC0762X mo1830d(ViewGroup viewGroup, int i8) {
        return new C11756o(LayoutInflater.from(this.f49746d.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }

    /* renamed from: f */
    public boolean m18971f(C4718v0 c4718v0) {
        for (int i8 = 0; i8 < this.f49745c.size(); i8++) {
            if (c4718v0.f18660D.containsKey(((C11757p) this.f49745c.get(i8)).f49766a.f18698b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public void m18972g(List list) {
        boolean z8 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= list.size()) {
                break;
            }
            C11757p c11757p = (C11757p) list.get(i8);
            if (c11757p.f49766a.f18701e[c11757p.f49767b]) {
                z8 = true;
                break;
            }
            i8++;
        }
        C11760s c11760s = this.f49748f;
        ImageView imageView = c11760s.f49802O;
        if (imageView != null) {
            imageView.setImageDrawable(z8 ? c11760s.f49843t0 : c11760s.f49845u0);
            c11760s.f49802O.setContentDescription(z8 ? c11760s.f49847v0 : c11760s.f49849w0);
        }
        this.f49745c = list;
    }

    /* renamed from: h */
    public void m18973h(C11756o c11756o, int i8) {
        switch (this.f49747e) {
            case 1:
                m18974i(c11756o, i8);
                if (i8 > 0) {
                    C11757p c11757p = (C11757p) this.f49745c.get(i8 - 1);
                    c11756o.f49765u.setVisibility(c11757p.f49766a.f18701e[c11757p.f49767b] ? 0 : 4);
                    break;
                }
                break;
            default:
                m18974i(c11756o, i8);
                break;
        }
    }

    /* renamed from: i */
    public final void m18974i(C11756o c11756o, int i8) {
        final InterfaceC4684e0 interfaceC4684e0 = this.f49746d.f49777B0;
        if (interfaceC4684e0 == null) {
        }
        if (i8 != 0) {
            final C11757p c11757p = (C11757p) this.f49745c.get(i8 - 1);
            final C4708q0 c4708q0 = c11757p.f49766a.f18698b;
            boolean z8 = interfaceC4684e0.mo5747y0().f18660D.get(c4708q0) != null && c11757p.f49766a.f18701e[c11757p.f49767b];
            c11756o.f49764t.setText(c11757p.f49768c);
            c11756o.f49765u.setVisibility(z8 ? 0 : 4);
            c11756o.f2660a.setOnClickListener(new View.OnClickListener() { // from class: w3.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C11748g c11748g = C11748g.this;
                    c11748g.getClass();
                    InterfaceC4684e0 interfaceC4684e02 = interfaceC4684e0;
                    if (interfaceC4684e02.mo5680Q0(29)) {
                        C4716u0 mo1404a = interfaceC4684e02.mo5747y0().mo1404a();
                        C11757p c11757p2 = c11757p;
                        interfaceC4684e02.mo5729p0(mo1404a.mo1398k(new C4710r0(c4708q0, AbstractC8318Q.m13924t(Integer.valueOf(c11757p2.f49767b)))).mo1403p(c11757p2.f49766a.f18698b.f18451c, false).mo1391b());
                        String str = c11757p2.f49768c;
                        switch (c11748g.f49747e) {
                            case 0:
                                c11748g.f49748f.f49850x.f49761d[1] = str;
                                break;
                        }
                        c11748g.f49746d.f49778C.dismiss();
                    }
                }
            });
            return;
        }
        switch (this.f49747e) {
            case 0:
                c11756o.f49764t.setText(R.string.exo_track_selection_auto);
                InterfaceC4684e0 interfaceC4684e02 = this.f49748f.f49777B0;
                interfaceC4684e02.getClass();
                c11756o.f49765u.setVisibility(m18971f(interfaceC4684e02.mo5747y0()) ? 4 : 0);
                c11756o.f2660a.setOnClickListener(new ViewOnClickListenerC3667H(3, this));
                break;
            default:
                c11756o.f49764t.setText(R.string.exo_track_selection_none);
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i10 < this.f49745c.size()) {
                        C11757p c11757p2 = (C11757p) this.f49745c.get(i10);
                        if (c11757p2.f49766a.f18701e[c11757p2.f49767b]) {
                            i9 = 4;
                        } else {
                            i10++;
                        }
                    }
                }
                c11756o.f49765u.setVisibility(i9);
                c11756o.f2660a.setOnClickListener(new ViewOnClickListenerC3667H(5, this));
                break;
        }
    }

    /* renamed from: j */
    private final void m18970j(String str) {
    }
}
